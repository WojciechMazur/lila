load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "mailer",
    srcs = [
        "src/main/AutomaticEmail.scala",
        "src/main/Env.scala",
        "src/main/Mailer.scala",
        "src/main/package.scala",
    ],
    visibility = ["//:__subpackages__"],
    deps = [
        "//modules/common",
        "//modules/i18n",
        "//modules/memo",
        "//modules/user",
        "@maven//:com_lihaoyi_scalatags_2_13",
        "@maven//:com_softwaremill_macwire_macros_2_13",
        "@maven//:com_softwaremill_macwire_util_2_13",
        "@maven//:com_typesafe_akka_akka_actor_2_13",
        "@maven//:com_typesafe_play_play_2_13",
        "@maven//:com_typesafe_play_play_mailer_2_13",
        "@maven//:io_methvin_play_autoconfig_macros_2_13",
        "@maven//:joda_time_joda_time",
    ],
)
