package com.learnjava.workspace.oop;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Polymorphism                      ║
 * ║  Topic: OOP  |  Difficulty: Intermediate                ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Employee payroll — polymorphic salary calculation.
 */
public class Ex08_Polymorphism extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex08_Polymorphism().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Abstract base class Employee
    //
    //   Fields: protected String name, protected String department
    //   Constructor: Employee(String name, String department)
    //   Abstract method: double calculatePay()
    //   Concrete method: String getName(), String getDepartment()
    //   @Override toString() → "Alice [Engineering] $5000.00"
    // ═══════════════════════════════════════════════════════════════
    static abstract class Employee {
        // TODO: implement
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: FullTimeEmployee extends Employee
    //
    //   Field: double monthlySalary
    //   Constructor: FullTimeEmployee(String name, String dept, double monthlySalary)
    //   calculatePay() → monthlySalary
    // ═══════════════════════════════════════════════════════════════
    static class FullTimeEmployee extends Employee {
        // TODO: implement
        FullTimeEmployee(String name, String dept, double salary) { super(name, dept); /* TODO */ }
        @Override public double calculatePay() { return 0; /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: ContractEmployee extends Employee
    //
    //   Fields: double hourlyRate, int hoursWorked
    //   Constructor: ContractEmployee(String name, String dept, double rate, int hours)
    //   calculatePay() → hourlyRate * hoursWorked
    // ═══════════════════════════════════════════════════════════════
    static class ContractEmployee extends Employee {
        // TODO: implement
        ContractEmployee(String name, String dept, double rate, int hours) { super(name, dept); /* TODO */ }
        @Override public double calculatePay() { return 0; /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: calculateTotalPayroll(List<Employee>) — static helper
    //
    //   Sum calculatePay() for all employees.
    //   Use a for-each loop (or stream).
    //   The loop must NOT use instanceof or switch on type.
    // ═══════════════════════════════════════════════════════════════
    static double calculateTotalPayroll(List<Employee> employees) {
        // TODO: implement (polymorphic — no instanceof!)
        return 0;
    }

    @Override
    public void solve() {

        section("Individual Pay Calculation");

        FullTimeEmployee alice  = new FullTimeEmployee("Alice",  "Engineering", 6000.0);
        FullTimeEmployee bob    = new FullTimeEmployee("Bob",    "HR",          4500.0);
        ContractEmployee carol  = new ContractEmployee("Carol",  "Design",      75.0, 80);
        ContractEmployee dave   = new ContractEmployee("Dave",   "Engineering", 100.0, 160);

        assertEquals(6000.0, alice.calculatePay(),  0.01, "Alice FT salary = 6000");
        assertEquals(4500.0, bob.calculatePay(),    0.01, "Bob FT salary = 4500");
        assertEquals(6000.0, carol.calculatePay(),  0.01, "Carol: 75×80 = 6000");
        assertEquals(16000.0, dave.calculatePay(),  0.01, "Dave: 100×160 = 16000");

        section("Polymorphic Total Payroll");

        List<Employee> team = new ArrayList<>(List.of(alice, bob, carol, dave));
        double total = calculateTotalPayroll(team);
        assertEquals(32500.0, total, 0.01, "Total payroll = 6000+4500+6000+16000 = 32500");

        section("Uniform toString via parent reference");
        for (Employee e : team) {
            print(e.toString());
            assertContains(e.toString(), e.getName(), "toString includes employee name");
        }

        section("instanceof check (verify types)");
        assertTrue(alice instanceof Employee,       "FullTimeEmployee IS-A Employee");
        assertTrue(carol instanceof Employee,       "ContractEmployee IS-A Employee");
        assertTrue(alice instanceof FullTimeEmployee, "alice instanceof FullTimeEmployee");
        assertFalse(alice instanceof ContractEmployee, "alice is NOT ContractEmployee");
    }
}
