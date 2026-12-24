plugins {
    id("io.micronaut.build.internal.azure-example")
    scala
}

val scalaLibraryVersion = libs.versions.scala.get()

micronaut {
    version(libs.versions.micronaut.platform.get())
}

// The examples of the guide in Scala, with the same classes and tests as example-java
dependencies {
    // The compiler plugin does the work of the annotation processor. It is published once per full Scala version.
    scalaCompilerPlugins(libs.micronaut.inject.scala)

    implementation(libs.scala3.library)
    runtimeOnly(libs.micronaut.runtime.scala)
    implementation(projects.micronautAzureFunctionHttp)
    implementation(projects.micronautAzureSecretManager)
    implementation(libs.jakarta.inject.api)
    implementation(libs.managed.azure.functions.java.library)
    implementation(libs.azure.storage.blob)

    testImplementation(mnTest.micronaut.test.junit5)
    testRuntimeOnly(mnTest.junit.jupiter.engine)
    testRuntimeOnly(mnTest.junit.platform.launcher)
    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(mnSerde.micronaut.serde.jackson)
}

// The compiler plugin runs processors from the compile classpath, so they need their runtime dependencies there, and
// jars rather than classes directories, because they are found through META-INF/services
listOf("compileClasspath", "testCompileClasspath").forEach {
    configurations.named(it) {
        attributes {
            attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
            attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.JAR))
        }
    }
}

// Gradle derives the compiler from the scala3-library on the classpath, and the compiler plugin only works with the
// Scala version it was built for, so no dependency may change that version. The zinc configuration holds the
// incremental compiler of Gradle, which needs Scala 2.13.
configurations.configureEach {
    if (name != "zinc") {
        resolutionStrategy.eachDependency {
            if (requested.group == "org.scala-lang") {
                useVersion(scalaLibraryVersion)
                because("the Micronaut compiler plugin only works with the Scala version it was built for")
            }
        }
    }
}

tasks.withType<ScalaCompile>().configureEach {
    // Scala does not use the annotation processor path, which the Micronaut Gradle plugin adds processors to
    options.annotationProcessorPath = files()
    // Without this Gradle asks for Java 8 bytecode, which Scala 3.9 rejects
    scalaCompileOptions.additionalParameters.add("-release:25")
    // The compiler plugin uses the javax.lang.model API, which the compiler process does not always load by itself
    scalaCompileOptions.forkOptions.jvmArgs = listOf("--add-modules=java.compiler")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    // The blob service endpoint read by example.BlobServiceFactory
    environment("AZURE_BLOB_ENDPOINT", "https://example.blob.core.windows.net")
}
