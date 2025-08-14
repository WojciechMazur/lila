load("@rules_scala//scala:scala.bzl", "scala_library", "scala_test")

scala_library(
    name = "blog",
    srcs = [
        "src/main/BlogApi.scala",
        "src/main/BlogTransform.scala",
        "src/main/Env.scala",
        "src/main/LastPostCache.scala",
        "src/main/MiniPost.scala",
        "src/main/Notifier.scala",
        "src/main/PrismicPaginator.scala",
        "src/main/Youtube.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/memo",
        "//modules/timeline",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_ws_standalone_json_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:io_prismic_scala_kit_2_13",
        "@maven//:joda_time_joda_time",
    ],
)

scala_test(
    name = "blog-tests",
    srcs = [
        "src/test/Fixtures.scala",
        "src/test/YoutubeTest.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/blog",
        "@maven//:org_specs2_specs2_junit_2_13",
    ],
)
