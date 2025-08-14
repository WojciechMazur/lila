load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "event",
    srcs = [
        "src/main/BsonHandlers.scala",
        "src/main/Env.scala",
        "src/main/Event.scala",
        "src/main/EventApi.scala",
        "src/main/EventForm.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/i18n",
        "//modules/memo",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
