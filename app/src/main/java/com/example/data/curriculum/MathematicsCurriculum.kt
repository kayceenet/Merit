package com.example.data.curriculum

object MathematicsCurriculum {

  val track: SubjectTrack by lazy {
    SubjectTrack(
      id = "mathematics",
      title = "Mathematics Specialization",
      shortName = "Mathematics",
      subtitle = "15 Zero-to-A1 lessons covering Number Bases, Sets, Algebra, Circle Theorems, Calculus & Probability",
      modules = module1And2 + MathematicsCurriculumPart2.module3And4 + listOf(MathematicsCurriculumPart3.module5),
      pastQuestions = MathematicsCurriculumPart3.pastQuestions,
    )
  }

  val module1And2: List<CourseModule> =
    listOf(
      CourseModule(
        id = "math_mod_1",
        subjectId = "mathematics",
        indexLabel = "Module 01",
        title = "Number Systems, Bases, Indices, Logarithms & Sets",
        summary = "Build rock-solid number sense from scratch: counting in Base 2–16, modular clock arithmetic, surds, indices, logs, and Venn diagrams.",
        lessons =
          listOf(
            MathTopic01Bases.lesson,

            MathTopic02Indices.lesson,

            MathTopic03Sets.lesson,
          ),
      ),

      CourseModule(
        id = "math_mod_2",
        subjectId = "mathematics",
        indexLabel = "Module 02",
        title = "Algebra, Quadratics, Polynomials, Sequences & Matrices",
        summary = "Master Variation, Inequalities, Factor/Remainder Theorems, AP/GP progressions, Binary Operations & Matrix Inverses.",
        lessons =
          listOf(
            MathTopic04Variation.lesson,

            MathTopic05Quadratics.lesson,

            MathTopic06Sequences.lesson,
          ),
      ),
    )
}
