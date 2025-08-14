load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "bot",
    srcs = [
        "src/main/BotForm.scala",
        "src/main/BotJsonView.scala",
        "src/main/BotPlayer.scala",
        "src/main/Env.scala",
        "src/main/GameStateStream.scala",
        "src/main/OnlineApiUsers.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/chat",
        "//modules/common",
        "//modules/game",
        "//modules/memo",
        "//modules/round",
        "//modules/security",
        "//modules/socket",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_akka_akka_stream_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
