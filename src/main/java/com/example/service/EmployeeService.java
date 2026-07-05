package com.example.service;

import com.example.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    Optional<Employee> getEmployeeById(Long id);
    List<Employee> getAllEmployees();
    Employee createEmployee(String username, String email, String employeeId, String department);
    Employee updateEmployee(Long id, String username, String email, String employeeId, String department);
    void deleteEmployee(Long id);
}
