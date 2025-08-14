load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "tv",
    srcs = [
        "src/main/ChannelSyncActor.scala",
        "src/main/Env.scala",
        "src/main/Tv.scala",
        "src/main/TvSyncActor.scala",
        "src/main/actorApi.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/game",
        "//modules/hub",
        "//modules/memo",
        "//modules/round",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
