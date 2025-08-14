load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "pool",
    srcs = [
        "src/main/Env.scala",
        "src/main/GameStarter.scala",
        "src/main/HookThieve.scala",
        "src/main/MatchMaking.scala",
        "src/main/PoolActor.scala",
        "src/main/PoolApi.scala",
        "src/main/PoolConfig.scala",
        "src/main/PoolList.scala",
        "src/main/PoolMember.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/game",
        "//modules/hub",
        "//modules/i18n",
        "//modules/playban",
        "//modules/rating",
        "//modules/socket",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
