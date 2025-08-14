load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "tree",
    srcs = [
        "src/main/Eval.scala",
        "src/main/tree.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
        "@maven//:org_lichess_scalachess_2_13",
    ],
)
