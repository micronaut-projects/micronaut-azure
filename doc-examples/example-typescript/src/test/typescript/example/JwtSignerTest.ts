import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { JwtSigner } from "./JwtSigner";

@MicronautTest
export class JwtSignerTest {
    @Inject private readonly jwtSigner!: JwtSigner;

    @Test
    signsWithTheDefaultAlgorithm(): void {
        const signature = this.jwtSigner.sign(new TextEncoder().encode("payload"));

        Assertions.assertEquals("jwt-signing-key:ES256:payload", new TextDecoder().decode(Uint8Array.from(signature)));
    }

    @Test
    signsWithAnExplicitAlgorithm(): void {
        const signature = this.jwtSigner.signWithAlgorithm(new TextEncoder().encode("payload"));

        Assertions.assertEquals("jwt-signing-key:RS256:payload", new TextDecoder().decode(Uint8Array.from(signature)));
    }
}
