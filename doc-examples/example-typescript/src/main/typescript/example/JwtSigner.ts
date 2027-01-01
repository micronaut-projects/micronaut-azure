import { SignatureAlgorithm } from "java:com.azure.security.keyvault.keys.cryptography.models";
import { KeyVaultKeySigner } from "java:io.micronaut.azure.secretmanager.signing";
import { Singleton } from "java:jakarta.inject";
import type { bytes } from "micronaut";

// tag::class[]
@Singleton
export class JwtSigner {

    constructor(private readonly signer: KeyVaultKeySigner) { // <1>
    }

    sign(payload: bytes): bytes {
        return this.signer.sign("jwt-signing-key", payload); // <2>
    }
    // end::class[]

    signWithAlgorithm(payload: bytes): bytes {
        // tag::algorithm[]
        const signature = this.signer.sign("jwt-signing-key", SignatureAlgorithm.RS256, payload);
        // end::algorithm[]
        return signature;
    }
    // tag::class[]
}
// end::class[]
