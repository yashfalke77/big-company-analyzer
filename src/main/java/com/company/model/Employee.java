package com.company.model;

public class Employee {
    private final String id;
    private final String name;
    private final String managerId;
    private final double salary;

    public Employee(String id, String name, String managerId, double salary) {
        this.id = id;
        this.name = name;
        this.managerId = (managerId == null || managerId.isBlank()) ? null : managerId;
        this.salary = salary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getManagerId() { return managerId; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " (id=" + id + ")";
    }
}
