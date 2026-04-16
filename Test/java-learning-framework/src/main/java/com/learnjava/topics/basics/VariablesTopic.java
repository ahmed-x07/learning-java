package com.learnjava.topics.basics;

import com.learnjava.core.*;
import com.learnjava.workspace.basics.Ex01_Variables;

import java.util.List;
import java.util.Scanner;

/**
 * Topic 1 — Variables &amp; Data Types
 *
 * <p>Covers: primitive types, reference types, type casting, constants (final),
 * var keyword (Java 10+), overflow behaviour.
 */
public final class VariablesTopic extends AbstractTopic {

    @Override public String getId()          { return "basics_variables"; }
    @Override public String getName()        { return "Variables & Data Types"; }
    @Override public String getDescription() { return "Primitive types, reference types, casting, constants"; }
    @Override public Difficulty getDifficulty() { return Difficulty.BEGINNER; }
    @Override public Category getCategory()  { return Category.BASICS; }

    // ─── Concept sections ─────────────────────────────────────────────────

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Primitive Types",
                "Java has 8 primitive types. They are the building blocks of all data.\n" +
                "  byte    \u2192  8-bit  integer  (-128 to 127)\n" +
                "  short   \u2192 16-bit  integer  (-32,768 to 32,767)\n" +
                "  int     \u2192 32-bit  integer  (most common)\n" +
                "  long    \u2192 64-bit  integer  (suffix L)\n" +
                "  float   \u2192 32-bit  decimal  (suffix f)\n" +
                "  double  \u2192 64-bit  decimal  (most common)\n" +
                "  char    \u2192 16-bit  Unicode  (single-quoted)\n" +
                "  boolean \u2192 true/false",
                "int    age    = 25;\n" +
                "long   pop    = 8_000_000_000L;   // underscore for readability\n" +
                "double salary = 75_000.50;\n" +
                "char   grade  = 'A';\n" +
                "boolean hired = true;",
                () -> {
                    int    age    = 25;
                    long   pop    = 8_000_000_000L;
                    double salary = 75_000.50;
                    char   grade  = 'A';
                    boolean hired = true;
                    System.out.println("  age    = " + age);
                    System.out.println("  pop    = " + pop);
                    System.out.println("  salary = " + salary);
                    System.out.println("  grade  = " + grade);
                    System.out.println("  hired  = " + hired);
                }
            ),

            ConceptSection.withDemo(
                "String — Reference Type",
                "String is not a primitive. It is an object (reference type).\n" +
                "Key facts:\n" +
                "  \u2022 Strings are IMMUTABLE \u2014 once created, they cannot change\n" +
                "  \u2022 String literals are stored in the String Pool (memory optimisation)\n" +
                "  \u2022 Use .equals() to compare content, NOT == (which compares references)",
                "String name = \"Alice\";\n" +
                "String copy = name;           // both point to same pool entry\n" +
                "System.out.println(name.length());      // 5\n" +
                "System.out.println(name.toUpperCase()); // ALICE\n" +
                "System.out.println(name.charAt(0));     // A\n" +
                "System.out.println(name.equals(\"Alice\")); // true (content check)",
                () -> {
                    String name = "Alice";
                    System.out.println("  length       = " + name.length());
                    System.out.println("  toUpperCase  = " + name.toUpperCase());
                    System.out.println("  charAt(0)    = " + name.charAt(0));
                    System.out.println("  contains 'li'= " + name.contains("li"));
                }
            ),

            ConceptSection.withDemo(
                "Type Casting",
                "Widening (safe, implicit): smaller type \u2192 larger type\n" +
                "Narrowing (lossy, explicit): larger type \u2192 smaller type",
                "// Widening \u2014 automatic\n" +
                "int x = 42;\n" +
                "long  l = x;   // int \u2192 long  (no cast needed)\n" +
                "double d = x;  // int \u2192 double\n\n" +
                "// Narrowing \u2014 explicit cast required\n" +
                "double pi = 3.14159;\n" +
                "int truncated = (int) pi;  // \u2192 3  (decimal part lost!)",
                () -> {
                    int    x = 42;
                    long   l = x;
                    double d = x;
                    System.out.println("  int→long   : " + l);
                    System.out.println("  int→double : " + d);
                    double pi = 3.14159;
                    int truncated = (int) pi;
                    System.out.println("  (int)3.14  : " + truncated + "  ← decimal part lost");
                }
            ),

            ConceptSection.withDemo(
                "Constants with final",
                "Use the 'final' keyword to declare a variable whose value cannot change.\n" +
                "Convention: constant names are UPPER_SNAKE_CASE.",
                "final int MAX_ATTEMPTS = 3;\n" +
                "final double PI = 3.14159;\n" +
                "// MAX_ATTEMPTS = 5;  // \u2190 Compile error!",
                () -> {
                    final int MAX = 3;
                    System.out.println("  MAX_ATTEMPTS = " + MAX);
                    System.out.println("  Trying to change it would be a compile-time error.");
                }
            ),

            ConceptSection.withDemo(
                "var — Local Type Inference (Java 10+)",
                "'var' lets the compiler infer the type from the right-hand side.\n" +
                "It is NOT dynamic typing \u2014 the type is still fixed at compile time.\n" +
                "Use var when the type is obvious from context.",
                "var message = \"Hello\";     // inferred: String\n" +
                "var count   = 10;          // inferred: int\n" +
                "var items   = new java.util.ArrayList<String>();  // inferred: ArrayList<String>\n" +
                "// var x;  \u2190 Compile error: cannot infer without initialiser",
                () -> {
                    var message = "Hello";
                    var count   = 10;
                    System.out.println("  message type = " + ((Object) message).getClass().getSimpleName());
                    System.out.println("  count   type = " + ((Object) count).getClass().getSimpleName());
                }
            )
        );
    }

    // ─── Exercises ────────────────────────────────────────────────────────

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            // ── Exercise 1: Quiz ─────────────────────────────────────────
            Exercise.builder()
                .id("basics_variables_01")
                .title("Type Detective")
                .description("Identify the correct Java type for each real-world value.")
                .xp(20)
                .instruction("Answer each question — exact Java keyword required.")
                .hint("Hint: Use 'int' for whole numbers, 'double' for decimals, 'boolean' for yes/no, 'char' for a single character, 'String' for words.")
                .hint("Hint: 'long' is for very large integers (billions+).")
                .solution("1. age \u2192 int\n2. price \u2192 double\n3. isLoggedIn \u2192 boolean\n4. grade \u2192 char\n5. name \u2192 String")
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    String[][] qa = {
                        {"A person's age (e.g. 28)", "int"},
                        {"A product price (e.g. 19.99)", "double"},
                        {"Whether a user is logged in", "boolean"},
                        {"A letter grade like A, B, or C", "char"},
                        {"A person's full name", "String"}
                    };
                    int correct = 0;
                    for (String[] pair : qa) {
                        ui.print("\n  Q: What Java type best represents: " + pair[0] + "?");
                        String ans = ui.prompt(sc, "Your answer").trim().toLowerCase();
                        if (ans.equals(pair[1].toLowerCase())) {
                            ui.success("Correct! → " + pair[1]);
                            correct++;
                        } else {
                            ui.error("Answer: " + pair[1] + "  (you said: " + ans + ")");
                        }
                    }
                    ui.print("\n  Score: " + correct + "/" + qa.length);
                    return correct >= 4;
                })
                .build(),

            // ── Exercise 2: Workspace ─────────────────────────────────────
            Exercise.builder()
                .id("basics_variables_02")
                .title("Declare & Use Variables")
                .description("Fill in variables of different types and watch the self-checks pass.")
                .xp(40)
                .instruction("Open  Ex01_Variables.java  in the workspace.")
                .instruction("Replace each TODO value and run the solve() method.")
                .instruction("All ✓ checks should pass before marking complete.")
                .hint("Hint: int age = 25; — just replace 0 with 25")
                .hint("Hint: String uses double quotes,  char uses single quotes.")
                .solution("int age = 25;\nString name = \"Alice\";\ndouble gpa = 3.85;\nboolean active = true;\nchar grade = 'A';")
                .workspaceFile("workspace/basics/Ex01_Variables.java")
                .workspaceSupplier(Ex01_Variables::new)
                .build(),

            // ── Exercise 3: Challenge ─────────────────────────────────────
            Exercise.builder()
                .id("basics_variables_03")
                .title("Overflow & Casting Challenge")
                .description("Think critically about what happens at the edges of numeric types.")
                .xp(35)
                .instruction("Answer without running code first — predict the output.")
                .hint("Hint: byte range is -128 to 127. What happens if you go above 127?")
                .hint("Hint: Overflow wraps around. (byte)(127 + 1) wraps to -128.")
                .solution("(byte)(127+1) = -128 (overflow)\n(int)3.99 = 3 (truncation)\n'A'+1 = 66 (char + int = int)")
                .challengeValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int correct = 0;

                    ui.print("\n  Q1: What is the value of (byte)(127 + 1) in Java?");
                    String a1 = ui.prompt(sc, "Answer").trim();
                    if (a1.equals("-128")) { ui.success("Correct!"); correct++; }
                    else ui.error("Expected: -128  — byte overflows and wraps to -128");

                    ui.print("\n  Q2: What does (int) 3.99 produce?");
                    String a2 = ui.prompt(sc, "Answer").trim();
                    if (a2.equals("3")) { ui.success("Correct! Truncation, not rounding."); correct++; }
                    else ui.error("Expected: 3  — casting truncates decimals");

                    ui.print("\n  Q3: What does System.out.println('A' + 1) print?");
                    String a3 = ui.prompt(sc, "Answer").trim();
                    if (a3.equals("66")) { ui.success("Correct! char + int = int (65 + 1 = 66)"); correct++; }
                    else ui.error("Expected: 66  — 'A' is 65 in ASCII; char + int promotes to int");

                    return correct >= 2;
                })
                .build()
        );
    }
}
