package com.learnjava.workspace.basics;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Variables & Data Types            ║
 * ║  Topic: Basics  |  Difficulty: Beginner                 ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * INSTRUCTIONS:
 *   1. Read each task in the solve() method.
 *   2. Replace every "TODO" with your actual code.
 *   3. Run this file (the framework calls solve() for you).
 *   4. All ✓ PASS lines should appear. Fix any ✗ FAIL.
 *
 * You can also run this directly from IntelliJ / VS Code using the play button.
 */
public class Ex01_Variables extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex01_Variables().solve();
    }

    @Override
    public void solve() {
        section("Task 1: Declare a String and an int");

        // TODO: Declare a String variable named fullName with your name
        String fullName = null; // TODO: change null to your name, e.g. "Alice Johnson"

        // TODO: Declare an int variable named birthYear with your birth year
        int birthYear = 0; // TODO: change 0 to your birth year, e.g. 2000

        // ── Self-check ─────────────────────────────────────────────────
        assertNotNull(fullName,                "fullName should not be null");
        assertTrue(fullName.length() > 0,      "fullName should not be empty");
        assertTrue(birthYear > 1900,           "birthYear should be a realistic year");
        print("Name: " + fullName);
        print("Birth Year: " + birthYear);
        // ───────────────────────────────────────────────────────────────

        section("Task 2: Calculate your age");

        // TODO: Calculate your age by subtracting birthYear from the current year (2026)
        int currentYear = 2026;
        int age = 0; // TODO: calculate age

        // ── Self-check ─────────────────────────────────────────────────
        assertEquals(currentYear - birthYear, age, "age should be currentYear - birthYear");
        print("Age: " + age);
        // ───────────────────────────────────────────────────────────────

        section("Task 3: Boolean expression");

        // TODO: Declare a boolean named isAdult that is true if age >= 18
        boolean isAdult = false; // TODO: use age >= 18

        // ── Self-check ─────────────────────────────────────────────────
        assertEquals(age >= 18, isAdult, "isAdult should be true if age >= 18");
        print("Is Adult: " + isAdult);
        // ───────────────────────────────────────────────────────────────

        section("Task 4: Temperature conversion");

        // TODO: Convert 25 degrees Celsius to Fahrenheit
        //       Formula: F = C * 9.0 / 5.0 + 32
        double celsius = 25.0;
        double fahrenheit = 0.0; // TODO: apply the formula

        // ── Self-check ─────────────────────────────────────────────────
        assertEquals(77.0, fahrenheit, 0.01, "25°C should be 77°F");
        print(celsius + "°C = " + fahrenheit + "°F");
        // ───────────────────────────────────────────────────────────────

        section("Task 5: Constants and circle area");

        // TODO: Declare a final double named PI with value 3.14159
        // TODO: Declare a double named radius with value 5.0
        // TODO: Calculate area = PI * radius * radius
        double area = 0.0; // TODO: replace after declaring PI and radius

        // ── Self-check ─────────────────────────────────────────────────
        assertEquals(78.53975, area, 0.01, "Circle area with r=5 should be ~78.54");
        print("Circle area (r=5): " + area);
        // ───────────────────────────────────────────────────────────────

        section("Task 6: Type Casting");

        // TODO: Cast the double pi to an int named truncated (truncation, not rounding)
        double pi = 3.14159;
        int truncated = 0; // TODO: cast pi to int

        // ── Self-check ─────────────────────────────────────────────────
        assertEquals(3, truncated, "Casting 3.14159 to int should give 3 (truncation)");
        print("pi truncated to int: " + truncated);
        // ───────────────────────────────────────────────────────────────
    }
}
