package com.learnjava.workspace.intermediate;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.Optional;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Exception Handling                ║
 * ║  Topic: Intermediate  |  Difficulty: Intermediate       ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex10_Exceptions extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex10_Exceptions().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Create a custom InvalidAgeException
    //
    //   - Extends RuntimeException (unchecked)
    //   - Constructor: InvalidAgeException(int age)
    //     → passes message: "Invalid age: " + age + ". Must be between 0 and 150."
    //   - Getter: int getAge()
    // ═══════════════════════════════════════════════════════════════
    static class InvalidAgeException extends RuntimeException {
        // TODO: implement
        InvalidAgeException(int age) {
            super("Not implemented"); // TODO: fix message
        }
        int getAge() { return -1; /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Person class with validated age
    //
    //   Fields: String name (required), int age
    //   Constructor: Person(String name, int age)
    //     → Throw IllegalArgumentException if name is blank/null
    //     → Call setAge() to validate age
    //   setAge(int): throws InvalidAgeException if age < 0 OR age > 150
    //   Getters: getName(), getAge()
    // ═══════════════════════════════════════════════════════════════
    static class Person {
        // TODO: fields and constructor

        void setAge(int age) {
            // TODO: validate — throw InvalidAgeException if out of range
        }

        String getName() { return null; /* TODO */ }
        int    getAge()  { return -1;   /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: Safe Integer Parser
    //
    // Parse the input string as an integer.
    //   - On success: return Optional.of(integer)
    //   - On failure (NumberFormatException): return Optional.empty()
    //   - null/blank input: return Optional.empty()
    // ═══════════════════════════════════════════════════════════════
    public Optional<Integer> safeParse(String input) {
        // TODO: implement with try/catch
        return Optional.empty();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: Resource Simulator
    //
    // Simulate opening/closing a resource.
    //   - openResource(String name): stores name, marks as "open"
    //   - closeResource(): marks as "closed"
    //   - isOpen(): returns boolean
    //
    // Demonstrate try-with-resources by making this implement AutoCloseable.
    // ═══════════════════════════════════════════════════════════════
    static class Resource implements AutoCloseable {
        private String name;
        private boolean open = false;

        // TODO: implement openResource, close(), isOpen()
        void open(String name) {
            // TODO
        }

        @Override
        public void close() {
            // TODO: mark as closed
        }

        public boolean isOpen() { return open; }
    }

    @Override
    public void solve() {

        section("InvalidAgeException — Custom Unchecked Exception");
        InvalidAgeException ex = new InvalidAgeException(200);
        assertContains(ex.getMessage(), "200", "message contains the invalid age");
        assertEquals(200, ex.getAge(), "getAge() returns the invalid age");

        section("Person — Validated Constructor");

        // Valid person
        Person alice = new Person("Alice", 30);
        assertEquals("Alice", alice.getName(), "name should be Alice");
        assertEquals(30,      alice.getAge(),  "age should be 30");

        // Invalid age — too high
        try {
            new Person("Bob", 200);
            print("FAIL: Should have thrown InvalidAgeException for age 200");
        } catch (InvalidAgeException e) {
            print("✓ PASS: InvalidAgeException thrown for age 200: " + e.getMessage());
        }

        // Invalid age — negative
        try {
            alice.setAge(-5);
            print("FAIL: Should have thrown InvalidAgeException for age -5");
        } catch (InvalidAgeException e) {
            print("✓ PASS: InvalidAgeException thrown for age -5");
        }

        // Blank name
        try {
            new Person("", 25);
            print("FAIL: Should have thrown IllegalArgumentException for blank name");
        } catch (IllegalArgumentException e) {
            print("✓ PASS: IllegalArgumentException thrown for blank name");
        }

        section("Safe Integer Parser");
        Optional<Integer> ok  = safeParse("42");
        Optional<Integer> bad = safeParse("abc");
        Optional<Integer> nul = safeParse(null);

        assertTrue(ok.isPresent(),   "\"42\" → Optional.of(42)");
        assertEquals(42, ok.get(),   "parsed value should be 42");
        assertFalse(bad.isPresent(), "\"abc\" → Optional.empty()");
        assertFalse(nul.isPresent(), "null → Optional.empty()");

        section("try-with-resources — Resource auto-close");
        Resource res = new Resource();
        try (res) {
            res.open("DatabaseConnection");
            assertTrue(res.isOpen(), "resource should be open inside try block");
        }
        assertFalse(res.isOpen(), "resource should be closed after try-with-resources");
    }
}
