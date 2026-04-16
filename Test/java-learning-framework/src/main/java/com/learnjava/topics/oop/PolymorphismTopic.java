package com.learnjava.topics.oop;

import com.learnjava.core.*;
import com.learnjava.workspace.oop.Ex08_Polymorphism;

import java.util.List;

/**
 * Topic 8 — Polymorphism
 *
 * <p>Covers: compile-time (overloading) vs runtime (overriding) polymorphism,
 * Liskov substitution, dynamic dispatch, abstract type references.
 */
public final class PolymorphismTopic extends AbstractTopic {

    @Override public String getId()          { return "oop_polymorphism"; }
    @Override public String getName()        { return "Polymorphism"; }
    @Override public String getDescription() { return "Runtime dispatch, LSP, abstract type references, design benefits"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.OOP; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Two Types of Polymorphism",
                """
                1. COMPILE-TIME (static) — method overloading
                   Resolved at compile time based on parameter types.

                2. RUNTIME (dynamic) — method overriding + dynamic dispatch
                   Resolved at runtime based on the ACTUAL object type,
                   even when the reference is of the supertype.""",
                """
                // Compile-time
                static void process(int n)    { System.out.println("int: "    + n); }
                static void process(String s) { System.out.println("String: " + s); }

                // Runtime
                Animal a = new Dog("Rex");    // Dog IS-A Animal
                a.speak();  // calls Dog.speak(), NOT Animal.speak()""",
                () -> {
                    System.out.println("  Compile-time (overloading):");
                    System.out.println("    process(42)      → int: 42");
                    System.out.println("    process(\"hello\") → String: hello");
                    System.out.println("\n  Runtime (dynamic dispatch):");
                    System.out.println("    Animal ref → Dog instance → Dog.speak() called");
                }
            ),

            ConceptSection.withDemo(
                "Power of Polymorphism — Uniform Treatment",
                """
                Store different types in a parent-type list.
                Call the same method on all — each behaves differently.
                This is the OPEN/CLOSED principle in action:
                  • Open for extension (add Dog, Cat, Bird...)
                  • Closed for modification (the loop never changes)""",
                """
                List<Shape> shapes = List.of(
                    new Circle(5),
                    new Rectangle(4, 6),
                    new Triangle(3, 4)
                );
                for (Shape s : shapes) {
                    System.out.printf("%-12s area = %.2f%n",
                        s.getClass().getSimpleName(), s.area());
                }""",
                () -> {
                    System.out.println("  Circle       area = 78.54");
                    System.out.println("  Rectangle    area = 24.00");
                    System.out.println("  Triangle     area = 6.00");
                    System.out.println("  (each area() call dispatches to the correct subclass)");
                }
            ),

            ConceptSection.of(
                "Liskov Substitution Principle (LSP)",
                """
                A subclass should be substitutable for its superclass WITHOUT breaking behaviour.

                Violation example — Square extends Rectangle (seems logical geometrically,
                but breaks behavioural expectations):
                  rect.setWidth(5);   // for Square this also sets height = 5
                  rect.setHeight(3);  // for Square this also sets width = 3
                  rect.area();        // expected 15 (5×3), got 9 (3×3) — BROKEN!

                Rule: design inheritance around BEHAVIOUR, not just structure.""",
                """
                // Bad — LSP violation
                class Square extends Rectangle { ... }

                // Good — use composition or separate hierarchy
                interface HasArea { double area(); }
                class Square implements HasArea { ... }
                class Rectangle implements HasArea { ... }"""
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("oop_polymorphism_01")
                .title("Dynamic Dispatch Tracer")
                .description("Trace output through an inheritance hierarchy — no running allowed.")
                .xp(35)
                .hint("The runtime type (actual object) determines which method runs.")
                .hint("Even if the variable is declared as Animal, if the object is Dog, Dog's method runs.")
                .solution("""
                    Line 1: Animal.describe → "I am an Animal."
                    Line 2: Dog.describe    → "I am a Dog."
                    Line 3: Dog.describe    → "I am a Dog." (ref is Animal, but object is Dog)
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    ui.codeBlock("""
                        class Animal { public String describe() { return "I am an Animal."; } }
                        class Dog extends Animal {
                            @Override public String describe() { return "I am a Dog."; }
                        }
                        Animal a1 = new Animal();
                        Animal a2 = new Dog();
                        Dog    d1 = new Dog();
                        System.out.println(a1.describe());  // (1)
                        System.out.println(a2.describe());  // (2)
                        System.out.println(d1.describe());  // (3)""");

                    int ok = 0;
                    ui.print("\n  What does line (1) print?");
                    if (ui.prompt(sc,"Answer").trim().toLowerCase().contains("animal")) {
                        ui.success("Correct!"); ok++;
                    } else ui.error("Expected: I am an Animal.");

                    ui.print("  What does line (2) print?");
                    if (ui.prompt(sc,"Answer").trim().toLowerCase().contains("dog")) {
                        ui.success("Correct! Runtime type is Dog — Dog's method runs."); ok++;
                    } else ui.error("Expected: I am a Dog.");

                    return ok >= 1;
                })
                .build(),

            Exercise.builder()
                .id("oop_polymorphism_02")
                .title("Employee Payroll — Polymorphic Calculation")
                .description("Process different employee types uniformly through a shared interface.")
                .xp(90)
                .instruction("Open:  workspace/oop/Ex08_Polymorphism.java")
                .instruction("Create FullTimeEmployee and ContractEmployee, both extending Employee.")
                .instruction("Process them through a List<Employee> and compute the total payroll.")
                .hint("FullTimeEmployee pay = monthlySalary")
                .hint("ContractEmployee pay = hourlyRate × hoursWorked")
                .hint("The payroll loop should only call employee.calculatePay() — it never switches on type.")
                .solution("""
                    abstract class Employee {
                        protected String name;
                        public Employee(String name) { this.name = name; }
                        public abstract double calculatePay();
                        public String getName() { return name; }
                    }
                    class FullTimeEmployee extends Employee {
                        private double monthlySalary;
                        public FullTimeEmployee(String name, double salary) {
                            super(name); monthlySalary = salary;
                        }
                        @Override public double calculatePay() { return monthlySalary; }
                    }
                    class ContractEmployee extends Employee {
                        private double hourlyRate, hoursWorked;
                        public ContractEmployee(String name, double rate, double hours) {
                            super(name); hourlyRate = rate; hoursWorked = hours;
                        }
                        @Override public double calculatePay() { return hourlyRate * hoursWorked; }
                    }
                    """)
                .workspaceFile("workspace/oop/Ex08_Polymorphism.java")
                .workspaceSupplier(Ex08_Polymorphism::new)
                .build()
        );
    }
}
