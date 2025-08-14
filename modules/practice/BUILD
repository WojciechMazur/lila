load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "practice",
    srcs = [
        "src/main/BSONHandlers.scala",
        "src/main/Env.scala",
        "src/main/JsonView.scala",
        "src/main/PracticeApi.scala",
        "src/main/PracticeConfig.scala",
        "src/main/PracticeGoal.scala",
        "src/main/PracticeProgress.scala",
        "src/main/PracticeStructure.scala",
        "src/main/UserPractice.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/memo",
        "//modules/study",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
