import play.core.PlayVersion.current
import sbt.*

object AppDependencies {

  val bootstrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"        %% "bootstrap-backend-play-30" % bootstrapVersion exclude("org.apache.commons", "commons-lang3"),
    "ch.qos.logback"     % "logback-core"               % "1.6.8",
    "ch.qos.logback"     % "logback-classic"            % "1.6.8",
    "at.yawk.lz4"        % "lz4-java"                   % "1.8.1",
    "org.mozilla"        % "rhino"                      % "1.9.3" ,
    "org.apache.commons" % "commons-lang3"              % "3.22.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"            %% "bootstrap-test-play-30" % bootstrapVersion ,
    "org.scalatest"          %% "scalatest"              % "3.2.19"         ,
    "org.playframework"      %% "play-test"              % current          ,
    "org.scalatestplus.play" %% "scalatestplus-play"     % "7.0.2"
  ).map(_ % Test)
}
