package com.learnjava.workspace.oop;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Classes & Objects                 ║
 * ║  Topic: OOP  |  Difficulty: Beginner                    ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Build a Student class with proper encapsulation.
 * Follow the guide: guides/05_Classes.md
 */
public class Ex05_Classes extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex05_Classes().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO: Implement the Student class below.
    //
    // Requirements:
    //   Fields (all private):
    //     - String name
    //     - int    studentId
    //     - double gpa
    //
    //   Constructor:
    //     - Student(String name, int studentId, double gpa)
    //     - Use the setter for gpa (so validation runs)
    //
    //   Getters:
    //     - String getName()
    //     - int    getStudentId()
    //     - double getGpa()
    //
    //   Setter (with validation):
    //     - void setGpa(double gpa) → only update if 0.0 <= gpa <= 4.0
    //
    //   Methods:
    //     - boolean isHonorRoll() → returns true if gpa >= 3.5
    //     - @Override String toString()
    //       → "Student{name='Alice', id=12345, gpa=3.8}"
    // ═══════════════════════════════════════════════════════════════
    static class Student {
        // TODO: add private fields

        // TODO: implement constructor

        // TODO: implement getters

        // TODO: implement setGpa with validation (0.0 - 4.0)

        // TODO: implement isHonorRoll (gpa >= 3.5)

        // TODO: implement toString
        @Override
        public String toString() {
            return "Student{not implemented}";
        }
    }

    @Override
    public void solve() {
        section("Student — Constructor & Getters");

        Student alice = new Student("Alice", 12345, 3.8);
        Student bob = new Student("Bob", 67890, 2.9);

        assertEquals("Alice", alice.getName(),    "alice name should be Alice");
        assertEquals(12345,   alice.getStudentId(),"alice studentId should be 12345");
        assertEquals(3.8,     alice.getGpa(), 0.01,"alice gpa should be 3.8");

        assertEquals("Bob",   bob.getName(),      "bob name should be Bob");
        assertEquals(67890,   bob.getStudentId(), "bob studentId should be 67890");
        assertEquals(2.9,     bob.getGpa(), 0.01, "bob gpa should be 2.9");

        print(alice.toString());
        print(bob.toString());

        section("Student — Honor Roll");

        assertTrue(alice.isHonorRoll(),   "Alice (3.8) should be on Honor Roll");
        assertFalse(bob.isHonorRoll(),    "Bob (2.9) should NOT be on Honor Roll");

        section("Student — Setter Validation");

        // Try setting an invalid GPA — should be ignored
        alice.setGpa(-1.0);
        assertEquals(3.8, alice.getGpa(), 0.01, "GPA unchanged after invalid setGpa(-1.0)");

        alice.setGpa(5.0);
        assertEquals(3.8, alice.getGpa(), 0.01, "GPA unchanged after invalid setGpa(5.0)");

        // Valid update
        alice.setGpa(4.0);
        assertEquals(4.0, alice.getGpa(), 0.01, "GPA updated to 4.0 after valid setGpa(4.0)");

        section("Student — toString");

        assertContains(alice.toString(), "Alice",  "toString contains name");
        assertContains(alice.toString(), "12345",  "toString contains studentId");
    }
}
