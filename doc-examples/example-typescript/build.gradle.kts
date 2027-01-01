plugins {
    id("java-library")
    id("io.micronaut.build.internal.azure-base")
    id("io.micronaut.build.internal.typescript")
}

// The examples of the guide, in TypeScript
dependencies {
    implementation(platform(mn.micronaut.core.bom))
    implementation(platform(projects.micronautAzureBom))
    implementation("io.micronaut:micronaut-context-typescript")
    implementation(projects.micronautAzureSecretManager)
    implementation(libs.azure.storage.blob)

    // The Java classes of the tests (the function and a signer without Key Vault) are processed by javac
    testAnnotationProcessor(platform(mn.micronaut.core.bom))
    testAnnotationProcessor(mn.micronaut.inject.java)

    testImplementation(projects.micronautAzureFunctionHttp)
    testImplementation(libs.managed.azure.functions.java.library)
    testImplementation(mnTest.micronaut.test.junit5)
    testRuntimeOnly(mnTest.junit.jupiter.engine)
    testRuntimeOnly(mnTest.junit.platform.launcher)
    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(mnSerde.micronaut.serde.jackson)
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    // The blob service endpoint read by example.BlobServiceFactory
    environment("AZURE_BLOB_ENDPOINT", "https://example.blob.core.windows.net")
}
