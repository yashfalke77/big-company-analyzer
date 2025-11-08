package com.company.service;

import com.company.model.Employee;
import java.util.*;
import java.util.stream.Collectors;

public class CompanyAnalyzer {
    private final Map<String, Employee> employees;
    private final Map<String, List<Employee>> managerToSubordinates;

    public CompanyAnalyzer(List<Employee> employeeList) {
        this.employees = employeeList.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e));
        this.managerToSubordinates = new HashMap<>();
        for (Employee e : employeeList) {
            if (e.getManagerId() != null) {
                managerToSubordinates
                        .computeIfAbsent(e.getManagerId(), k -> new ArrayList<>())
                        .add(e);
            }
        }
    }

    public Map<Employee, Double> getUnderpaidManagers() {
        Map<Employee, Double> result = new LinkedHashMap<>();
        for (Employee manager : employees.values()) {
            List<Employee> subs = managerToSubordinates.get(manager.getId());
            if (subs == null || subs.isEmpty()) continue;
            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double minAllowed = avg * 1.2;
            if (manager.getSalary() < minAllowed) {
                result.put(manager, minAllowed - manager.getSalary());
            }
        }
        return result;
    }

    public Map<Employee, Double> getOverpaidManagers() {
        Map<Employee, Double> result = new LinkedHashMap<>();
        for (Employee manager : employees.values()) {
            List<Employee> subs = managerToSubordinates.get(manager.getId());
            if (subs == null || subs.isEmpty()) continue;
            double avg = subs.stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double maxAllowed = avg * 1.5;
            if (manager.getSalary() > maxAllowed) {
                result.put(manager, manager.getSalary() - maxAllowed);
            }
        }
        return result;
    }

    public Map<Employee, Integer> getTooDeepEmployees() {
        Map<Employee, Integer> result = new LinkedHashMap<>();
        for (Employee e : employees.values()) {
            int depth = getDepth(e);
            if (depth > 4) {
                result.put(e, depth - 4);
            }
        }
        return result;
    }

    private int getDepth(Employee e) {
        int count = 0;
        String managerId = e.getManagerId();
        while (managerId != null) {
            count++;
            Employee m = employees.get(managerId);
            if (m == null) break;
            managerId = m.getManagerId();
        }
        return count;
    }
}
