load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "socket",
    srcs = [
        "src/main/AnaDests.scala",
        "src/main/AnaDrop.scala",
        "src/main/AnaMove.scala",
        "src/main/Env.scala",
        "src/main/RemoteSocket.scala",
        "src/main/Socket.scala",
        "src/main/Step.scala",
        "src/main/UserLagCache.scala",
        "src/main/model.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/hub",
        "//modules/memo",
        "//modules/tree",
        "@maven//:com_github_blemale_scaffeine_2_13",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:io_lettuce_lettuce_core",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_typelevel_alleycats_core_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)
