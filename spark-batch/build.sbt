ThisBuild / scalaVersion := "2.12.18"
ThisBuild / version      := "0.1.0"

lazy val root = (project in file("."))
  .settings(
    name := "embersight-spark-batch",
    libraryDependencies ++= Seq(
      "org.apache.spark" %% "spark-core"  % "3.5.1" % Provided,
      "org.apache.spark" %% "spark-sql"   % "3.5.1" % Provided,
      "org.apache.spark" %% "spark-mllib" % "3.5.1" % Provided
    )
  )
