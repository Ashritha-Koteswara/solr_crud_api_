package org.example.service;

import org.example.model.Employee;
import org.example.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository repo = new EmployeeRepository();

    public String addEmployee(Employee emp) {
        return repo.addEmployee(emp);
    }
    public Employee getEmpById( String id)
    {
        return repo.getEmpById(id);
    }

    public List<Employee> getAllEmployee()
    {
        return repo.getAllEmployee();
    }

    public Employee updateEmployee( String id, Employee employee) {
        return repo.updateEmployee( id,employee);
    }
    public void deleteEmployee(String id)
    {
        repo.deleteEmployee(id);
    }
    public List<Employee> searchEmployee( String name){
        return repo.searchEmployee(name);
    }
    public List<Employee> getEmployeesByPagination( int page, int size)
    {
        return repo.getEmployeesByPagination(page,size);
    }
    public List<Employee> sortEmployees( String field, String order)
    {
        return repo.sortEmployees(field, order);
    }
   public List<Employee> filterEmployeeByDepartment(String dept)
   {
       return repo.filterEmployeeByDepartment(dept);
   }
   public List<Employee> searchBySalary( int min, int max)
   {
       return repo.searchBySalary( min, max);

   }
}