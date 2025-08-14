load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "irc",
    srcs = [
        "src/main/Env.scala",
        "src/main/IrcApi.scala",
        "src/main/ZulipClient.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/hub",
        "//modules/memo",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:com_typesafe_play_play_ws_standalone_json_2_13",
        "@maven//:joda_time_joda_time",
    ],
)
