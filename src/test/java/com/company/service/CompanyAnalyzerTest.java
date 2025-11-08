package com.company.service;

import com.company.model.Employee;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CompanyAnalyzerTest {

    @Test
    void testUnderpaidAndOverpaidManagers() {
        List<Employee> employees = Arrays.asList(
                new Employee("1", "Alice", null, 300000),
                new Employee("2", "Bob", "1", 100000),
                new Employee("3", "Carol", "1", 100000)
        );
        CompanyAnalyzer analyzer = new CompanyAnalyzer(employees);
        assertTrue(analyzer.getUnderpaidManagers().isEmpty());
        assertTrue(analyzer.getOverpaidManagers().isEmpty());
    }

    @Test
    void testTooDeepEmployees() {
        List<Employee> employees = Arrays.asList(
                new Employee("1", "CEO", null, 500000),
                new Employee("2", "A", "1", 100000),
                new Employee("3", "B", "2", 90000),
                new Employee("4", "C", "3", 80000),
                new Employee("5", "D", "4", 70000),
                new Employee("6", "E", "5", 60000)
        );
        CompanyAnalyzer analyzer = new CompanyAnalyzer(employees);
        Map<Employee, Integer> deep = analyzer.getTooDeepEmployees();
        assertEquals(1, deep.size());
        assertEquals(1, deep.values().iterator().next());
    }
}
