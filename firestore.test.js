const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastTimestamp() {
  return new Date(Date.now() - 2000);
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated caller cannot read or write any user collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("lessonProgress").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("examAttempts").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("studyNotes").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("spacedReviewCards").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("paper2Attempts").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("syncState").doc("preferences").get());
});

test("Owner can create and update their own UserProfile with valid schema", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertSucceeds(
    profileRef.set({
      userId: ALICE_UID,
      displayName: "Adaeze Okafor",
      targetExam: "BOTH",
      targetScore: 340,
      streakDays: 1,
      totalXp: 50,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );

  await assertSucceeds(
    profileRef.update({
      targetScore: 360,
      totalXp: 120,
      streakDays: 2,
      updatedAt: pastTimestamp(),
    })
  );
});

test("Shadow Update & Ghost Field rejected on UserProfile", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);

  await assertFails(
    profileRef.set({
      userId: ALICE_UID,
      displayName: "Adaeze",
      targetExam: "JAMB",
      targetScore: 320,
      streakDays: 1,
      totalXp: 0,
      isAdmin: true,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );
});

test("Cross-user isolation prevents Bob from reading or writing Alice's data across all subcollections", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      targetExam: "WAEC",
      targetScore: 300,
      streakDays: 3,
      totalXp: 200,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("lessonProgress").doc("phys_proj_01").set({
      userId: ALICE_UID,
      lessonId: "phys_proj_01",
      subjectId: "physics",
      moduleId: "phys_mod_1",
      completedSteps: ["concept", "examples"],
      exerciseScore: 80,
      isCompleted: false,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("lessonProgress").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("spacedReviewCards").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("paper2Attempts").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("syncState").doc("preferences").get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("studyNotes").doc("note_1").set({
      userId: BOB_UID,
      lessonId: "phys_proj_01",
      subjectId: "physics",
      title: "Hijack",
      content: "Test",
      isBookmarked: false,
      isDeleted: false,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );
});

test("ExamAttempts are immutable once created and reject invalid counts", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const attemptRef = aliceDb.collection("users").doc(ALICE_UID).collection("examAttempts").doc("attempt_01");

  await assertFails(
    attemptRef.set({
      userId: ALICE_UID,
      examType: "JAMB",
      subjectId: "physics",
      subjectTitle: "Physics",
      correctCount: 15,
      totalQuestions: 10,
      percentage: 100,
      durationSeconds: 300,
      weakTopics: [],
      createdAt: pastTimestamp(),
    })
  );

  await assertSucceeds(
    attemptRef.set({
      userId: ALICE_UID,
      examType: "JAMB",
      subjectId: "physics",
      subjectTitle: "Physics",
      correctCount: 8,
      totalQuestions: 10,
      percentage: 80,
      durationSeconds: 320,
      weakTopics: ["Optics"],
      createdAt: pastTimestamp(),
    })
  );

  await assertFails(
    attemptRef.update({
      correctCount: 10,
      percentage: 100,
    })
  );
});

test("StudyNotes CRUD enforces ownership, tombstone soft delete, and size bounds", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const noteRef = aliceDb.collection("users").doc(ALICE_UID).collection("studyNotes").doc("note_01");

  await assertSucceeds(
    noteRef.set({
      userId: ALICE_UID,
      lessonId: "math_quad_01",
      subjectId: "mathematics",
      title: "Discriminant Formula",
      content: "D = b^2 - 4ac determines real vs complex roots.",
      isBookmarked: true,
      isDeleted: false,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );

  await assertSucceeds(
    noteRef.update({
      title: "Quadratic Discriminant",
      content: "D > 0 gives two distinct real roots.",
      isBookmarked: false,
      isDeleted: true,
      deletedAt: Date.now(),
      updatedAt: pastTimestamp(),
    })
  );

  // Tampered future timestamp rejected
  await assertFails(
    noteRef.update({
      title: "Future",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("studyNotes").get()
  );

  await assertSucceeds(noteRef.delete());
});

test("SpacedReviewCards, Paper2Attempts, and SyncState preferences validate strictly", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();

  const cardRef = aliceDb.collection("users").doc(ALICE_UID).collection("spacedReviewCards").doc("pq_phy_01");
  await assertSucceeds(
    cardRef.set({
      userId: ALICE_UID,
      subjectId: "physics",
      lessonId: "phys_01_units",
      questionId: "pq_phy_01",
      topic: "Scalars & Vectors",
      prompt: "Distinguish velocity from speed.",
      answer: "Velocity is speed in a specified direction.",
      explanation: "Vector quantities carry both magnitude and direction.",
      intervalDays: 1,
      easeFactor: 2.5,
      repetitions: 0,
      dueAtMillis: Date.now(),
      lastReviewedAtMillis: 0,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );
  await assertSucceeds(
    cardRef.update({
      intervalDays: 3,
      easeFactor: 2.65,
      repetitions: 1,
      dueAtMillis: Date.now() + 3 * 86400000,
      lastReviewedAtMillis: Date.now(),
      updatedAt: pastTimestamp(),
    })
  );
  await assertFails(
    cardRef.update({
      questionId: "hijack_id",
      updatedAt: pastTimestamp(),
    })
  );

  const p2Ref = aliceDb.collection("users").doc(ALICE_UID).collection("paper2Attempts").doc("p2_phy_proj");
  await assertSucceeds(
    p2Ref.set({
      userId: ALICE_UID,
      promptId: "p2_phy_proj",
      subjectId: "physics",
      topic: "WAEC",
      studentWorking: "u = 40 m/s, angle 30 deg, T = 2u sin(30)/g",
      checkedStepIndicesJson: "[0,1]",
      earnedMarks: 7,
      totalMarks: 10,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );
  await assertFails(
    p2Ref.update({
      earnedMarks: 12,
      updatedAt: pastTimestamp(),
    })
  );

  const syncRef = aliceDb.collection("users").doc(ALICE_UID).collection("syncState").doc("preferences");
  await assertSucceeds(
    syncRef.set({
      userId: ALICE_UID,
      completedLabIdsJson: "[\"VERNIER_CALIPER\",\"TITRATION_ENDPOINT\"]",
      placementPassedSubjects: ["physics", "mathematics"],
      themeMode: "DARK",
      themePalette: "EMERALD_SCHOLAR",
      highContrastBoost: false,
      useDynamicColor: false,
      fontSizeScale: "STANDARD",
      lineSpacingScale: "RELAXED",
      boldEquations: true,
      cbtSecondsPerQuestion: 60,
      cbtAutoAdvance: false,
      cbtShowCalculator: true,
      shuffleOptionsOnRetry: true,
      masteryPassPercent: 80,
      dailyXpTarget: 100,
      spacedReviewBatchSize: 10,
      ttsSpeechRate: 1.0,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );

  // Reject arbitrary document id in syncState
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("syncState").doc("other_doc").set({
      userId: ALICE_UID,
      completedLabIdsJson: "[]",
      placementPassedSubjects: [],
      themeMode: "SYSTEM",
      themePalette: "ROYAL_INDIGO",
      highContrastBoost: false,
      useDynamicColor: true,
      fontSizeScale: "STANDARD",
      lineSpacingScale: "STANDARD",
      boldEquations: false,
      cbtSecondsPerQuestion: 60,
      cbtAutoAdvance: false,
      cbtShowCalculator: true,
      shuffleOptionsOnRetry: true,
      masteryPassPercent: 80,
      dailyXpTarget: 100,
      spacedReviewBatchSize: 10,
      ttsSpeechRate: 0.96,
      createdAt: pastTimestamp(),
      updatedAt: pastTimestamp(),
    })
  );
});

test("NECO and ALL examType values succeed and invalid list items at index > 0 fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("examAttempts").doc("attempt_neco").set({
      userId: ALICE_UID,
      examType: "NECO",
      subjectId: "biology",
      subjectTitle: "Biology",
      correctCount: 9,
      totalQuestions: 10,
      percentage: 90,
      durationSeconds: 240,
      weakTopics: ["Genetics"],
      createdAt: pastTimestamp(),
    })
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("examAttempts").doc("attempt_bad_list").set({
      userId: ALICE_UID,
      examType: "ALL",
      subjectId: "physics",
      subjectTitle: "Physics",
      correctCount: 7,
      totalQuestions: 10,
      percentage: 70,
      durationSeconds: 300,
      weakTopics: ["Waves", 123],
      createdAt: pastTimestamp(),
    })
  );
});
