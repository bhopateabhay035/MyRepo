package com.example.employee.dto;

import io.micronaut.serde.annotation.Serdeable;
import com.example.employee.model.Employee;

@Serdeable
public record EmployeeResponse(Employee employee, String departmentName) {}
