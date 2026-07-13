package com.example.employee.handler;

import com.example.employee.exception.ResourceNotFoundException;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;

@Produces
@Singleton
public class ResourceNotFoundHandler implements ExceptionHandler<ResourceNotFoundException, HttpResponse<?>> {

    @Override
    public HttpResponse<?> handle(HttpRequest request, ResourceNotFoundException exception) {
        return HttpResponse.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(HttpStatus.NOT_FOUND.getCode(), exception.getMessage()));
    }

    public record ErrorResponse(int status, String message) {}
}
