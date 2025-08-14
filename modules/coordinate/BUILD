load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "coordinate",
    srcs = [
        "src/main/CoordinateApi.scala",
        "src/main/CoordinateForm.scala",
        "src/main/Env.scala",
        "src/main/Score.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
