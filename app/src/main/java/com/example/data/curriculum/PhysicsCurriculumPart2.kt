package com.example.data.curriculum

object PhysicsCurriculumPart2 {

  val module3And4: List<CourseModule> =
    listOf(
      CourseModule(
        id = "phys_mod_3",
        subjectId = "physics",
        indexLabel = "Module 03",
        title = "Thermal Physics, Gas Laws, Waves & Optics",
        summary = "Understand temperature, expansion, specific/latent heat, sound harmonics in pipes, mirrors, lenses & total internal reflection.",
        lessons =
          listOf(
            PhysicsTopic08HeatExpansion.lesson,
            PhysicsTopic09Calorimetry.lesson,
            PhysicsTopic10WavesSound.lesson,
            PhysicsTopic11Optics.lesson,
          ),
      ),
      CourseModule(
        id = "phys_mod_4",
        subjectId = "physics",
        indexLabel = "Module 04",
        title = "Electrostatics, Capacitors & Current Electricity",
        summary = "Master Coulomb charges, capacitors in series/parallel, Ohm's law, EMF internal resistance, meters & kWh electricity bills.",
        lessons =
          listOf(
            PhysicsTopic12Electrostatics.lesson,
            PhysicsTopic13Circuits.lesson,
          ),
      ),
    )
}
