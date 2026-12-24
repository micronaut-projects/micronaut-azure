package example

import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import jakarta.inject.Inject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import java.nio.charset.StandardCharsets.UTF_8
import scala.compiletime.uninitialized

@MicronautTest
class JwtSignerTest:

  @Inject
  var jwtSigner: JwtSigner = uninitialized

  @Test
  def signsWithTheDefaultAlgorithm(): Unit =
    val signature = jwtSigner.sign("payload".getBytes(UTF_8))

    assertEquals("jwt-signing-key:ES256:payload", String(signature, UTF_8))

  @Test
  def signsWithAnExplicitAlgorithm(): Unit =
    val signature = jwtSigner.signWithAlgorithm("payload".getBytes(UTF_8))

    assertEquals("jwt-signing-key:RS256:payload", String(signature, UTF_8))
