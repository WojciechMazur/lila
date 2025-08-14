load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "learn",
    srcs = [
        "src/main/BSONHandlers.scala",
        "src/main/Env.scala",
        "src/main/JSONHandlers.scala",
        "src/main/LearnApi.scala",
        "src/main/LearnProgress.scala",
        "src/main/StageProgress.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/user",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)
