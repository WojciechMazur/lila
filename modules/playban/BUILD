load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "playban",
    srcs = [
        "src/main/Env.scala",
        "src/main/PlaybanApi.scala",
        "src/main/PlaybanFeedback.scala",
        "src/main/RageSit.scala",
        "src/main/model.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/chat",
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/hub",
        "//modules/memo",
        "//modules/msg",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
        "@maven//:org_typelevel_alleycats_core_2_13",
    ],
)
