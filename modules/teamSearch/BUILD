load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "teamSearch",
    srcs = [
        "src/main/Env.scala",
        "src/main/Fields.scala",
        "src/main/Query.scala",
        "src/main/TeamSearchApi.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/search",
        "//modules/team",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_akka_akka_stream_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
    ],
)
