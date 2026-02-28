package org.example.service;

import org.example.model.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    public List<String> getEmployeesWithSalaryAbove50000(List<Employee> employees) {

        return employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
}