load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "quote",
    srcs = ["src/main/Quote.scala"],
    visibility = ["//:__subpackages__"],
    deps = ["@maven//:com_typesafe_play_play_json_joda_2_13"],
)
