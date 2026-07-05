package com.example;


import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import jakarta.inject.Inject;

@MicronautTest
class HelloControllerTest {

    @Inject
    @Client("/hello")
    HttpClient client;

    @Test
    void testHelloWorld() {
        String response = client.toBlocking().retrieve("/world/World");
        Assertions.assertEquals("Hello World!", response);
    }

    @Test
    void testHelloCustomName() {
        String response = client.toBlocking().retrieve("/world/Micronaut");
        Assertions.assertEquals("Hello Micronaut!", response);
    }

    @Test
    void testHttpStatus() {
        HttpResponse<String> response = client.toBlocking().exchange(
                HttpRequest.GET("/world/World"),
                String.class
        );
        Assertions.assertEquals(HttpStatus.OK, response.getStatus());
        Assertions.assertEquals("Hello World!", response.body());
    }
}
