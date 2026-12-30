package example

import com.azure.storage.blob.BlobServiceClient
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.compiletime.uninitialized

// AZURE_BLOB_ENDPOINT is set by the Gradle build for the tests
@MicronautTest
class BlobServiceFactoryTest:

  @Inject
  var blobServiceClient: BlobServiceClient = uninitialized

  @Test
  def createsTheBlobServiceClient(): Unit =
    assertEquals("https://example.blob.core.windows.net", blobServiceClient.getAccountUrl)
