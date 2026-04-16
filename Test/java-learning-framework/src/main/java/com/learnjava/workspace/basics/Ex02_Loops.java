package com.learnjava.workspace.basics;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Loops                             ║
 * ║  Topic: Basics  |  Difficulty: Beginner                 ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Three exercises in one file.  Implement each method, then
 * watch the self-checks in solve() turn green.
 */
public class Ex02_Loops extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex02_Loops().solve();
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 1 — FizzBuzz
    //
    // Print numbers 1 to 100.
    //   • Multiple of 3 → print "Fizz"
    //   • Multiple of 5 → print "Buzz"
    //   • Multiple of both → print "FizzBuzz"
    //   • Otherwise → print the number
    //
    // HINT: Check divisibility by 15 FIRST (before 3 or 5)!
    // ─────────────────────────────────────────────────────────────────────
    public void fizzBuzz() {
        // TODO: implement FizzBuzz
        System.out.println("FizzBuzz not implemented yet.");
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 2 — Sum of Digits
    //
    // Given a non-negative integer n, return the sum of its digits.
    // Example: sumDigits(123) → 1+2+3 = 6
    //          sumDigits(9)   → 9
    //          sumDigits(0)   → 0
    //
    // HINT: Extract last digit with n % 10, then remove it with n / 10
    // ─────────────────────────────────────────────────────────────────────
    public int sumDigits(int n) {
        // TODO: implement using a while loop
        return -1;
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 3 — Reverse a String using a loop
    //
    // Return the reverse of the input string WITHOUT using StringBuilder.
    // Build a new String character by character.
    // Example: reverseString("hello") → "olleh"
    //          reverseString("Java")  → "avaJ"
    //
    // HINT: Loop from last char index down to 0, concatenate to a String variable
    // ─────────────────────────────────────────────────────────────────────
    public String reverseString(String input) {
        // TODO: implement using a for loop
        return null;
    }

    // ─────────────────────────────────────────────────────────────────────
    // solve() — Run framework calls this; prints self-checks
    // ─────────────────────────────────────────────────────────────────────
    @Override
    public void solve() {

        section("Exercise 1: FizzBuzz (first 20 values)");
        // Run it — manually verify the first 20 lines look correct
        // 1, 2, Fizz, 4, Buzz, Fizz, 7, 8, Fizz, Buzz, 11, Fizz, 13, 14, FizzBuzz, ...
        fizzBuzz();

        section("Exercise 2: sumDigits");
        assertEquals(6,  sumDigits(123),   "sumDigits(123) = 1+2+3 = 6");
        assertEquals(9,  sumDigits(9),     "sumDigits(9)   = 9");
        assertEquals(0,  sumDigits(0),     "sumDigits(0)   = 0");
        assertEquals(10, sumDigits(1234),  "sumDigits(1234)= 1+2+3+4 = 10");
        assertEquals(1,  sumDigits(1000),  "sumDigits(1000)= 1+0+0+0 = 1");

        section("Exercise 3: reverseString");
        assertEquals("olleh",  reverseString("hello"),  "reverseString(\"hello\")");
        assertEquals("avaJ",   reverseString("Java"),   "reverseString(\"Java\")");
        assertEquals("a",      reverseString("a"),      "reverseString(\"a\") single char");
        assertEquals("",       reverseString(""),       "reverseString(\"\") empty string");
        assertEquals("12321",  reverseString("12321"),  "reverseString(\"12321\") palindrome");
    }
}
