package example

import example.support.BlobEventListener
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.util.Using

class BlobFunctionTest:

  @Test
  def copiesTheBlobAndPublishesAnEvent(): Unit =
    Using.resource(BlobFunction()): function =>
      val result = function.copy("blob content")

      assertEquals("blob content", result)
      val listener = function.getApplicationContext.getBean(classOf[BlobEventListener])
      assertEquals(List("blob content"), listener.received.toList)
