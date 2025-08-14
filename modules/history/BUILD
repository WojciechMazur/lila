load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "history",
    srcs = [
        "src/main/Env.scala",
        "src/main/History.scala",
        "src/main/HistoryApi.scala",
        "src/main/RatingChartApi.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/game",
        "//modules/i18n",
        "//modules/memo",
        "//modules/rating",
        "//modules/user",
        "@maven//:com_softwaremill_common_tagging_2_13",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
