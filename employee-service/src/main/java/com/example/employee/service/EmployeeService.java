package com.example.employee.service;

import com.example.employee.model.Employee;
import com.example.employee.dto.EmployeeResponse;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Optional<Employee> getEmployeeById(Long id);
    Mono<EmployeeResponse> getEmployeeWithDepartment(Long id);
    List<Employee> getAllEmployees();
    Employee createEmployee(String username, String email, String employeeId, Long departmentId);
    Employee updateEmployee(Long id, String username, String email, String employeeId, Long departmentId);
    void deleteEmployee(Long id);
}
