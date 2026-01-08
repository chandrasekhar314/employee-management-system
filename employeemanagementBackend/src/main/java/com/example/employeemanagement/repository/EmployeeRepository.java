package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Employee;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class EmployeeRepository {
    private Map<Long, Employee> employees = new HashMap<>();
    private Long nextId = 1L;

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(nextId++);
        }
        employees.put(employee.getId(), employee);
        return employee;
    }

    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    public void deleteById(Long id) {
        employees.remove(id);
    }
}
