package com.learnjava.topics.basics;

import com.learnjava.core.*;
import com.learnjava.workspace.basics.Ex04_Methods;

import java.util.List;

/**
 * Topic 4 — Methods
 *
 * <p>Covers: method structure, parameters, return types, overloading,
 * varargs, recursion, static vs instance methods, scope.
 */
public final class MethodsTopic extends AbstractTopic {

    @Override public String getId()          { return "basics_methods"; }
    @Override public String getName()        { return "Methods"; }
    @Override public String getDescription() { return "Method design, overloading, recursion, scope"; }
    @Override public Difficulty getDifficulty() { return Difficulty.BEGINNER; }
    @Override public Category getCategory()  { return Category.BASICS; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Anatomy of a Method",
                """
                access  returnType  name(params) { body }
                  ↑         ↑        ↑      ↑
                public   double  average(int a, int b)

                • void   → returns nothing
                • static → belongs to the class, not an instance
                • return → sends a value back to the caller""",
                """
                public static double average(int a, int b) {
                    return (a + b) / 2.0;
                }
                // Call:
                double result = average(10, 20); // 15.0""",
                () -> {
                    System.out.println("  average(10,20) = " + average(10, 20));
                    System.out.println("  average(7,3)   = " + average(7, 3));
                }
            ),

            ConceptSection.withDemo(
                "Method Overloading",
                """
                Same method NAME, different PARAMETER LISTS. Java picks the right version
                at compile time based on argument types/count. Return type alone is NOT enough.""",
                """
                static int    add(int a, int b)              { return a + b; }
                static double add(double a, double b)        { return a + b; }
                static String add(String a, String b)        { return a + b; }
                static int    add(int a, int b, int c)       { return a+b+c; }""",
                () -> {
                    System.out.println("  add(1,2)         = " + add(1, 2));
                    System.out.println("  add(1.5,2.5)     = " + add(1.5, 2.5));
                    System.out.println("  add(\"Hi\",\" World\")= " + add("Hi", " World"));
                    System.out.println("  add(1,2,3)       = " + add(1, 2, 3));
                }
            ),

            ConceptSection.withDemo(
                "Varargs",
                """
                Varargs (variable arguments) allow a method to accept any number of arguments.
                The vararg parameter MUST be last and creates an array inside the method.""",
                """
                static int sum(int... numbers) {
                    int total = 0;
                    for (int n : numbers) total += n;
                    return total;
                }
                sum(1, 2, 3)        // 6
                sum(10, 20, 30, 40) // 100""",
                () -> {
                    System.out.println("  sum(1,2,3)        = " + sum(1, 2, 3));
                    System.out.println("  sum(10,20,30,40)  = " + sum(10, 20, 30, 40));
                    System.out.println("  sum()             = " + sum());
                }
            ),

            ConceptSection.withDemo(
                "Recursion",
                """
                A method that calls ITSELF. Every recursive solution needs:
                  1. BASE CASE — stops the recursion (no more calls)
                  2. RECURSIVE CASE — breaks the problem into a smaller version

                Warning: Recursion without a base case → StackOverflowError!""",
                """
                static long factorial(int n) {       // 5! = 5×4×3×2×1 = 120
                    if (n <= 1) return 1;             // ← base case
                    return n * factorial(n - 1);      // ← recursive case
                }""",
                () -> {
                    System.out.println("  0! = " + factorial(0));
                    System.out.println("  1! = " + factorial(1));
                    System.out.println("  5! = " + factorial(5));
                    System.out.println("  10!= " + factorial(10));
                }
            ),

            ConceptSection.of(
                "Scope",
                """
                Variables live only within their enclosing { } block.
                  • Local variable  → exists only inside its method
                  • Parameter       → exists only inside its method
                  • Field (class)   → exists for the lifetime of the object

                Tip: prefer the NARROWEST scope possible — reduces bugs.""",
                """
                static void scopeDemo() {
                    int x = 10;                 // local to scopeDemo
                    if (true) {
                        int y = 20;             // local to this block
                        System.out.println(x);  // OK — x is in scope
                        System.out.println(y);  // OK
                    }
                    // System.out.println(y);   // COMPILE ERROR — y out of scope
                }"""
            )
        );
    }

    // ─── Demo helpers (private static so the demo lambdas can call them) ─

    private static double average(int a, int b) { return (a + b) / 2.0; }
    private static int    add(int a, int b)       { return a + b; }
    private static double add(double a, double b) { return a + b; }
    private static String add(String a, String b) { return a + b; }
    private static int    add(int a, int b, int c){ return a + b + c; }
    private static int    sum(int... nums) { int t = 0; for (int n : nums) t += n; return t; }
    private static long   factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }

    // ─── Exercises ────────────────────────────────────────────────────────

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("basics_methods_01")
                .title("Method Design Quiz")
                .description("Design method signatures before you write the body.")
                .xp(25)
                .instruction("Write the correct method SIGNATURE (access + returnType + name + params).")
                .hint("Focus on: what goes IN (params) and what comes OUT (return type).")
                .solution("""
                    1. public static double celsiusToFahrenheit(double celsius)
                    2. public static boolean isPrime(int n)
                    3. public static String repeat(String s, int times)
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: A method that converts Celsius to Fahrenheit. Input: one decimal. Returns: decimal.");
                    ui.print("      Write the full signature:");
                    String a1 = ui.prompt(sc, "Signature").trim().toLowerCase();
                    boolean q1 = a1.contains("double") && a1.contains("celsius")
                            && (a1.contains("fahrenheit") || a1.contains("tof"));
                    if (q1) { ui.success("Correct!"); ok++; }
                    else ui.error("Expected something like: double celsiusToFahrenheit(double celsius)");

                    ui.print("\n  Q2: A method that checks if an integer is prime. Returns true/false.");
                    String a2 = ui.prompt(sc, "Signature").trim().toLowerCase();
                    boolean q2 = a2.contains("boolean") && a2.contains("int")
                            && (a2.contains("prime") || a2.contains("isprime"));
                    if (q2) { ui.success("Correct!"); ok++; }
                    else ui.error("Expected: boolean isPrime(int n)");

                    return ok >= 1;
                })
                .build(),

            Exercise.builder()
                .id("basics_methods_02")
                .title("Calculator + Fibonacci + isPrime")
                .description("Build and test four essential methods.")
                .xp(75)
                .instruction("Open:  workspace/basics/Ex04_Methods.java")
                .instruction("Implement: calculate(op,a,b), fibonacci(n), isPrime(n), repeatString(s,n)")
                .hint("isPrime: check divisors from 2 to √n only (Math.sqrt(n))")
                .hint("fibonacci: base cases: fib(0)=0, fib(1)=1. Otherwise fib(n)=fib(n-1)+fib(n-2)")
                .hint("calculate: use a switch on op ('+','-','*','/') — guard against division by zero")
                .solution("""
                    public double calculate(char op, double a, double b) {
                        return switch (op) {
                            case '+' -> a + b;
                            case '-' -> a - b;
                            case '*' -> a * b;
                            case '/' -> b == 0 ? Double.NaN : a / b;
                            default  -> throw new IllegalArgumentException("Unknown op: " + op);
                        };
                    }
                    public long fibonacci(int n) {
                        if (n <= 0) return 0;
                        if (n == 1) return 1;
                        return fibonacci(n - 1) + fibonacci(n - 2);
                    }
                    public boolean isPrime(int n) {
                        if (n < 2) return false;
                        for (int i = 2; i <= Math.sqrt(n); i++)
                            if (n % i == 0) return false;
                        return true;
                    }
                    """)
                .workspaceFile("workspace/basics/Ex04_Methods.java")
                .workspaceSupplier(Ex04_Methods::new)
                .build()
        );
    }
}
