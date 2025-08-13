load("@gazelle//:def.bzl", "gazelle", "gazelle_binary")
load("@rules_scala//scala:scala_toolchain.bzl", "scala_toolchain")

# foursquare/scala-gazelle
# gazelle:scala_infer_recursive_modules true
# gazelle:resolve scala com.softwaremill.macwire  @maven//:com_softwaremill_macwire_macros_2_13
# gazelle:scala_forced_transitive_deps @maven//:com_softwaremill_macwire_macros_2_13 @maven//:com_softwaremill_macwire_util_2_13
# gazelle:java_exclude_artifact //app
# gazelle:exclude **/target

gazelle_binary(
    name = "scala_gazelle",
    languages = ["@scala_gazelle//scala"],
)

gazelle(
    name = "gazelle",
    data = ["//:maven_install.json"],
    gazelle = ":scala_gazelle",
)

scala_toolchain(
    name = "default_scala_toolchain",
    dependency_mode = "transitive",
    dependency_tracking_method = "ast",
    scalacopts = [
        "-explaintypes",
        "-feature",
        "-language:higherKinds",
        "-language:implicitConversions",
        "-language:postfixOps",
        "-Ymacro-annotations",
        "-quickfix:any",
        "-unchecked",
        "-Xcheckinit",
        "-Xlint:adapted-args",
        "-Xlint:constant",
        "-Xlint:delayedinit-select",
        "-Xlint:deprecation",
        "-Xlint:inaccessible",
        "-Xlint:infer-any",
        "-Xlint:missing-interpolator",
        "-Xlint:nullary-unit",
        "-Xlint:option-implicit",
        "-Xlint:package-object-classes",
        "-Xlint:poly-implicit-overload",
        "-Xlint:private-shadow",
        "-Xlint:stars-align",
        "-Xlint:type-parameter-shadow",
        "-Wdead-code",
        "-Wextra-implicit",
        "-Wunused:patvars",
        "-Wvalue-discard",
    ],
    strict_deps_mode = "off",
)

toolchain(
    name = "scala_toolchain",
    toolchain = ":default_scala_toolchain",
    toolchain_type = "@rules_scala//scala:toolchain_type",
)
