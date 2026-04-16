package com.learnjava.core;

/**
 * Base class for every workspace exercise file.
 *
 * <p>Learner fills in the TODO sections in {@link #solve()}.
 * The framework calls {@code solve()} to run their solution directly.
 *
 * <p>Use the built-in assertion helpers to provide instant self-check feedback:
 * <pre>
 *   assertEquals(25, age, "age should be 25");
 *   assertTrue(name.startsWith("A"), "name should start with A");
 * </pre>
 */
public abstract class AbstractWorkspaceExercise {

    /**
     * Implement all tasks for this exercise inside this method.
     * Replace every {@code // TODO} with your actual code.
     */
    public abstract void solve();

    // ─── Assertion helpers ────────────────────────────────────────────────

    protected void assertTrue(boolean condition, String message) {
        if (condition) pass(message);
        else fail(message + " → expected true, got false");
    }

    protected void assertFalse(boolean condition, String message) {
        if (!condition) pass(message);
        else fail(message + " → expected false, got true");
    }

    protected void assertEquals(Object expected, Object actual, String message) {
        boolean ok = expected == null ? actual == null : expected.equals(actual);
        if (ok) pass(message);
        else fail(message + " → expected [" + expected + "], got [" + actual + "]");
    }

    protected void assertEquals(int expected, int actual, String message) {
        if (expected == actual) pass(message);
        else fail(message + " → expected " + expected + ", got " + actual);
    }

    protected void assertEquals(long expected, long actual, String message) {
        if (expected == actual) pass(message);
        else fail(message + " → expected " + expected + ", got " + actual);
    }

    protected void assertEquals(double expected, double actual, double delta, String message) {
        if (Math.abs(expected - actual) <= delta) pass(message);
        else fail(message + " → expected " + expected + " (±" + delta + "), got " + actual);
    }

    protected void assertNotNull(Object value, String message) {
        if (value != null) pass(message);
        else fail(message + " → expected non-null value");
    }

    protected void assertContains(String haystack, String needle, String message) {
        if (haystack != null && haystack.contains(needle)) pass(message);
        else fail(message + " → [" + haystack + "] does not contain [" + needle + "]");
    }

    // ─── Output helpers ───────────────────────────────────────────────────

    protected void section(String title) {
        System.out.println("\n── " + title + " ──────────────────────────────");
    }

    protected void print(String msg) {
        System.out.println("  " + msg);
    }

    // ─── Private ──────────────────────────────────────────────────────────

    private static final String GREEN  = "\u001B[32m";
    private static final String RED    = "\u001B[31m";
    private static final String RESET  = "\u001B[0m";

    private void pass(String message) {
        System.out.println(GREEN + "  ✓ PASS: " + message + RESET);
    }

    private void fail(String message) {
        System.out.println(RED   + "  ✗ FAIL: " + message + RESET);
    }
}
