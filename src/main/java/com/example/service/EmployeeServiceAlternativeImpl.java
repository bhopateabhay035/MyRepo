package com.example.service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import io.micronaut.context.annotation.Primary;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Singleton
public class EmployeeServiceAlternativeImpl implements EmployeeService {
    private static final Logger LOG = LoggerFactory.getLogger(EmployeeServiceAlternativeImpl.class);
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceAlternativeImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        LOG.info("Alternative Service: Fetching employee with id {}", id);
        return employeeRepository.findById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        LOG.info("Alternative Service: Fetching all employees");
        return employeeRepository.findAll();
    }

    @Override
    public Employee createEmployee(String username, String email, String employeeId, String department) {
        LOG.info("Alternative Service: Creating employee {}", username);
        Employee employee = new Employee(null, username, email, employeeId, department);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, String username, String email, String employeeId, String department) {
        LOG.info("Alternative Service: Updating employee with id {}", id);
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
        LOG.info("Alternative Service: Deleting employee with id {}", id);
        employeeRepository.deleteById(id);
    }
}
