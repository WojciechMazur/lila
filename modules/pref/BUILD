load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "pref",
    srcs = [
        "src/main/Env.scala",
        "src/main/FormCompatLayer.scala",
        "src/main/JsonView.scala",
        "src/main/PieceSet.scala",
        "src/main/Pref.scala",
        "src/main/PrefApi.scala",
        "src/main/PrefCateg.scala",
        "src/main/PrefForm.scala",
        "src/main/PrefHandlers.scala",
        "src/main/RequestPref.scala",
        "src/main/SoundSet.scala",
        "src/main/Theme.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/db",
        "//modules/memo",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
