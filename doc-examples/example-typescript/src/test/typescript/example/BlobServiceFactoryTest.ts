import { BlobServiceClient } from "java:com.azure.storage.blob";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";

// AZURE_BLOB_ENDPOINT is set by the Gradle build for the tests
@MicronautTest
export class BlobServiceFactoryTest {
    @Inject private readonly blobServiceClient!: BlobServiceClient;

    @Test
    createsTheBlobServiceClient(): void {
        Assertions.assertEquals("https://example.blob.core.windows.net", this.blobServiceClient.getAccountUrl());
    }
}
