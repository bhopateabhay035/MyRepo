package com.example.seed;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;
import io.micronaut.context.event.ApplicationEventListener;
import io.micronaut.context.event.StartupEvent;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DataSeeder implements ApplicationEventListener<StartupEvent> {
    private static final Logger LOG = LoggerFactory.getLogger(DataSeeder.class);
    private final EmployeeRepository employeeRepository;

    public DataSeeder(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void onApplicationEvent(StartupEvent event) {
        LOG.info("Seeding initial employee data...");

        if (employeeRepository.count() == 0) {
            employeeRepository.save(new Employee(null, "alice.smith", "alice@company.com", "EMP001", "Engineering"));
            employeeRepository.save(new Employee(null, "bob.jones", "bob@company.com", "EMP002", "Marketing"));
            employeeRepository.save(new Employee(null, "charlie.brown", "charlie@company.com", "EMP003", "HR"));
            employeeRepository.save(new Employee(null, "diana.prince", "diana@company.com", "EMP004", "Finance"));
            LOG.info("Seeded 4 initial employees.");
        } else {
            LOG.info("Employee data already exists, skipping seeding.");
        }
    }
}
