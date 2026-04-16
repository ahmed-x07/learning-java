package com.learnjava.workspace; // FILL: change to right sub-package, e.g. com.learnjava.workspace.intermediate

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  EXERCISE TEMPLATE — copy this file to add a new        ║
 * ║  workspace exercise for your topic                      ║
 * ║                                                         ║
 * ║  HOW TO USE:                                            ║
 * ║  1. Copy this file into workspace/[category]/ folder    ║
 * ║  2. Rename file and class (e.g. Ex15_FileIO.java)       ║
 * ║  3. Fill in every comment marked "FILL:"                ║
 * ║  4. Wire it back in your TopicTemplate.java             ║
 * ║  See CONTRIBUTING_TOPIC.md for the full guide.          ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class ExTemplate extends AbstractWorkspaceExercise { // FILL: rename class to ExNN_YourTopic

    /**
     * Learners can right-click this file and Run directly in IntelliJ / VS Code.
     * Do not remove or change this method.
     */
    public static void main(String[] args) {
        new ExTemplate().solve(); // FILL: update class name here too
    }

    /**
     * All exercise tasks live inside this method.
     *
     * STRUCTURE PER TASK:
     *   section("Task N: Short description");
     *   // TODO comment explaining exactly what the learner must write
     *   Type varName = ???;   // the stub they will replace
     *   // Self-check — do not remove
     *   assertEquals(expected, varName, "message shown if this check fails");
     *
     * AIM FOR 4–6 TASKS. Increase difficulty gradually.
     */
    @Override
    public void solve() {

        // ── FILL: replace the task descriptions and TODOs below ───────────

        section("Task 1: FILL — short task title");

        // FILL: Write a comment explaining what the learner must declare or implement.
        // Example:
        //   // TODO: Declare an int named 'count' and set it to 42
        //   int count = 0; // TODO: change 0 to 42

        // TODO: fill this stub in
        Object task1Result = null; // FILL: change type and name, provide a sensible default (null / 0 / false)

        // ── Self-check (keep this block) ───────────────────────────────────
        assertNotNull(task1Result, "task1Result should not be null"); // FILL: replace with a real assertion
        print("Task 1 result: " + task1Result);
        // ───────────────────────────────────────────────────────────────────


        section("Task 2: FILL — short task title");

        // FILL: explain what the learner must do
        // TODO: ...
        Object task2Result = null; // FILL

        // ── Self-check ─────────────────────────────────────────────────────
        assertNotNull(task2Result, "task2Result should not be null"); // FILL
        print("Task 2 result: " + task2Result);
        // ───────────────────────────────────────────────────────────────────


        section("Task 3: FILL — short task title");

        // FILL: explain what the learner must do
        // TODO: ...
        Object task3Result = null; // FILL

        // ── Self-check ─────────────────────────────────────────────────────
        assertNotNull(task3Result, "task3Result should not be null"); // FILL
        print("Task 3 result: " + task3Result);
        // ───────────────────────────────────────────────────────────────────


        section("Task 4: FILL — short task title");

        // FILL: explain what the learner must do
        // TODO: ...
        Object task4Result = null; // FILL

        // ── Self-check ─────────────────────────────────────────────────────
        assertNotNull(task4Result, "task4Result should not be null"); // FILL
        print("Task 4 result: " + task4Result);
        // ───────────────────────────────────────────────────────────────────


        // FILL: add Task 5 / Task 6 following the same pattern if needed
    }

    // ─── Assertion reference ──────────────────────────────────────────────
    //
    // Use these inherited helpers inside solve():
    //
    //   assertEquals("expected", actual, "fail message");
    //   assertEquals(42, count, "count should be 42");
    //   assertEquals(3.14, result, 0.01, "result within delta of 0.01");
    //   assertTrue(condition, "condition should be true");
    //   assertFalse(condition, "condition should be false");
    //   assertNotNull(value, "value should not be null");
    //   assertContains(string, substring, "string should contain substring");
    //
    // If any assertion fails, ✗ FAIL is printed with the expected vs actual.
    // If it passes, ✓ PASS is printed.
    //
    // All assertions are non-throwing — the exercise continues even after a failure,
    // so the learner sees all failures at once.
    // ─────────────────────────────────────────────────────────────────────
}
