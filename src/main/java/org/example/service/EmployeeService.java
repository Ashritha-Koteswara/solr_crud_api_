package org.example.service;

import org.example.model.Employee;
import org.example.repository.EmployeeRepository;

public class EmployeeService {

    private final EmployeeRepository repo = new EmployeeRepository();

    public String addEmployee(Employee emp) {
        return repo.addEmployee(emp);
    }
    public Employee getEmpById( String id)
    {
        return repo.getEmpById(id);
    }
}