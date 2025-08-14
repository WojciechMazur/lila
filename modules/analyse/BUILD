load("@rules_scala//scala:scala.bzl", "scala_library", "scala_test")

scala_library(
    name = "analyse",
    srcs = [
        "src/main/AccuracyCP.scala",
        "src/main/AccuracyPercent.scala",
        "src/main/Advice.scala",
        "src/main/AnalyseBsonHandlers.scala",
        "src/main/Analyser.scala",
        "src/main/Analysis.scala",
        "src/main/AnalysisRepo.scala",
        "src/main/Annotator.scala",
        "src/main/Env.scala",
        "src/main/ExternalEngine.scala",
        "src/main/Info.scala",
        "src/main/JsonView.scala",
        "src/main/RequesterApi.scala",
        "src/main/WinPercent.scala",
        "src/main/actorApi.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/memo",
        "//modules/tree",
        "//modules/user",
        "@maven//:com_roundeights_hasher_2_13",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)

scala_test(
    name = "analyse-tests",
    srcs = ["src/test/AccuracyPercentTest.scala"],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/analyse",
        "//modules/tree",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_specs2_specs2_junit_2_13",
    ],
)
