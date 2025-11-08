package com.company;

import com.company.model.Employee;
import com.company.service.CompanyAnalyzer;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String filePath = "src/main/resources/employees.csv";
        List<Employee> employees = readEmployeesFromFile(filePath);
        CompanyAnalyzer analyzer = new CompanyAnalyzer(employees);

        System.out.println("Managers earning less than they should:");
        analyzer.getUnderpaidManagers().forEach((m, diff) ->
                System.out.printf("  %s: ₹%.2f less%n", m, diff));

        System.out.println("\nManagers earning more than they should:");
        analyzer.getOverpaidManagers().forEach((m, diff) ->
                System.out.printf("  %s: ₹%.2f more%n", m, diff));

        System.out.println("\nEmployees with too long reporting lines:");
        analyzer.getTooDeepEmployees().forEach((e, extra) ->
                System.out.printf("  %s: %d levels too deep%n", e, extra));
    }

    private static List<Employee> readEmployeesFromFile(String path) {
        List<Employee> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (first) { first = false; continue; }
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                String id = parts[0].trim();
                String name = parts[1].trim();
                String managerId = parts[2].trim();
                double salary = Double.parseDouble(parts[3].trim());
                list.add(new Employee(id, name, managerId, salary));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return list;
    }
}
