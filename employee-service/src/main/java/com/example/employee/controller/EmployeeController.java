package com.example.employee.controller;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;
import com.example.employee.dto.EmployeeResponse;
import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;
import jakarta.inject.Inject;
import java.util.concurrent.CompletableFuture;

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
    public HttpResponse<EmployeeResponse> getById(@PathVariable Long id) {
        try {
            EmployeeResponse response = employeeService.getEmployeeWithDepartment(id);
            return HttpResponse.ok(response);
        } catch (com.example.employee.exception.ResourceNotFoundException e) {
            return HttpResponse.notFound();
        } catch (Exception e) {
            return HttpResponse.serverError();
        }
    }

    @Post("/save")
    public HttpResponse<Employee> create(@Body Employee employee) {
        try {
            Employee created = employeeService.createEmployee(
                    employee.getUsername(),
                    employee.getEmail(),
                    employee.getEmployeeId(),
                    employee.getDepartmentId()
            );
            return HttpResponse.created(created);
        } catch (Exception e) {
            return HttpResponse.badRequest();
        }
    }


    @Put("/edit/{id}")
    public HttpResponse<Employee> update(@PathVariable Long id, @Body Employee employee) {
        try {
            Employee updated = employeeService.updateEmployee(
                    id,
                    employee.getUsername(),
                    employee.getEmail(),
                    employee.getEmployeeId(),
                    employee.getDepartmentId()
            );
            return HttpResponse.ok(updated);
        } catch (com.example.employee.exception.ResourceNotFoundException e) {
            return HttpResponse.notFound();
        } catch (Exception e) {
            return HttpResponse.serverError();
        }
    }

    @Delete("/delete/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return HttpResponse.noContent();
        } catch (Exception e) {
            return HttpResponse.serverError();
        }
    }
}
