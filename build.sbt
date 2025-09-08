name := """portfolio-play"""
organization := "com.portfolio"

version := "1.0-SNAPSHOT"

lazy val root = (project in file(".")).enablePlugins(PlayJava)

scalaVersion := "2.13.15"

// Remove javaHome setting - will use system default

libraryDependencies += guice
libraryDependencies += "mysql" % "mysql-connector-java" % "8.0.33"
libraryDependencies += "at.favre.lib" % "bcrypt" % "0.10.2"

// Testing libraries for dealing with CompletionStage...
libraryDependencies += "org.assertj" % "assertj-core" % "3.24.2" % Test
libraryDependencies += "org.awaitility" % "awaitility" % "4.2.1" % Test

Test / testOptions += Tests.Argument(TestFrameworks.JUnit, "-a", "-v")