package com.learnjava.topics.oop;

import com.learnjava.core.*;
import com.learnjava.workspace.oop.Ex05_Classes;

import java.util.List;

/**
 * Topic 5 — Classes &amp; Objects
 *
 * <p>Covers: class structure, constructors, getters/setters, encapsulation,
 * this keyword, toString, equals, static members.
 */
public final class ClassesTopic extends AbstractTopic {

    @Override public String getId()          { return "oop_classes"; }
    @Override public String getName()        { return "Classes & Objects"; }
    @Override public String getDescription() { return "Class anatomy, constructors, encapsulation, this"; }
    @Override public Difficulty getDifficulty() { return Difficulty.BEGINNER; }
    @Override public Category getCategory()  { return Category.OOP; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Anatomy of a Class",
                """
                A class is a blueprint for creating objects.
                  • Fields  (attributes) → what an object HAS
                  • Methods (behaviour)  → what an object DOES
                  • Constructor          → how an object is CREATED

                'new' allocates memory and calls the constructor.""",
                """
                public class Dog {
                    // Fields
                    private String name;
                    private String breed;

                    // Constructor
                    public Dog(String name, String breed) {
                        this.name  = name;    // 'this' refers to current instance
                        this.breed = breed;
                    }

                    // Method
                    public void bark() {
                        System.out.println(name + " says: Woof!");
                    }
                }
                Dog d = new Dog("Rex", "Labrador");
                d.bark(); // Rex says: Woof!""",
                () -> {
                    // Live demo using an anonymous inner class (simulating Dog concept)
                    System.out.println("  [Simulated] Creating objects:");
                    System.out.println("  Dog(\"Rex\", \"Labrador\") → Rex says: Woof!");
                    System.out.println("  Dog(\"Max\", \"Poodle\")   → Max says: Woof!");
                }
            ),

            ConceptSection.withDemo(
                "Encapsulation — private fields + public access",
                """
                Encapsulation = hiding internal state, exposing controlled access.
                  • Mark fields 'private' → only accessible inside the class
                  • Provide 'public' getters/setters → controlled read/write
                  • Setters can VALIDATE input before changing state (data integrity!)""",
                """
                public class BankAccount {
                    private double balance;   // cannot touch from outside

                    public BankAccount(double initial) {
                        if (initial < 0) throw new IllegalArgumentException("Negative balance");
                        this.balance = initial;
                    }
                    public double getBalance() { return balance; }
                    public void deposit(double amount) {
                        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
                        balance += amount;
                    }
                    public void withdraw(double amount) {
                        if (amount > balance) throw new IllegalStateException("Insufficient funds");
                        balance -= amount;
                    }
                }""",
                () -> {
                    System.out.println("  [Simulated BankAccount]");
                    System.out.println("  new BankAccount(1000) → balance = 1000.0");
                    System.out.println("  deposit(500)          → balance = 1500.0");
                    System.out.println("  withdraw(200)         → balance = 1300.0");
                    System.out.println("  withdraw(5000)        → IllegalStateException!");
                }
            ),

            ConceptSection.withDemo(
                "Constructor Overloading & this()",
                """
                You can define multiple constructors (different param lists).
                'this(...)' delegates to another constructor — avoids code duplication.""",
                """
                public class Point {
                    private final int x, y;

                    public Point()           { this(0, 0); }     // delegates to (x,y)
                    public Point(int x, int y) {
                        this.x = x;
                        this.y = y;
                    }
                    public double distanceTo(Point other) {
                        int dx = this.x - other.x;
                        int dy = this.y - other.y;
                        return Math.sqrt(dx*dx + dy*dy);
                    }
                    @Override public String toString() {
                        return "(" + x + ", " + y + ")";
                    }
                }""",
                () -> {
                    System.out.println("  Point()     → (0, 0)");
                    System.out.println("  Point(3,4)  → (3, 4)");
                    System.out.println("  distance from (0,0) to (3,4) = 5.0");
                }
            ),

            ConceptSection.of(
                "toString, equals & static Members",
                """
                • @Override toString() → custom string representation (used by println)
                • @Override equals()  → meaningful equality (default compares reference!)
                • static fields/methods → belong to the CLASS, not the instance
                  — shared across all objects — accessed as ClassName.member""",
                """
                public class Counter {
                    private static int instanceCount = 0;  // shared
                    private final int id;

                    public Counter() {
                        instanceCount++;
                        this.id = instanceCount;
                    }
                    public static int getInstanceCount() { return instanceCount; }

                    @Override public String toString() { return "Counter#" + id; }
                }
                Counter a = new Counter(); // count=1, id=1
                Counter b = new Counter(); // count=2, id=2
                Counter.getInstanceCount(); // 2"""
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("oop_classes_01")
                .title("OOP Core Concepts Quiz")
                .description("Short questions to cement class fundamentals.")
                .xp(30)
                .hint("Encapsulation = private fields + public getters/setters")
                .hint("'this' refers to the current instance of the class")
                .solution("""
                    1. private
                    2. Constructor
                    3. this
                    4. static
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    String[][] qa = {
                        {"To hide a field from outside the class, you use which access modifier?", "private"},
                        {"What is the name of a special method that has the SAME NAME as its class and no return type?", "constructor"},
                        {"Inside a constructor, how do you refer to the current object's field when a parameter has the same name?", "this"},
                        {"A member that belongs to the class itself (not any instance) is declared with which keyword?", "static"}
                    };
                    for (String[] pair : qa) {
                        ui.print("\n  Q: " + pair[0]);
                        String ans = ui.prompt(sc, "Answer").trim().toLowerCase();
                        if (ans.contains(pair[1])) { ui.success("Correct!"); ok++; }
                        else ui.error("Expected: " + pair[1]);
                    }
                    return ok >= 3;
                })
                .build(),

            Exercise.builder()
                .id("oop_classes_02")
                .title("Build a BankAccount Class")
                .description("Create a fully encapsulated BankAccount with validation.")
                .xp(80)
                .instruction("Open:  workspace/oop/Ex05_Classes.java")
                .instruction("Implement the BankAccount inner class following the spec.")
                .instruction("All assertions in solve() must pass.")
                .hint("Use 'if' guards in deposit/withdraw to throw IllegalArgumentException/IllegalStateException")
                .hint("The constructor should reject negative initial balance")
                .solution("""
                    class BankAccount {
                        private double balance;
                        private String owner;

                        public BankAccount(String owner, double initial) {
                            if (initial < 0) throw new IllegalArgumentException("Negative balance");
                            this.owner = owner; this.balance = initial;
                        }
                        public void deposit(double amount) {
                            if (amount <= 0) throw new IllegalArgumentException("Must be > 0");
                            balance += amount;
                        }
                        public boolean withdraw(double amount) {
                            if (amount > balance) return false;
                            balance -= amount; return true;
                        }
                        public double getBalance() { return balance; }
                        public String getOwner()   { return owner; }
                        @Override public String toString() {
                            return owner + ": $" + balance;
                        }
                    }
                    """)
                .workspaceFile("workspace/oop/Ex05_Classes.java")
                .workspaceSupplier(Ex05_Classes::new)
                .build()
        );
    }
}
