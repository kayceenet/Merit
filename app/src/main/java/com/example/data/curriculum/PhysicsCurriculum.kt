package com.example.data.curriculum

object PhysicsCurriculum {

  val track: SubjectTrack by lazy {
    SubjectTrack(
      id = "physics",
      title = "Physics Specialization",
      shortName = "Physics",
      subtitle = "16 Zero-to-A1 lessons covering Mechanics, Heat, Waves, Optics, Circuits & Nuclear Physics",
      modules = module1And2 + PhysicsCurriculumPart2.module3And4 + listOf(PhysicsCurriculumPart3.module5),
      pastQuestions = PhysicsCurriculumPart3.pastQuestions,
    )
  }

  val module1And2: List<CourseModule> =
    listOf(
      CourseModule(
        id = "phys_mod_1",
        subjectId = "physics",
        indexLabel = "Module 01",
        title = "Measurements, Vectors & Motion from Scratch",
        summary = "Start from zero: SI units, reading vernier/micrometers, arrows (vectors), motion graphs, projectiles, and Newton's laws.",
        lessons =
          listOf(
            PhysicsTopic01Units.lesson,
            PhysicsTopic02Vectors.lesson,
            PhysicsTopic03Kinematics.lesson,
            PhysicsTopic04Newton.lesson,
          ),
      ),
      CourseModule(
        id = "phys_mod_2",
        subjectId = "physics",
        indexLabel = "Module 02",
        title = "Work, Energy, Machines, SHM & Fluid Statics",
        summary = "Master energy conservation, levers/pulleys/inclines, simple harmonic oscillation, and fluid pressure/upthrust.",
        lessons =
          listOf(
            PhysicsTopic05WorkMachines.lesson,
            PhysicsTopic06ShmCircular.lesson,
            PhysicsTopic07FluidsElasticity.lesson,
          ),
      ),
    )
}
