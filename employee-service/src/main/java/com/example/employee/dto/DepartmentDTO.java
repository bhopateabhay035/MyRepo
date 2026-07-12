package com.example.employee.dto;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record DepartmentDTO(Long id, String name) {}
