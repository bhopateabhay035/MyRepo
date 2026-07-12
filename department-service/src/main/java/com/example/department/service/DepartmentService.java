package com.example.department.service;

import com.example.department.model.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    Optional<Department> getDepartmentById(Long id);
    List<Department> getAllDepartments();
    Department createDepartment(String name);
    Department updateDepartment(Long id, String name);
    void deleteDepartment(Long id);
}
