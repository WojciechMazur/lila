load("@rules_scala//scala:scala.bzl", "scala_library", "scala_test")

scala_library(
    name = "shutup",
    srcs = [
        "src/main/Analyser.scala",
        "src/main/Dictionary.scala",
        "src/main/Env.scala",
        "src/main/PublicLine.scala",
        "src/main/ShutupApi.scala",
        "src/main/model.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/hub",
        "//modules/relation",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)

scala_test(
    name = "shutup-tests",
    srcs = ["src/test/AnalyserTest.scala"],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/shutup",
        "@maven//:org_specs2_specs2_junit_2_13",
    ],
)
