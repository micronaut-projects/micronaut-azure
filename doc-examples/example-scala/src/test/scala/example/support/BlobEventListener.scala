package example.support

import example.BlobFunction
import io.micronaut.context.event.ApplicationEventListener
import jakarta.inject.Singleton

import scala.collection.mutable.ListBuffer

@Singleton
class BlobEventListener extends ApplicationEventListener[BlobFunction.BlobEvent]:

  val received: ListBuffer[String] = ListBuffer.empty

  override def onApplicationEvent(event: BlobFunction.BlobEvent): Unit =
    received += event.getSource.asInstanceOf[String]
