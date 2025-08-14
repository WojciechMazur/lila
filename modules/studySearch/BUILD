load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "studySearch",
    srcs = [
        "src/main/Env.scala",
        "src/main/Fields.scala",
        "src/main/Query.scala",
        "src/main/StudySearchApi.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/hub",
        "//modules/search",
        "//modules/study",
        "//modules/tree",
        "//modules/user",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_akka_akka_stream_2_13",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:joda_time_joda_time",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
