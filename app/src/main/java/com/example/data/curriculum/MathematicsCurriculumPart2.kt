package com.example.data.curriculum

object MathematicsCurriculumPart2 {

  val module3And4: List<CourseModule> =
    listOf(
      CourseModule(
        id = "math_mod_3",
        subjectId = "mathematics",
        indexLabel = "Module 03",
        title = "Matrices, Polygons, Circle Theorems & Mensuration",
        summary = "Master 2×2 determinants & inverses, polygon angle sums, all 7 Circle Theorems, loci, sectors, cones, cylinders, spheres & frustums.",
        lessons =
          listOf(
            MathTopic07Matrices.lesson,

            MathTopic08Polygons.lesson,

            MathTopic09CircleLoci.lesson,

            MathTopic10Mensuration.lesson,
          ),
      ),

      CourseModule(
        id = "math_mod_4",
        subjectId = "mathematics",
        indexLabel = "Module 04",
        title = "Trigonometry, Bearings & Coordinate Geometry",
        summary = "Master SOHCAHTOA, CAST quadrants, Sine & Cosine Rules, 3-figure bearings, elevation angles, line equations & perpendicular bisectors.",
        lessons =
          listOf(
            MathTopic11TrigBearings.lesson,

            MathTopic12CoordGeom.lesson,
          ),
      ),
    )
}
