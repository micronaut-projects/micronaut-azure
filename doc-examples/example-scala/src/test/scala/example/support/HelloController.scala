package example.support

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Produces

@Controller("/hello")
class HelloController:

  @Get
  @Produces(Array(MediaType.TEXT_PLAIN))
  def index(): String = "Hello World"
