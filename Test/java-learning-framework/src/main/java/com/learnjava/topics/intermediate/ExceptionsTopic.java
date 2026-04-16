package com.learnjava.topics.intermediate;

import com.learnjava.core.*;
import com.learnjava.workspace.intermediate.Ex10_Exceptions;

import java.util.List;

/**
 * Topic 10 — Exception Handling
 *
 * <p>Covers: checked vs unchecked exceptions, try/catch/finally, multi-catch,
 * try-with-resources, custom exceptions, exception chaining, best practices.
 */
public final class ExceptionsTopic extends AbstractTopic {

    @Override public String getId()          { return "intermediate_exceptions"; }
    @Override public String getName()        { return "Exception Handling"; }
    @Override public String getDescription() { return "Checked/unchecked, try-catch-finally, custom exceptions"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.INTERMEDIATE; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Exception Hierarchy",
                """
                Throwable
                  ├── Error          → JVM problems, do NOT catch (OutOfMemoryError)
                  └── Exception
                        ├── RuntimeException (Unchecked)
                        │     ├── NullPointerException
                        │     ├── IllegalArgumentException
                        │     ├── IndexOutOfBoundsException
                        │     └── ArithmeticException
                        └── IOException (Checked)      ← must declare or handle
                              ├── FileNotFoundException
                              └── ...

                CHECKED — compiler forces you to handle (throws or try/catch)
                UNCHECKED — programming mistakes, not forced to handle""",
                null,
                () -> {
                    System.out.println("  Demonstrating common exceptions:");
                    try { int x = 5 / 0; }
                    catch (ArithmeticException e) { System.out.println("  ArithmeticException: " + e.getMessage()); }
                    try { String s = null; s.length(); }
                    catch (NullPointerException e) { System.out.println("  NullPointerException caught"); }
                    try { int[] arr = new int[3]; arr[5] = 1; }
                    catch (ArrayIndexOutOfBoundsException e) { System.out.println("  ArrayIndexOutOfBounds: " + e.getMessage()); }
                }
            ),

            ConceptSection.withDemo(
                "try / catch / finally",
                """
                try { risky code }
                catch (ExceptionType e) { handle it }
                finally { ALWAYS runs — cleanup (close files, release resources) }

                Rules:
                  • Multiple catch blocks are evaluated top-to-bottom
                  • Catch the MOST SPECIFIC exception first
                  • finally runs even if an exception is thrown or return is called""",
                """
                try {
                    int result = Integer.parseInt("abc");
                } catch (NumberFormatException e) {
                    System.out.println("Bad number: " + e.getMessage());
                } catch (Exception e) {       // catches anything else
                    System.out.println("Unexpected: " + e.getMessage());
                } finally {
                    System.out.println("Always runs");
                }""",
                () -> {
                    try {
                        Integer.parseInt("abc");
                    } catch (NumberFormatException e) {
                        System.out.println("  Caught NumberFormatException: " + e.getMessage());
                    } finally {
                        System.out.println("  finally block ran.");
                    }
                }
            ),

            ConceptSection.withDemo(
                "Multi-Catch & try-with-resources",
                """
                Multi-catch: handle multiple types in one block (Java 7+)
                  catch (IOException | SQLException e) { ... }

                try-with-resources: auto-closes Closeable resources (Java 7+)
                  try (Resource r = new Resource()) { use r }
                  // r.close() is called automatically — no finally needed""",
                """
                // Multi-catch
                try {
                    // risky
                } catch (NumberFormatException | IllegalArgumentException e) {
                    System.out.println("Input error: " + e.getMessage());
                }

                // try-with-resources (simulated here)
                try (java.io.StringReader sr = new java.io.StringReader("hello")) {
                    int ch;
                    while ((ch = sr.read()) != -1) System.out.print((char) ch);
                } // sr.close() called automatically""",
                () -> {
                    try (java.io.StringReader sr = new java.io.StringReader("Hello World")) {
                        char[] buf = new char[5];
                        sr.read(buf);
                        System.out.println("  Read: " + new String(buf));
                        System.out.println("  StringReader closed automatically.");
                    } catch (java.io.IOException e) {
                        System.out.println("  IO error: " + e.getMessage());
                    }
                }
            ),

            ConceptSection.of(
                "Custom Exceptions",
                """
                Create custom exceptions when you need domain-specific error meaning.
                  • Extend RuntimeException → unchecked (preferred for most cases)
                  • Extend Exception        → checked (only when caller MUST handle it)
                  • Always provide a message constructor
                  • Provide a cause constructor for exception chaining""",
                """
                public class InsufficientFundsException extends RuntimeException {
                    private final double amount;

                    public InsufficientFundsException(double amount) {
                        super("Insufficient funds. Needed: " + amount);
                        this.amount = amount;
                    }
                    public double getAmount() { return amount; }
                }

                // Usage
                void withdraw(double amount) {
                    if (amount > balance) {
                        throw new InsufficientFundsException(amount);
                    }
                    balance -= amount;
                }"""
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("intermediate_exceptions_01")
                .title("Exception Type Quiz")
                .description("Identify checked vs unchecked, and predict exception propagation.")
                .xp(30)
                .hint("Checked exceptions MUST be declared in throws clause or caught.")
                .hint("Unchecked = RuntimeException subclasses. Checked = Exception subclasses (not Runtime).")
                .solution("""
                    1. Unchecked — NullPointerException extends RuntimeException
                    2. Checked   — IOException does NOT extend RuntimeException
                    3. The exception propagates up the call stack until caught or JVM terminates
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: Is NullPointerException checked or unchecked?");
                    String a1 = ui.prompt(sc, "checked/unchecked").trim().toLowerCase();
                    if (a1.contains("unchecked")) { ui.success("Correct!"); ok++; }
                    else ui.error("Unchecked — it extends RuntimeException.");

                    ui.print("\n  Q2: Is IOException checked or unchecked?");
                    String a2 = ui.prompt(sc, "checked/unchecked").trim().toLowerCase();
                    if (a2.contains("checked") && !a2.contains("unchecked")) {
                        ui.success("Correct! IOException extends Exception, NOT RuntimeException."); ok++;
                    } else ui.error("Checked — must declare in throws or wrap in try/catch.");

                    ui.print("\n  Q3: What does 'finally' guarantee?");
                    String a3 = ui.prompt(sc, "Answer").trim().toLowerCase();
                    if (a3.contains("always") || a3.contains("guaranteed") || a3.contains("runs")) {
                        ui.success("Correct! finally always runs (even on return)."); ok++;
                    } else ui.error("finally always executes regardless of exceptions.");

                    return ok >= 2;
                })
                .build(),

            Exercise.builder()
                .id("intermediate_exceptions_02")
                .title("Custom Exceptions + Safe Parsing")
                .description("Build domain exceptions and a safe integer parser.")
                .xp(75)
                .instruction("Open:  workspace/intermediate/Ex10_Exceptions.java")
                .instruction("Create InvalidAgeException and implement safeParse(String).")
                .instruction("setAge(int) should throw InvalidAgeException for age < 0 or > 150.")
                .hint("InvalidAgeException extends RuntimeException, takes int age arg")
                .hint("safeParse: use try/catch NumberFormatException, return Optional<Integer>")
                .solution("""
                    class InvalidAgeException extends RuntimeException {
                        private final int age;
                        public InvalidAgeException(int age) {
                            super("Invalid age: " + age + ". Must be 0-150.");
                            this.age = age;
                        }
                        public int getAge() { return age; }
                    }

                    public void setAge(int age) {
                        if (age < 0 || age > 150) throw new InvalidAgeException(age);
                        this.age = age;
                    }

                    public Optional<Integer> safeParse(String s) {
                        try { return Optional.of(Integer.parseInt(s)); }
                        catch (NumberFormatException e) { return Optional.empty(); }
                    }
                    """)
                .workspaceFile("workspace/intermediate/Ex10_Exceptions.java")
                .workspaceSupplier(Ex10_Exceptions::new)
                .build()
        );
    }
}
