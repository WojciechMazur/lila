load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "importer",
    srcs = [
        "src/main/Chess960.scala",
        "src/main/Env.scala",
        "src/main/Importer.scala",
        "src/main/ImporterForm.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/game",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_play_play_joda_forms_2_13",
        "@maven//:org_lichess_compression_2_13",
        "@maven//:org_lichess_scalachess_2_13",
        "@maven//:org_typelevel_cats_core_2_13",
    ],
)
