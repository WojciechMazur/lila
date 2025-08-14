load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "search",
    srcs = [
        "src/main/ESClient.scala",
        "src/main/Env.scala",
        "src/main/PaginatorBuilder.scala",
        "src/main/Range.scala",
        "src/main/SearchReadApi.scala",
        "src/main/model.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:com_typesafe_play_play_ws_standalone_json_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:org_typelevel_alleycats_core_2_13",
    ],
)
