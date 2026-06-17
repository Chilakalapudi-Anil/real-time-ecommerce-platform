ThisBuild / scalaVersion := "2.12.18"

lazy val root = (project in file("."))
  .settings(
    name := "spark-streaming",
    version := "1.0"
  )

libraryDependencies ++= Seq(

  "org.apache.spark" %% "spark-core" % "3.5.1",
  "org.apache.spark" %% "spark-sql" % "3.5.1",

  "org.apache.spark" %% "spark-sql-kafka-0-10" % "3.5.1",

  "org.postgresql" % "postgresql" % "42.7.3"
)