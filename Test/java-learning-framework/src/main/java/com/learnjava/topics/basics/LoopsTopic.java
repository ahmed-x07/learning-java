package com.learnjava.topics.basics;

import com.learnjava.core.*;
import com.learnjava.workspace.basics.Ex02_Loops;

import java.util.List;

/**
 * Topic 2 — Loops
 *
 * <p>Covers: for, while, do-while, enhanced for-each, break, continue,
 * nested loops, loop labels.
 */
public final class LoopsTopic extends AbstractTopic {

    @Override public String getId()          { return "basics_loops"; }
    @Override public String getName()        { return "Loops"; }
    @Override public String getDescription() { return "for, while, do-while, enhanced for, break/continue"; }
    @Override public Difficulty getDifficulty() { return Difficulty.BEGINNER; }
    @Override public Category getCategory()  { return Category.BASICS; }

    // ─── Concepts ─────────────────────────────────────────────────────────

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "for Loop",
                """
                Use a for loop when you know EXACTLY how many times to repeat.
                Structure:  for (init; condition; update) { body }""",
                """
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Count: " + i);
                }
                // Backward: step -1
                for (int i = 10; i >= 1; i--) {
                    System.out.print(i + " ");
                }""",
                () -> {
                    System.out.println("  Forward count:");
                    for (int i = 1; i <= 5; i++) System.out.print("    " + i + " ");
                    System.out.println();
                    System.out.println("  Backward countdown:");
                    for (int i = 5; i >= 1; i--) System.out.print("    " + i + " ");
                    System.out.println();
                }
            ),

            ConceptSection.withDemo(
                "while Loop",
                """
                Use a while loop when you don't know in advance how many times to repeat.
                Check condition BEFORE each iteration.""",
                """
                int n = 1;
                while (n <= 32) {
                    System.out.println(n);
                    n *= 2;   // double each iteration
                }""",
                () -> {
                    int n = 1;
                    System.out.println("  Powers of 2 up to 32:");
                    while (n <= 32) { System.out.print("    " + n); n *= 2; }
                    System.out.println();
                }
            ),

            ConceptSection.withDemo(
                "do-while Loop",
                """
                Like while, but the body runs AT LEAST ONCE — condition checked AFTER.
                Use when you always need one execution (e.g. input validation).""",
                """
                int count = 0;
                do {
                    System.out.println("Executed! count=" + count);
                    count++;
                } while (count < 3);""",
                () -> {
                    int count = 0;
                    do { System.out.println("    Executed! count=" + count); count++; }
                    while (count < 3);
                }
            ),

            ConceptSection.withDemo(
                "Enhanced for-each",
                """
                Cleanest way to iterate over arrays and collections (no index needed).""",
                """
                String[] fruits = {"Apple", "Banana", "Cherry"};
                for (String fruit : fruits) {
                    System.out.println(fruit);
                }""",
                () -> {
                    String[] fruits = {"Apple", "Banana", "Cherry"};
                    for (String fruit : fruits) System.out.println("    " + fruit);
                }
            ),

            ConceptSection.withDemo(
                "break and continue",
                """
                break   — immediately exits the loop
                continue — skips current iteration, jumps to next""",
                """
                // Print only odd numbers; stop at 10
                for (int i = 1; i <= 20; i++) {
                    if (i > 10) break;       // stop
                    if (i % 2 == 0) continue; // skip evens
                    System.out.print(i + " ");
                }""",
                () -> {
                    System.out.print("  Odd numbers up to 10: ");
                    for (int i = 1; i <= 20; i++) {
                        if (i > 10) break;
                        if (i % 2 == 0) continue;
                        System.out.print(i + " ");
                    }
                    System.out.println();
                }
            ),

            ConceptSection.withDemo(
                "Nested Loops",
                """
                A loop inside another loop. Useful for 2D structures (grids, matrices).
                Be careful: nested loops multiply iterations (n×m).""",
                """
                for (int row = 1; row <= 3; row++) {
                    for (int col = 1; col <= 4; col++) {
                        System.out.print(row + "×" + col + "=" + (row*col) + "  ");
                    }
                    System.out.println();
                }""",
                () -> {
                    for (int row = 1; row <= 3; row++) {
                        System.out.print("  ");
                        for (int col = 1; col <= 4; col++)
                            System.out.printf("%d×%d=%-3d  ", row, col, row * col);
                        System.out.println();
                    }
                }
            )
        );
    }

    // ─── Exercises ────────────────────────────────────────────────────────

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("basics_loops_01")
                .title("Loop Prediction")
                .description("Predict what these loops print — without running them.")
                .xp(25)
                .instruction("Think before answering! This tests your mental model.")
                .hint("For loop i=1..5 with print(i*i): square each number (1,4,9,16,25)")
                .hint("while(n>0): n=16, halved each time: 16,8,4,2,1")
                .solution("""
                    Q1: 1 4 9 16 25   (i*i for i=1 to 5)
                    Q2: 16 8 4 2 1    (halved until 0)
                    Q3: 0 1 2 3       (do-while, condition checked AFTER)
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int score = 0;

                    ui.print("\n  Q1: What does this print?");
                    ui.codeBlock("for (int i=1; i<=5; i++) System.out.print(i*i + \" \");");
                    String a1 = ui.prompt(sc, "Output").trim();
                    if (a1.replaceAll("\\s+", " ").trim().equals("1 4 9 16 25")) {
                        ui.success("Correct!"); score++;
                    } else ui.error("Expected: 1 4 9 16 25");

                    ui.print("\n  Q2: What does this print?");
                    ui.codeBlock("int n=16; while(n>0){System.out.print(n+\" \"); n/=2;}");
                    String a2 = ui.prompt(sc, "Output").trim();
                    if (a2.replaceAll("\\s+", " ").trim().equals("16 8 4 2 1")) {
                        ui.success("Correct!"); score++;
                    } else ui.error("Expected: 16 8 4 2 1");

                    ui.print("\n  Q3: What does this print?");
                    ui.codeBlock("int x=0; do{ System.out.print(x+\" \"); x++; }while(x<4);");
                    String a3 = ui.prompt(sc, "Output").trim();
                    if (a3.replaceAll("\\s+", " ").trim().equals("0 1 2 3")) {
                        ui.success("Correct!"); score++;
                    } else ui.error("Expected: 0 1 2 3");

                    return score >= 2;
                })
                .build(),

            Exercise.builder()
                .id("basics_loops_02")
                .title("FizzBuzz + Sum + Reverse")
                .description("Three classic loop exercises in one workspace file.")
                .xp(70)
                .instruction("Open:  workspace/basics/Ex02_Loops.java")
                .instruction("Implement fizzBuzz(), sumDigits(n), and reverseString(s).")
                .instruction("Run solve() — all ✓ checks must pass.")
                .hint("FizzBuzz: check % 15 FIRST, then % 3, then % 5 (order matters!)")
                .hint("sumDigits: use a while loop, extract last digit with n%10, then n/=10")
                .hint("reverseString: loop from end to start, build a new String char by char")
                .solution("""
                    // FizzBuzz
                    for (int i = 1; i <= 100; i++) {
                        if      (i % 15 == 0) System.out.println("FizzBuzz");
                        else if (i % 3  == 0) System.out.println("Fizz");
                        else if (i % 5  == 0) System.out.println("Buzz");
                        else                  System.out.println(i);
                    }

                    // sumDigits
                    int sum = 0;
                    while (n != 0) { sum += n % 10; n /= 10; }
                    return sum;

                    // reverseString
                    String result = "";
                    for (int i = s.length()-1; i >= 0; i--) result += s.charAt(i);
                    return result;
                    """)
                .workspaceFile("workspace/basics/Ex02_Loops.java")
                .workspaceSupplier(Ex02_Loops::new)
                .build(),

            Exercise.builder()
                .id("basics_loops_03")
                .title("Pattern Printing Challenge")
                .description("Print a right-angle triangle of stars using nested loops.")
                .xp(40)
                .instruction("Print 5 rows. Row n has n stars.")
                .instruction("Expected:\n  *\n  **\n  ***\n  ****\n  *****")
                .hint("Outer loop: rows 1..5. Inner loop: print '*' row times.")
                .hint("System.out.print('*') does NOT add newline. Use println() for row end.")
                .solution("""
                    for (int row = 1; row <= 5; row++) {
                        for (int col = 1; col <= row; col++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    ui.demoBox("Your solution output should match:");
                    for (int row = 1; row <= 5; row++) {
                        System.out.print("  ");
                        for (int col = 1; col <= row; col++) System.out.print("*");
                        System.out.println();
                    }
                    ui.print("\n  Did your code produce this exact pattern? (y/n)");
                    String ans = ui.prompt(sc, "").trim().toLowerCase();
                    return ans.equals("y") || ans.equals("yes");
                })
                .build()
        );
    }
}
