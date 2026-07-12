package com.example.department.controller;

import com.example.department.model.Department;
import com.example.department.service.DepartmentService;
import io.micronaut.http.annotation.*;
import io.micronaut.http.HttpResponse;

import java.util.List;
import java.util.Optional;

@Controller("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @Get("/list")
    public List<Department> listAll() {
        return departmentService.getAllDepartments();
    }

    @Get("/view/{id}")
    public HttpResponse<Department> getById(@PathVariable Long id) {
        Optional<Department> department = departmentService.getDepartmentById(id);
        return department.map(HttpResponse::ok).orElse(HttpResponse.notFound());
    }

    @Post("/save")
    public HttpResponse<Department> create(@Body Department department) {
        Department created = departmentService.createDepartment(department.getName());
        return HttpResponse.created(created);
    }

    @Put("/edit/{id}")
    public HttpResponse<Department> update(@PathVariable Long id, @Body Department department) {
        try {
            Department updated = departmentService.updateDepartment(id, department.getName());
            return HttpResponse.ok(updated);
        } catch (RuntimeException e) {
            return HttpResponse.notFound();
        }
    }

    @Delete("/delete/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return HttpResponse.noContent();
    }
}
