load("@rules_scala//scala:scala.bzl", "scala_library", "scala_test")

scala_library(
    name = "opening",
    srcs = [
        "src/main/Env.scala",
        "src/main/Opening.scala",
        "src/main/OpeningApi.scala",
        "src/main/OpeningConfig.scala",
        "src/main/OpeningExplorer.scala",
        "src/main/OpeningPage.scala",
        "src/main/OpeningQuery.scala",
        "src/main/OpeningSearch.scala",
        "src/main/OpeningWiki.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/memo",
        "//modules/user",
        "@maven//:com_softwaremill_common_tagging_2_13",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:com_typesafe_play_play_ws_standalone_json_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)

scala_test(
    name = "opening-tests",
    srcs = [
        "src/test/OpeningSearchTest.scala",
        "src/test/OpeningTest.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/opening",
        "@maven//:org_specs2_specs2_junit_2_13",
    ],
)
