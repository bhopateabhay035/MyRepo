package com.example.employee.service;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.client.DepartmentClient;
import com.example.employee.dto.DepartmentDTO;
import com.example.employee.dto.EmployeeResponse;
import io.micronaut.context.annotation.Primary;
import jakarta.inject.Singleton;
import com.example.employee.exception.ResourceNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Singleton
@Primary
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentClient departmentClient;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentClient departmentClient) {
        this.employeeRepository = employeeRepository;
        this.departmentClient = departmentClient;
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public EmployeeResponse getEmployeeWithDepartment(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new com.example.employee.exception.ResourceNotFoundException("Employee not found with id: " + id));

        String deptName = "Unknown";
        try {
            DepartmentDTO dept = departmentClient.getDepartmentById(employee.getDepartmentId());
            if (dept != null) {
                deptName = dept.name();
            }
        } catch (Exception e) {
            // Log error here
            deptName = "Department Service Unavailable";
        }

        return new EmployeeResponse(employee, deptName);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee createEmployee(String username, String email, String employeeId, Long departmentId) {
        Employee employee = new Employee(null, username, email, employeeId, departmentId);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, String username, String email, String employeeId, Long departmentId) {
        return employeeRepository.findById(id).map(employee -> {
            employee.setUsername(username);
            employee.setEmail(email);
            employee.setEmployeeId(employeeId);
            employee.setDepartmentId(departmentId);
            return employeeRepository.save(employee);
        }).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
