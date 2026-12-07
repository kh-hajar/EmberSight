ThisBuild / scalaVersion := "2.12.18"
ThisBuild / version      := "0.1.0"

lazy val root = (project in file("."))
  .settings(
    name := "embersight-producers",
    libraryDependencies ++= Seq(
      "org.apache.kafka" % "kafka-clients" % "3.6.1",
      "org.json4s"      %% "json4s-jackson" % "4.0.7",
      "org.scalatest"   %% "scalatest" % "3.2.18" % Test
    )
  )
