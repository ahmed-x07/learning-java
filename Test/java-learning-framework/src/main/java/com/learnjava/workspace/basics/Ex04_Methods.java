package com.learnjava.workspace.basics;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Methods                           ║
 * ║  Topic: Basics  |  Difficulty: Beginner/Intermediate    ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex04_Methods extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex04_Methods().solve();
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 1 — Calculator
    //
    // Implement a calculator method.
    //   op: '+', '-', '*', '/'
    //   Division by zero → return Double.NaN
    //   Unknown op → throw IllegalArgumentException
    // ─────────────────────────────────────────────────────────────────────
    public double calculate(char op, double a, double b) {
        // TODO: implement using switch or if/else
        return Double.NaN;
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 2 — Fibonacci (recursive)
    //
    //   fib(0) = 0
    //   fib(1) = 1
    //   fib(n) = fib(n-1) + fib(n-2)
    //
    // HINT: Define your base cases FIRST. Then the recursive case.
    // ─────────────────────────────────────────────────────────────────────
    public long fibonacci(int n) {
        // TODO: implement recursively
        return -1;
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 3 — isPrime
    //
    // Return true if n is a prime number, false otherwise.
    //   0, 1       → false
    //   2, 3, 5, 7 → true
    //   4, 6, 9    → false
    //
    // HINT: Check divisors from 2 to Math.sqrt(n) only — more efficient!
    // ─────────────────────────────────────────────────────────────────────
    public boolean isPrime(int n) {
        // TODO: implement
        return false;
    }

    // ─────────────────────────────────────────────────────────────────────
    // EXERCISE 4 — repeatString
    //
    //   repeatString("ab", 3) → "ababab"
    //   repeatString("x", 0)  → ""
    //   repeatString("hi", 1) → "hi"
    //
    // HINT: Loop and concatenate, OR use String.repeat(n) (Java 11+)
    // ─────────────────────────────────────────────────────────────────────
    public String repeatString(String s, int times) {
        // TODO: implement
        return null;
    }

    @Override
    public void solve() {

        section("Exercise 1: Calculator");
        assertEquals(8.0,  calculate('+', 3, 5),  "3 + 5 = 8");
        assertEquals(-2.0, calculate('-', 3, 5),  "3 - 5 = -2");
        assertEquals(15.0, calculate('*', 3, 5),  "3 * 5 = 15");
        assertEquals(2.0,  calculate('/', 10, 5), "10 / 5 = 2");
        assertTrue(Double.isNaN(calculate('/', 5, 0)), "5 / 0 → NaN");

        section("Exercise 2: Fibonacci");
        assertEquals(0L,  fibonacci(0),  "fib(0) = 0");
        assertEquals(1L,  fibonacci(1),  "fib(1) = 1");
        assertEquals(1L,  fibonacci(2),  "fib(2) = 1");
        assertEquals(5L,  fibonacci(5),  "fib(5) = 5");
        assertEquals(55L, fibonacci(10), "fib(10) = 55");

        section("Exercise 3: isPrime");
        assertFalse(isPrime(0),  "0 is not prime");
        assertFalse(isPrime(1),  "1 is not prime");
        assertTrue(isPrime(2),   "2 is prime");
        assertTrue(isPrime(3),   "3 is prime");
        assertFalse(isPrime(4),  "4 is not prime");
        assertTrue(isPrime(17),  "17 is prime");
        assertTrue(isPrime(97),  "97 is prime");
        assertFalse(isPrime(100),"100 is not prime");

        section("Exercise 4: repeatString");
        assertEquals("ababab", repeatString("ab", 3), "\"ab\" × 3");
        assertEquals("",       repeatString("x",  0), "\"x\" × 0 = empty");
        assertEquals("hi",     repeatString("hi", 1), "\"hi\" × 1 = \"hi\"");
        assertEquals("!!!",    repeatString("!",  3), "\"!\" × 3");
    }
}
