package example

import com.azure.security.keyvault.keys.cryptography.models.SignatureAlgorithm
import io.micronaut.azure.secretmanager.signing.KeyVaultKeySigner
import jakarta.inject.Singleton

// tag::class[]
@Singleton
class JwtSigner(signer: KeyVaultKeySigner): // <1>

  def sign(payload: Array[Byte]): Array[Byte] =
    signer.sign("jwt-signing-key", payload) // <2>
// end::class[]

  def signWithAlgorithm(payload: Array[Byte]): Array[Byte] =
    // tag::algorithm[]
    val signature = signer.sign("jwt-signing-key", SignatureAlgorithm.RS256, payload)
    // end::algorithm[]
    signature
