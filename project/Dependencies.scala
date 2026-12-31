import sbt.*

object Dependencies {

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"         %% "ui-test-runner"         % "0.58.0",
    "org.scalatest"       %% "scalatest"              % "3.2.20",
    "com.vladsch.flexmark" % "flexmark-all"           % "0.64.8",
    "junit"                % "junit"                  % "4.13.2",
    "com.novocode"         % "junit-interface"        % "0.11",
    "com.typesafe"         % "config"                 % "1.4.10",
    ("org.mongodb.scala"  %% "mongo-scala-driver"     % "5.15.0").cross(CrossVersion.for3Use2_13),
    "com.typesafe.play"   %% "play-ahc-ws-standalone" % "2.2.18",
    "com.typesafe.play"   %% "play-json"              % "2.10.8"
  ).map(_ % Test)

}
