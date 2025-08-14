load("@rules_scala//scala:scala.bzl", "scala_library")

scala_library(
    name = "appeal",
    srcs = [
        "src/main/Appeal.scala",
        "src/main/AppealApi.scala",
        "src/main/BsonHandlers.scala",
        "src/main/Env.scala",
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
        "@maven//:joda_time_joda_time",
        "@maven//:org_reactivemongo_reactivemongo_2_13",
        "@maven//:org_reactivemongo_reactivemongo_bson_api_2_13",
    ],
)
