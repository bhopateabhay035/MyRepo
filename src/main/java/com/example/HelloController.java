package com.example;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.MediaType;

@Controller("/hello")
public class HelloController {

    @Get(value = "/world/{name}", produces = MediaType.TEXT_PLAIN)
    public String index(String name) {
        return "Hello " + name + "!";
    }
}
