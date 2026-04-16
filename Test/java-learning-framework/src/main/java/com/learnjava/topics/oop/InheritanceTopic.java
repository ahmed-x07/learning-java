package com.learnjava.topics.oop;

import com.learnjava.core.*;
import com.learnjava.workspace.oop.Ex06_Inheritance;

import java.util.List;

/**
 * Topic 6 — Inheritance
 *
 * <p>Covers: extends, super, method overriding, final class/method,
 * Object class, instanceof, protected, abstract classes.
 */
public final class InheritanceTopic extends AbstractTopic {

    @Override public String getId()          { return "oop_inheritance"; }
    @Override public String getName()        { return "Inheritance"; }
    @Override public String getDescription() { return "extends, super, method overriding, abstract classes"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.OOP; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "extends — Inheriting a Class",
                """
                A subclass inherits all NON-PRIVATE fields and methods of its superclass.
                • Use 'extends' to declare the parent-child relationship
                • A subclass IS-A its parent (substitution principle)
                • Java supports single inheritance (one direct parent only)""",
                """
                class Animal {
                    protected String name;
                    public Animal(String name) { this.name = name; }
                    public void eat()  { System.out.println(name + " is eating"); }
                    public String toString() { return "Animal(" + name + ")"; }
                }
                class Dog extends Animal {
                    private String breed;
                    public Dog(String name, String breed) {
                        super(name);             // call parent constructor
                        this.breed = breed;
                    }
                    public void bark() { System.out.println(name + " barks!"); }
                }
                Dog d = new Dog("Rex", "Lab");
                d.eat();      // INHERITED from Animal
                d.bark();     // Dog's own method""",
                () -> {
                    System.out.println("  Dog inherits eat() from Animal:");
                    System.out.println("  d.eat()  → Rex is eating");
                    System.out.println("  d.bark() → Rex barks!");
                }
            ),

            ConceptSection.withDemo(
                "Method Overriding + @Override",
                """
                Override a superclass method to provide a SPECIALISED implementation.
                • Same signature as parent
                • @Override annotation = compile-time safety (catches typos)
                • super.method() calls the parent's version from within the override""",
                """
                class Animal {
                    public String speak() { return "..."; }
                }
                class Cat extends Animal {
                    @Override
                    public String speak() { return "Meow!"; }
                }
                class Dog extends Animal {
                    @Override
                    public String speak() { return "Woof!"; }
                }
                Animal a = new Cat();
                System.out.println(a.speak()); // "Meow!" ← runtime polymorphism""",
                () -> {
                    System.out.println("  Cat.speak() → Meow!");
                    System.out.println("  Dog.speak() → Woof!");
                    System.out.println("  Animal ref pointing to Cat → still calls Cat.speak()");
                }
            ),

            ConceptSection.of(
                "Abstract Classes",
                """
                An abstract class:
                  • Cannot be instantiated (no 'new AbstractClass()')
                  • May have abstract methods — subclasses MUST implement them
                  • May also have concrete (implemented) methods → shared logic
                  • Use when you want to share code AND enforce a contract""",
                """
                abstract class Shape {
                    protected String color;
                    public Shape(String color) { this.color = color; }

                    // Abstract — each shape knows its own area
                    public abstract double area();

                    // Concrete — shared across all shapes
                    public void describe() {
                        System.out.println(color + " shape, area=" + area());
                    }
                }
                class Circle extends Shape {
                    private double radius;
                    public Circle(String color, double radius) {
                        super(color); this.radius = radius;
                    }
                    @Override public double area() { return Math.PI * radius * radius; }
                }"""
            ),

            ConceptSection.withDemo(
                "instanceof & Casting Down",
                """
                instanceof checks if an object is of a particular type at runtime.
                Pattern matching (Java 16+) combines the test + cast in one step.""",
                """
                Animal a = new Dog("Rex", "Lab");

                // Classic
                if (a instanceof Dog) {
                    Dog d = (Dog) a;
                    d.bark();
                }
                // Pattern matching (Java 16+)
                if (a instanceof Dog d) {
                    d.bark(); // 'd' is already cast
                }""",
                () -> {
                    System.out.println("  Animal ref to Dog:");
                    System.out.println("  instanceof Dog → true");
                    System.out.println("  instanceof Cat → false");
                    System.out.println("  Pattern matching eliminates explicit (Dog) cast.");
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("oop_inheritance_01")
                .title("Inheritance Chain Quiz")
                .description("Trace method calls through an inheritance hierarchy.")
                .xp(30)
                .hint("When a method is overridden, the CHILD's version is always called.")
                .hint("super.method() calls the PARENT's version explicitly.")
                .solution("""
                    Q1: "Woof!" — Dog overrides speak(), so Dog's version runs
                    Q2: "I am an Animal named Rex. I am a Dog." — super.introduce() is called
                    Q3: false — cannot instantiate abstract class
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Given:");
                    ui.codeBlock("""
                        class Animal { public String speak() { return "..."; } }
                        class Dog extends Animal {
                            @Override public String speak() { return "Woof!"; }
                        }
                        Animal a = new Dog();
                        System.out.println(a.speak());""");
                    ui.print("  Q1: What prints?");
                    String a1 = ui.prompt(sc, "Answer").trim();
                    if (a1.equalsIgnoreCase("Woof!") || a1.equals("\"Woof!\"")) {
                        ui.success("Correct! Runtime polymorphism — Dog's version runs."); ok++;
                    } else ui.error("Expected: Woof!  — the runtime type is Dog, not Animal.");

                    ui.print("\n  Q2: Can you call 'new Shape()' where Shape is abstract?");
                    ui.print("      Answer yes/no:");
                    String a2 = ui.prompt(sc, "Answer").trim().toLowerCase();
                    if (a2.equals("no")) { ui.success("Correct! abstract classes cannot be instantiated."); ok++; }
                    else ui.error("No — abstract classes cannot be instantiated directly.");

                    return ok >= 1;
                })
                .build(),

            Exercise.builder()
                .id("oop_inheritance_02")
                .title("Shape Hierarchy with abstract area()")
                .description("Build Circle, Rectangle, Triangle extending an abstract Shape.")
                .xp(90)
                .instruction("Open:  workspace/oop/Ex06_Inheritance.java")
                .instruction("Implement abstract Shape + Circle + Rectangle + Triangle subclasses.")
                .instruction("Each must override area() and toString() correctly.")
                .hint("Circle area = π × r²  (use Math.PI)")
                .hint("Rectangle area = width × height")
                .hint("Triangle area = 0.5 × base × height")
                .solution("""
                    abstract class Shape {
                        protected String color;
                        public Shape(String color) { this.color = color; }
                        public abstract double area();
                        @Override public String toString() {
                            return getClass().getSimpleName() + "[color=" + color
                                   + ", area=" + String.format("%.2f", area()) + "]";
                        }
                    }
                    class Circle extends Shape {
                        private double r;
                        public Circle(String c, double r) { super(c); this.r = r; }
                        @Override public double area() { return Math.PI * r * r; }
                    }
                    """)
                .workspaceFile("workspace/oop/Ex06_Inheritance.java")
                .workspaceSupplier(Ex06_Inheritance::new)
                .build()
        );
    }
}
