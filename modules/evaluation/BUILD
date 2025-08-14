load("@rules_scala//scala:scala.bzl", "scala_library", "scala_test")

scala_library(
    name = "evaluation",
    srcs = [
        "src/main/AccountAction.scala",
        "src/main/Display.scala",
        "src/main/EvaluationBsonHandlers.scala",
        "src/main/GameAssessments.scala",
        "src/main/PlayerAggregateAssessment.scala",
        "src/main/PlayerAssessment.scala",
        "src/main/PlayerFlags.scala",
        "src/main/Statistics.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/analyse",
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/user",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)

scala_test(
    name = "evaluation-tests",
    srcs = ["src/test/StatisticsTest.scala"],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/evaluation",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_specs2_specs2_junit_2_13",
    ],
)
