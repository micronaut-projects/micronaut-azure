import { MediaType } from "java:io.micronaut.http";
import { Controller, Get, Produces } from "java:io.micronaut.http.annotation";

@Controller("/hello")
export class HelloController {

    @Get()
    @Produces(MediaType.TEXT_PLAIN)
    index(): string {
        return "Hello World";
    }
}
