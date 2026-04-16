package com.learnjava.workspace.oop;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Inheritance                       ║
 * ║  Topic: OOP  |  Difficulty: Intermediate                ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Build a Shape hierarchy: abstract Shape → Circle, Rectangle, Triangle
 */
public class Ex06_Inheritance extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex06_Inheritance().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Implement abstract base class Shape
    //
    //   Fields:     protected String color
    //   Constructor: Shape(String color)
    //   Methods:
    //     - abstract double area()
    //     - abstract double perimeter()
    //     - String getColor()
    //     - @Override String toString()
    //       → "Circle[color=red, area=78.54, perimeter=31.42]"
    //       → Use String.format("%.2f", area()) for formatting
    // ═══════════════════════════════════════════════════════════════
    static abstract class Shape {
        // TODO: implement
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Implement Circle extends Shape
    //
    //   Field:  double radius
    //   Constructor: Circle(String color, double radius)
    //   area()     → Math.PI * radius * radius
    //   perimeter()→ 2 * Math.PI * radius
    // ═══════════════════════════════════════════════════════════════
    static class Circle extends Shape {
        // TODO: implement
        Circle(String color, double radius) { super(color); /* TODO */ }
        @Override public double area()      { return 0; /* TODO */ }
        @Override public double perimeter() { return 0; /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: Implement Rectangle extends Shape
    //
    //   Fields: double width, height
    //   Constructor: Rectangle(String color, double width, double height)
    //   area()     → width * height
    //   perimeter()→ 2 * (width + height)
    // ═══════════════════════════════════════════════════════════════
    static class Rectangle extends Shape {
        // TODO: implement
        Rectangle(String color, double width, double height) { super(color); /* TODO */ }
        @Override public double area()      { return 0; /* TODO */ }
        @Override public double perimeter() { return 0; /* TODO */ }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: Implement Triangle extends Shape
    //
    //   Fields: double a, b, c  (three sides)
    //   Constructor: Triangle(String color, double a, double b, double c)
    //   area()     → Heron's formula: √(s(s-a)(s-b)(s-c)) where s=(a+b+c)/2
    //   perimeter()→ a + b + c
    // ═══════════════════════════════════════════════════════════════
    static class Triangle extends Shape {
        // TODO: implement
        Triangle(String color, double a, double b, double c) { super(color); /* TODO */ }
        @Override public double area()      { return 0; /* TODO */ }
        @Override public double perimeter() { return 0; /* TODO */ }
    }

    @Override
    public void solve() {
        section("Circle");
        Circle c = new Circle("red", 5.0);
        assertEquals("red", c.getColor(),            "circle color = red");
        assertEquals(Math.PI * 25, c.area(), 0.01,   "circle area = π×r²  = 78.54");
        assertEquals(2 * Math.PI * 5, c.perimeter(), 0.01, "circle perimeter = 2πr = 31.42");
        assertNotNull(c.toString(),                   "toString not null");
        assertContains(c.toString(), "red",           "toString contains color");

        section("Rectangle");
        Rectangle r = new Rectangle("blue", 4.0, 6.0);
        assertEquals("blue", r.getColor(),           "rectangle color = blue");
        assertEquals(24.0, r.area(), 0.01,           "rectangle area = 4×6 = 24");
        assertEquals(20.0, r.perimeter(), 0.01,      "rectangle perimeter = 2×(4+6) = 20");

        section("Triangle (3-4-5 right triangle)");
        Triangle t = new Triangle("green", 3.0, 4.0, 5.0);
        assertEquals("green", t.getColor(),          "triangle color = green");
        assertEquals(6.0, t.area(), 0.01,            "3-4-5 triangle area = 6.0 (Heron's)");
        assertEquals(12.0, t.perimeter(), 0.01,      "3-4-5 triangle perimeter = 12");

        section("Polymorphism — process all shapes uniformly");
        Shape[] shapes = { c, r, t };
        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
            print(s.toString());
        }
        print("Total area = " + String.format("%.2f", totalArea));
        assertTrue(totalArea > 0, "total area should be positive");
    }
}
