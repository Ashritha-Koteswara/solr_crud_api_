package org.example.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Employee {

    private String id;
    private String name;
    private String department;
    private int salary;

    public Employee() {
    }

    public Employee(String id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @JsonProperty
    public String getId() {
        return id;
    }

    @JsonProperty
    public void setId(String id) {
        this.id = id;
    }

    @JsonProperty
    public String getName() {
        return name;
    }

    @JsonProperty
    public void setName(String name) {
        this.name = name;
    }

    @JsonProperty
    public String getDepartment() {
        return department;
    }

    @JsonProperty
    public void setDepartment(String department) {
        this.department = department;
    }

    @JsonProperty
    public int getSalary() {
        return salary;
    }

    @JsonProperty
    public void setSalary(int salary) {
        this.salary = salary;
    }
}