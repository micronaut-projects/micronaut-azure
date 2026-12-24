package example

import com.microsoft.azure.functions.HttpMethod
import io.micronaut.azure.function.http.DefaultExecutionContext
import io.micronaut.http.HttpStatus
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.util.Using

class MyHttpFunctionTest:

  @Test
  def routesRequestsToControllers(): Unit =
    Using.resource(MyHttpFunction()): function =>
      val request = function.request(HttpMethod.GET, "/hello").buildEncoded()
      val response = function.invoke(request, DefaultExecutionContext())

      assertEquals(HttpStatus.OK.getCode, response.getStatusCode)
      assertEquals("Hello World", response.getBody)
