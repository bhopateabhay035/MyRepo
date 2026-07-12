package com.example.employee.client;

import com.example.employee.dto.DepartmentDTO;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.client.annotation.Client;
import reactor.core.publisher.Mono;

@Client("department-service")
public interface DepartmentClient {
    @Get("/departments/{id}")
    Mono<DepartmentDTO> getDepartmentById(Long id);
}
