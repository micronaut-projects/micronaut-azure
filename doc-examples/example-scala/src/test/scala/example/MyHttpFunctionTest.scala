package example

import com.microsoft.azure.functions.HttpMethod
import io.micronaut.http.HttpStatus
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.util.Using

class MyHttpFunctionTest:

  @Test
  def routesRequestsToControllers(): Unit =
    Using.resource(MyHttpFunction()): function =>
      val response = function.request(HttpMethod.GET, "/hello").invoke()

      assertEquals(HttpStatus.OK.getCode, response.getStatusCode)
      assertEquals("Hello World", response.getBody)
