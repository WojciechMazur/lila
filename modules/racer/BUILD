load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "racer",
    srcs = [
        "src/main/Env.scala",
        "src/main/RacerApi.scala",
        "src/main/RacerBsonHandlers.scala",
        "src/main/RacerJson.scala",
        "src/main/RacerLobby.scala",
        "src/main/RacerPlayer.scala",
        "src/main/RacerRace.scala",
        "src/main/RacerSocket.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/hub",
        "//modules/memo",
        "//modules/puzzle",
        "//modules/room",
        "//modules/socket",
        "//modules/storm",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
