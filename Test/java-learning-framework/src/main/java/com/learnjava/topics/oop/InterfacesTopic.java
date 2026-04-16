package com.learnjava.topics.oop;

import com.learnjava.core.*;
import com.learnjava.workspace.oop.Ex07_Interfaces;

import java.util.List;

/**
 * Topic 7 — Interfaces
 *
 * <p>Covers: interface declaration, implementing multiple interfaces,
 * default methods, static interface methods, functional interfaces, Comparable.
 */
public final class InterfacesTopic extends AbstractTopic {

    @Override public String getId()          { return "oop_interfaces"; }
    @Override public String getName()        { return "Interfaces"; }
    @Override public String getDescription() { return "Interface contracts, multiple implementation, default/static methods"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.OOP; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Interface Fundamentals",
                """
                An interface defines a CONTRACT — what an object CAN DO, not what it IS.
                  • All methods are implicitly public abstract (before Java 8)
                  • Fields are implicitly public static final
                  • A class can implement MULTIPLE interfaces (unlike extends)
                  • Keyword: implements (not extends)""",
                """
                interface Drawable {
                    void draw();                         // abstract — must implement
                    default void print() {               // default — optional override
                        System.out.println("Printing: " + this);
                    }
                }
                interface Resizable {
                    void resize(double factor);
                }
                class Circle implements Drawable, Resizable {
                    private double radius;
                    @Override public void draw()                { System.out.println("○ r=" + radius); }
                    @Override public void resize(double factor) { radius *= factor; }
                }""",
                () -> {
                    System.out.println("  Circle implements both Drawable AND Resizable.");
                    System.out.println("  draw()        → ○ r=5.0");
                    System.out.println("  resize(2.0)   → radius becomes 10.0");
                    System.out.println("  draw()        → ○ r=10.0");
                }
            ),

            ConceptSection.withDemo(
                "Comparable<T> — Natural Ordering",
                """
                The Comparable interface gives objects a NATURAL ORDER.
                Implement compareTo(T other) → negative, 0, or positive.
                  • negative → this < other
                  • 0        → this == other
                  • positive → this > other
                Collections.sort() and Arrays.sort() use this automatically.""",
                """
                class Student implements Comparable<Student> {
                    private String name;
                    private double gpa;

                    @Override
                    public int compareTo(Student other) {
                        return Double.compare(other.gpa, this.gpa); // descending GPA
                    }
                }
                List<Student> list = ...;
                Collections.sort(list); // sorts by GPA descending""",
                () -> {
                    System.out.println("  Implementing Comparable<Student> by GPA (descending):");
                    System.out.println("  [Alice 3.9, Bob 3.5, Carol 3.7] → sorted → [Alice, Carol, Bob]");
                }
            ),

            ConceptSection.withDemo(
                "Functional Interfaces & Lambdas",
                """
                A functional interface has exactly ONE abstract method.
                @FunctionalInterface annotation enforces this at compile time.
                These can be implemented with LAMBDA expressions (Java 8+).

                Built-in functional interfaces (java.util.function):
                  • Predicate<T>   → T → boolean
                  • Function<T,R>  → T → R
                  • Consumer<T>    → T → void
                  • Supplier<T>    → () → T
                  • Comparator<T>  → (T,T) → int""",
                """
                @FunctionalInterface
                interface Validator<T> {
                    boolean validate(T value);
                }
                Validator<String> notEmpty = s -> !s.isBlank();
                Validator<Integer> positive = n -> n > 0;

                System.out.println(notEmpty.validate("hello")); // true
                System.out.println(positive.validate(-5));      // false""",
                () -> {
                    java.util.function.Predicate<String> notEmpty = s -> !s.isBlank();
                    java.util.function.Predicate<Integer> positive = n -> n > 0;
                    System.out.println("  notEmpty.test(\"hello\") → " + notEmpty.test("hello"));
                    System.out.println("  notEmpty.test(\"\")      → " + notEmpty.test(""));
                    System.out.println("  positive.test(5)       → " + positive.test(5));
                    System.out.println("  positive.test(-3)      → " + positive.test(-3));
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("oop_interfaces_01")
                .title("Interface vs Abstract Class Quiz")
                .description("Decide which to use in real design scenarios.")
                .xp(30)
                .hint("Interface = contract/capability, Abstract = shared code + contract")
                .hint("If you need to share implementation, use abstract class. If only contract, use interface.")
                .solution("""
                    1. Interface (different animals, same capability)
                    2. Abstract class (shared payroll logic)
                    3. Both (implement Serializable AND extend AbstractEntity)
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: You want Bird, Fish, and Airplane to all have a fly() capability.");
                    ui.print("      They share no common logic. Use interface or abstract class?");
                    String a1 = ui.prompt(sc, "interface / abstract").trim().toLowerCase();
                    if (a1.contains("interface")) { ui.success("Interface — pure contract, unrelated types"); ok++; }
                    else ui.error("Interface — these types are unrelated, just share a capability.");

                    ui.print("\n  Q2: FullTimeEmployee and PartTimeEmployee both need a calculatePay()");
                    ui.print("      method but with different formulas, and they SHARE deduction logic.");
                    ui.print("      Use interface or abstract class?");
                    String a2 = ui.prompt(sc, "interface / abstract").trim().toLowerCase();
                    if (a2.contains("abstract")) { ui.success("Abstract class — shared implementation!"); ok++; }
                    else ui.error("Abstract class — when shared code exists, use abstract class.");

                    return ok >= 1;
                })
                .build(),

            Exercise.builder()
                .id("oop_interfaces_02")
                .title("Sortable Products with Comparable")
                .description("Implement Comparable<Product> and a custom Validator interface.")
                .xp(80)
                .instruction("Open:  workspace/oop/Ex07_Interfaces.java")
                .instruction("Implement Comparable<Product> (sort by price ascending).")
                .instruction("Implement a Validator<T> functional interface.")
                .hint("compareTo for ascending order: return Double.compare(this.price, other.price)")
                .hint("For descending: swap this and other in Double.compare")
                .solution("""
                    class Product implements Comparable<Product> {
                        private String name;
                        private double price;
                        public Product(String n, double p) { name=n; price=p; }
                        @Override public int compareTo(Product o) {
                            return Double.compare(this.price, o.price);
                        }
                        @Override public String toString() { return name+"=$"+price; }
                    }
                    """)
                .workspaceFile("workspace/oop/Ex07_Interfaces.java")
                .workspaceSupplier(Ex07_Interfaces::new)
                .build()
        );
    }
}
