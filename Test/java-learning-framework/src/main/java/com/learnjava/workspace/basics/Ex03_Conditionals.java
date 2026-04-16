package com.learnjava.workspace.basics;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Conditionals                      ║
 * ║  Topic: Basics  |  Difficulty: Beginner                 ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex03_Conditionals extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex03_Conditionals().solve();
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 1 — Grade Calculator
    //
    // Return the letter grade for a given score:
    //   90-100 → "A",  80-89 → "B",  70-79 → "C",  60-69 → "D",  <60 → "F"
    // ─────────────────────────────────────────────────────────────────────
    public String getGrade(int score) {
        // TODO: implement using if/else if/else
        return "?";
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 2 — Days in Month
    //
    // Return the number of days in the given month (1=Jan ... 12=Dec).
    //   Months with 31: Jan(1), Mar(3), May(5), Jul(7), Aug(8), Oct(10), Dec(12)
    //   Months with 30: Apr(4), Jun(6), Sep(9), Nov(11)
    //   Feb (2): 29 in leap year, 28 otherwise
    //
    // Leap year rule: divisible by 4, EXCEPT centuries (divisible by 100),
    //                 UNLESS also divisible by 400.
    //   2000 → leap (400), 1900 → not (100 but not 400), 2024 → leap (4)
    //
    // HINT: Use switch expression (Java 14+) for cleaner code
    // ─────────────────────────────────────────────────────────────────────
    public int daysInMonth(int month, int year) {
        // TODO: implement
        return -1;
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 3 — Max of Three (without using Math.max)
    //
    // Return the largest of three integers using only if/else.
    // ─────────────────────────────────────────────────────────────────────
    public int maxOfThree(int a, int b, int c) {
        // TODO: implement without Math.max
        return 0;
    }

    // Helper — used by daysInMonth
    private boolean isLeapYear(int year) {
        // TODO: implement leap year check
        return false;
    }

    @Override
    public void solve() {

        section("Exercise 1: Grade Calculator");
        assertEquals("A",  getGrade(100), "100 → A");
        assertEquals("A",  getGrade(92),  "92  → A");
        assertEquals("A",  getGrade(90),  "90  → A");
        assertEquals("B",  getGrade(85),  "85  → B");
        assertEquals("B",  getGrade(80),  "80  → B");
        assertEquals("C",  getGrade(75),  "75  → C");
        assertEquals("D",  getGrade(65),  "65  → D");
        assertEquals("F",  getGrade(59),  "59  → F");
        assertEquals("F",  getGrade(0),   "0   → F");

        section("Exercise 2: Days in Month");
        assertEquals(31, daysInMonth(1,  2024), "January has 31 days");
        assertEquals(29, daysInMonth(2,  2024), "Feb 2024 = leap year → 29");
        assertEquals(28, daysInMonth(2,  2023), "Feb 2023 = not leap  → 28");
        assertEquals(29, daysInMonth(2,  2000), "Feb 2000 = leap (÷400) → 29");
        assertEquals(28, daysInMonth(2,  1900), "Feb 1900 = not leap (÷100 but not ÷400) → 28");
        assertEquals(30, daysInMonth(4,  2024), "April has 30 days");
        assertEquals(31, daysInMonth(12, 2024), "December has 31 days");

        section("Exercise 3: Max of Three");
        assertEquals(9,   maxOfThree(9, 3, 7),    "max(9,3,7)  = 9");
        assertEquals(10,  maxOfThree(1, 10, 5),   "max(1,10,5) = 10");
        assertEquals(100, maxOfThree(99, 98, 100),"max(99,98,100)= 100");
        assertEquals(5,   maxOfThree(5, 5, 5),    "max(5,5,5)  = 5 (all equal)");
    }
}
