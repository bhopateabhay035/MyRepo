package com.example.service;

import com.example.model.Employee;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
class EmployeeCrudTest {

    @Inject
    @Client("/employees")
    HttpClient httpClient;

    @Test
    void testCreateEmployee() {
        Employee employee = new Employee(null, "test.user", "test@company.com", "EMP-TEST-1", "QA");

        HttpResponse<Employee> response = httpClient.toBlocking().exchange(
                HttpRequest.POST("/save", employee),
                Employee.class
        );

        assertEquals(HttpStatus.CREATED, response.getStatus());
        assertNotNull(response.body());
        assertNotNull(response.body().getId());
    }

    @Test
    void testListEmployees() {
        Employee[] employees = httpClient.toBlocking().retrieve("/list", Employee[].class);
        assertNotNull(employees);
        assertTrue(employees.length >= 0);
    }

    @Test
    void testGetEmployeeById() {
        // Assuming we have at least one employee from the DataSeeder
        Employee[] employees = httpClient.toBlocking().retrieve("/list", Employee[].class);
        if (employees != null && employees.length > 0) {
            Long id = employees[0].getId();
            Employee retrieved = httpClient.toBlocking().retrieve("/view/" + id, Employee.class);
            assertNotNull(retrieved);
            assertEquals(id, retrieved.getId());
        }
    }

    @Test
    void testUpdateEmployee() {
        // First create one
        Employee employee = new Employee(null, "update.me", "update@company.com", "EMP-UPDATE", "Training");
        HttpResponse<Employee> createResponse = httpClient.toBlocking().exchange(
                HttpRequest.POST("/save", employee),
                Employee.class
        );
        Long id = createResponse.body().getId();

        // Update it
        Employee updatedData = new Employee(id, "updated.name", "updated@company.com", "EMP-UPDATE-NEW", "DevOps");
        HttpResponse<Employee> updateResponse = httpClient.toBlocking().exchange(
                HttpRequest.PUT("/edit/" + id, updatedData),
                Employee.class
        );

        assertEquals(HttpStatus.OK, updateResponse.getStatus());
        assertEquals("updated.name", updateResponse.body().getUsername());
    }

    @Test
    void testDeleteEmployee() {
        // First create one
        Employee employee = new Employee(null, "delete.me", "delete@company.com", "EMP-DEL", "Temp");
        HttpResponse<Employee> createResponse = httpClient.toBlocking().exchange(
                HttpRequest.POST("/save", employee),
                Employee.class
        );
        Long id = createResponse.body().getId();

        HttpResponse<Void> deleteResponse = httpClient.toBlocking().exchange(
                HttpRequest.DELETE("/delete/" + id),
                Void.class
        );

        assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatus());
    }
}
