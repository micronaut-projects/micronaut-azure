import { TokenCredential } from "java:com.azure.core.credential";
import { BlobServiceClient, BlobServiceClientBuilder } from "java:com.azure.storage.blob";
import { Factory } from "java:io.micronaut.context.annotation";
import { Singleton } from "java:jakarta.inject";
import { System } from "java:java.lang";

//tag::class[]
@Factory
export class BlobServiceFactory {  // <1>

    @Singleton
    blobServiceClient(tokenCredential: TokenCredential): BlobServiceClient {  // <2>
        return new BlobServiceClientBuilder()  // <3>
            .credential(tokenCredential)
            .endpoint(System.getenv("AZURE_BLOB_ENDPOINT"))
            .buildClient();
    }
}
//end::class[]
