package com.learnjava.workspace.advanced;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.*;
import java.util.stream.*;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Streams API                       ║
 * ║  Topic: Advanced  |  Difficulty: Advanced               ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex12_Streams extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex12_Streams().solve();
    }

    // ─── Data model ───────────────────────────────────────────────
    static class Employee {
        private final String name;
        private final String dept;
        private final double salary;
        private final int yearsExp;

        Employee(String name, String dept, double salary, int yearsExp) {
            this.name = name; this.dept = dept;
            this.salary = salary; this.yearsExp = yearsExp;
        }
        public String getName()    { return name; }
        public String getDept()    { return dept; }
        public double getSalary()  { return salary; }
        public int    getYearsExp(){ return yearsExp; }
        @Override public String toString() {
            return name + " [" + dept + "] $" + salary + " (" + yearsExp + "y)";
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: topEarners(employees, n)
    //
    // Return the top n employees sorted by salary DESCENDING.
    // HINT: sorted(Comparator.comparingDouble(...).reversed()), limit(n)
    // ═══════════════════════════════════════════════════════════════
    public List<Employee> topEarners(List<Employee> employees, int n) {
        // TODO: implement with streams
        return List.of();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: averageSalaryByDept(employees)
    //
    // Return Map<String, Double> mapping department → average salary.
    // HINT: Collectors.groupingBy + Collectors.averagingDouble
    // ═══════════════════════════════════════════════════════════════
    public Map<String, Double> averageSalaryByDept(List<Employee> employees) {
        // TODO: implement with streams
        return Map.of();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: seniorEmployees(employees, minYears)
    //
    // Return employees with yearsExp >= minYears, sorted by years DESC.
    // ═══════════════════════════════════════════════════════════════
    public List<Employee> seniorEmployees(List<Employee> employees, int minYears) {
        // TODO: filter + sorted
        return List.of();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: departmentReport(employees)
    //
    // Return a summary string per dept:
    //   "Engineering: 3 employees, avg $85000.00"
    //   Lines joined with "\n", sorted by dept name A-Z
    //
    // HINT: groupingBy, then map entries to strings, collect joining("\n")
    // ═══════════════════════════════════════════════════════════════
    public String departmentReport(List<Employee> employees) {
        // TODO: implement
        return "";
    }

    @Override
    public void solve() {
        List<Employee> employees = List.of(
                new Employee("Alice",  "Engineering", 90000, 7),
                new Employee("Bob",    "Engineering", 80000, 3),
                new Employee("Carol",  "HR",          65000, 5),
                new Employee("Dave",   "Engineering", 110000, 12),
                new Employee("Eve",    "HR",          70000, 2),
                new Employee("Frank",  "Finance",     85000, 8),
                new Employee("Grace",  "Finance",     95000, 10)
        );

        section("topEarners(3)");
        List<Employee> top3 = topEarners(employees, 3);
        assertEquals(3, top3.size(), "top 3 should have 3 entries");
        assertEquals("Dave",  top3.get(0).getName(), "Dave is #1 earner ($110k)");
        assertEquals("Grace", top3.get(1).getName(), "Grace is #2 earner ($95k)");
        assertEquals("Alice", top3.get(2).getName(), "Alice is #3 earner ($90k)");
        top3.forEach(e -> print("  " + e));

        section("averageSalaryByDept");
        Map<String, Double> avgByDept = averageSalaryByDept(employees);
        assertEquals(3, avgByDept.size(), "3 departments");
        assertEquals(93333.33, avgByDept.get("Engineering"), 1.0, "Eng avg = (90k+80k+110k)/3 ≈ 93333");
        assertEquals(67500.0,  avgByDept.get("HR"),          0.01, "HR avg = (65k+70k)/2 = 67500");
        assertEquals(90000.0,  avgByDept.get("Finance"),     0.01, "Finance avg = (85k+95k)/2 = 90000");

        section("seniorEmployees(minYears=7)");
        List<Employee> seniors = seniorEmployees(employees, 7);
        assertEquals(4, seniors.size(), "4 employees with >= 7 years experience");
        // sorted by yearsExp DESC: Dave(12), Grace(10), Frank(8), Alice(7)
        assertEquals("Dave", seniors.get(0).getName(), "Dave most senior at 12 years");

        section("departmentReport");
        String report = departmentReport(employees);
        assertNotNull(report, "report should not be null");
        assertContains(report, "Engineering", "report contains Engineering");
        assertContains(report, "Finance",     "report contains Finance");
        assertContains(report, "HR",          "report contains HR");
        print("Report:\n" + report);
    }
}
