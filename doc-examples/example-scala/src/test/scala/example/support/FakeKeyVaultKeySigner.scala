package example.support

import com.azure.security.keyvault.keys.cryptography.models.SignatureAlgorithm
import io.micronaut.azure.secretmanager.signing.KeyVaultKeySigner
import jakarta.inject.Singleton

import java.nio.charset.StandardCharsets.UTF_8

/**
 * Stands in for the Key Vault backed signer, which needs a vault, and records the key and algorithm in the signature.
 */
@Singleton
class FakeKeyVaultKeySigner extends KeyVaultKeySigner:

  override def sign(keyName: String, algorithm: SignatureAlgorithm, data: Array[Byte]): Array[Byte] =
    s"$keyName:$algorithm:${String(data, UTF_8)}".getBytes(UTF_8)

  override def sign(keyName: String, data: Array[Byte]): Array[Byte] =
    sign(keyName, SignatureAlgorithm.ES256, data)
