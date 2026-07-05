package com.example.service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import io.micronaut.context.annotation.Primary;
import jakarta.inject.Singleton;
import java.util.List;
import java.util.Optional;

@Singleton
@Primary
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee createEmployee(String username, String email, String employeeId, String department) {
        Employee employee = new Employee(null, username, email, employeeId, department);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, String username, String email, String employeeId, String department) {
        return employeeRepository.findById(id).map(employee -> {
            employee.setUsername(username);
            employee.setEmail(email);
            employee.setEmployeeId(employeeId);
            employee.setDepartment(department);
            return employeeRepository.save(employee);
        }).orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
