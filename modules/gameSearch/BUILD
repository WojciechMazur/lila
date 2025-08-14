load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "gameSearch",
    srcs = [
        "src/main/Clocking.scala",
        "src/main/Env.scala",
        "src/main/Fields.scala",
        "src/main/GameSearchApi.scala",
        "src/main/GameSearchForm.scala",
        "src/main/Query.scala",
        "src/main/Sorting.scala",
        "src/main/UserGameSearch.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/game",
        "//modules/i18n",
        "//modules/rating",
        "//modules/search",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
