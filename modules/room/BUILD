load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "room",
    srcs = [
        "src/main/RoomSocket.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/chat",
        "//modules/common",
        "//modules/hub",
        "//modules/socket",
        "//modules/user",
        "@maven//:com_typesafe_play_play_json_joda_2_13",
    ],
)
