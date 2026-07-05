package com.example.controller;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

@Controller("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Get("/list")
    public List<Employee> listAll() {
        return employeeService.getAllEmployees();
    }

    @Get("/view/{id}")
    public HttpResponse<Employee> getById(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        return employee.map(HttpResponse::ok).orElse(HttpResponse.notFound());
    }

    @Post("/save")
    public HttpResponse<Employee> create(@Body Employee employee) {
        Employee created = employeeService.createEmployee(
                employee.getUsername(),
                employee.getEmail(),
                employee.getEmployeeId(),
                employee.getDepartment()
        );
        return HttpResponse.created(created);
    }

    @Put("/edit/{id}")
    public HttpResponse<Employee> update(@PathVariable Long id, @Body Employee employee) {
        try {
            Employee updated = employeeService.updateEmployee(
                    id,
                    employee.getUsername(),
                    employee.getEmail(),
                    employee.getEmployeeId(),
                    employee.getDepartment()
            );
            return HttpResponse.ok(updated);
        } catch (RuntimeException e) {
            return HttpResponse.notFound();
        }
    }

    @Delete("/delete/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return HttpResponse.noContent();
    }
}
