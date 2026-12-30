package example

import com.microsoft.azure.functions.annotation.BlobOutput
import com.microsoft.azure.functions.annotation.BlobTrigger
import com.microsoft.azure.functions.annotation.FunctionName
import com.microsoft.azure.functions.annotation.StorageAccount
import io.micronaut.azure.function.AzureFunction
import io.micronaut.context.event.ApplicationEvent
import io.micronaut.context.event.ApplicationEventPublisher
import jakarta.inject.Inject

import scala.compiletime.uninitialized

class BlobFunction extends AzureFunction: // <1>

  @Inject
  var eventPublisher: ApplicationEventPublisher[BlobFunction.BlobEvent] = uninitialized // <2>

  @FunctionName("copy")
  @StorageAccount("AzureWebJobsStorage")
  @BlobOutput(name = "$return", path = "samples-output-java/{name}") // <3>
  def copy(@BlobTrigger(name = "blob", path = "samples-input-java/{name}") content: String): String =
    eventPublisher.publishEvent(BlobFunction.BlobEvent(content)) // <4>
    content

object BlobFunction:

  class BlobEvent(content: String) extends ApplicationEvent(content)
