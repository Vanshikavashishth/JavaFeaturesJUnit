package org.example.service;

import org.example.model.Employee;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private final EmployeeService service = new EmployeeService();

    @Test
    void testFilterEmployeesAbove50000() {

        List<Employee> employees = Arrays.asList(
                new Employee("Utkarsh", 60000),
                new Employee("Ritesh", 40000),
                new Employee("Mayank", 70000)
        );

        List<String> result = service.getEmployeesWithSalaryAbove50000(employees);

        assertEquals(2, result.size());

        assertTrue(result.contains("Utkarsh"));
        assertTrue(result.contains("Mayank"));
        assertFalse(result.contains("Ritesh"));
    }

    @Test
    void testEmptyList() {
        List<String> result = service.getEmployeesWithSalaryAbove50000(List.of());
        assertTrue(result.isEmpty());
    }
}