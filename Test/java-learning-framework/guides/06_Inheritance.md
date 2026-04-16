# 🧬 Topic 6: Inheritance

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/oop/Ex06_Inheritance.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Create class hierarchies with `extends`
- Override methods from parent classes
- Use `super` to access parent functionality
- Understand constructor chaining
- Know when to use inheritance vs composition

---

## 📚 What is Inheritance?

**Inheritance** = A class (child) inherits fields and methods from another class (parent).

```java
// Parent (superclass)
class Animal {
    String name;
    void eat() {
        System.out.println(name + " is eating");
    }
}

// Child (subclass)
class Dog extends Animal {
    void bark() {
        System.out.println(name + " says Woof!");
    }
}

// Usage
Dog myDog = new Dog();
myDog.name = "Buddy";  // Inherited field
myDog.eat();           // Inherited method
myDog.bark();          // Own method
```

---

## 🔗 The `extends` Keyword

```java
class Parent {
    // parent stuff
}

class Child extends Parent {
    // child stuff + everything from parent
}
```

**Rules:**
- A class can only extend ONE class (no multiple inheritance)
- If no `extends`, the class implicitly extends `Object`

---

## 🔄 Method Overriding

**Override** = Replace parent's method with your own version.

```java
class Animal {
    void makeSound() {
        System.out.println("Some sound");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Woof");
    }
}

Animal a = new Cat();
a.makeSound();  // Output: Meow
```

### `@Override` annotation:

```java
@Override  // Always use this!
void makeSound() {
    // ...
}
```

Benefits:
- Compiler checks if you're actually overriding something
- Catches typos: `makeSOund()` → compile error
- Makes intent clear

---

## 📞 The `super` Keyword

`super` = "my parent"

### Call parent method:

```java
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    @Override
    void eat() {
        super.eat();  // Call parent's eat()
        System.out.println("Dog eats kibble");
    }
}

Dog d = new Dog();
d.eat();
// Output:
// Animal is eating
// Dog eats kibble
```

### Call parent constructor:

```java
class Vehicle {
    String brand;
    
    Vehicle(String brand) {
        this.brand = brand;
    }
}

class Car extends Vehicle {
    int doors;
    
    Car(String brand, int doors) {
        super(brand);       // MUST be first line!
        this.doors = doors;
    }
}

Car c = new Car("Toyota", 4);
```

**Rule:** `super()` must be the first statement in child constructor.

---

## 🏗️ Constructor Chaining

Constructors call up the chain automatically:

```java
class Grandparent {
    Grandparent() {
        System.out.println("Grandparent constructor");
    }
}

class Parent extends Grandparent {
    Parent() {
        // Implicit: super();
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        // Implicit: super();
        System.out.println("Child constructor");
    }
}

new Child();
// Output:
// Grandparent constructor
// Parent constructor
// Child constructor
```

---

## 🔒 The `final` Keyword

### Final class (cannot be extended):

```java
final class Security {
    // No one can inherit this
}

// ERROR: Cannot extend final class
class HackedSecurity extends Security { }
```

### Final method (cannot be overridden):

```java
class Account {
    final double getInterestRate() {
        return 0.05;  // Locked behavior
    }
}

class SavingsAccount extends Account {
    // ERROR: Cannot override final method
    double getInterestRate() {
        return 0.10;
    }
}
```

---

## 📊 The `instanceof` Operator

Check object type at runtime:

```java
Animal a = new Dog();

if (a instanceof Dog) {
    Dog d = (Dog) a;
    d.bark();
}

// Java 16+ pattern matching:
if (a instanceof Dog d) {
    d.bark();  // 'd' is already cast
}
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use @Override annotation
@Override
public String toString() {
    return "MyClass";
}

// Call super() explicitly when parent has no default constructor
class Child extends Parent {
    Child(String name) {
        super(name);  // Explicit
    }
}

// Use inheritance for "is-a" relationships
class Dog extends Animal { }     // Dog IS AN Animal ✓
class Manager extends Employee { }  // Manager IS AN Employee ✓

// Favor composition when inheritance doesn't fit
class Car {
    private Engine engine;  // Car HAS AN Engine
}
```

### ❌ DON'T:

```java
// Don't extend just for code reuse (use composition)
class ArrayList {
    void add(Object o) { }
}
class Stack extends ArrayList {  // Bad! Stack is not a list
    void push(Object o) { add(o); }
}

// Don't override and completely change behavior
class Bird {
    void fly() { /* flying logic */ }
}
class Penguin extends Bird {
    @Override
    void fly() {
        throw new UnsupportedOperationException();  // Surprising!
    }
}

// Don't forget super() when parent needs arguments
class Child extends Parent {
    Child() {
        // ERROR if Parent has no no-arg constructor
    }
}
```

---

## 🆚 Inheritance vs Composition

| Use Inheritance When | Use Composition When |
|---------------------|---------------------|
| True "is-a" relationship | "Has-a" relationship |
| You need polymorphism | You need flexibility |
| Behavior is shared | You want to avoid tight coupling |

### Example: Composition

```java
// Instead of: class Car extends Engine (wrong!)

class Engine {
    void start() { System.out.println("Vroom"); }
}

class Car {
    private Engine engine;  // Car HAS an engine
    
    Car() {
        this.engine = new Engine();
    }
    
    void startCar() {
        engine.start();
    }
}
```

---

## 🔧 Protected Access

`protected` = visible to subclasses (even in different packages)

```java
class Animal {
    protected String name;  // Subclasses can access
    
    protected void sleep() {
        System.out.println(name + " is sleeping");
    }
}

class Cat extends Animal {
    void nap() {
        name = "Whiskers";  // Can access protected field
        sleep();            // Can call protected method
    }
}
```

---

## ✏️ Exercise Instructions

Open `workspace/oop/Ex06_Inheritance.java` and complete the TODOs:

1. **Create a `Shape` base class** with:
   - Field: `name`
   - Constructor: accepts name
   - Method: `getArea()` returns 0.0 (placeholder)
   - Method: `describe()` prints shape name and area

2. **Create `Rectangle` extending `Shape`** with:
   - Fields: `width`, `height`
   - Constructor: accepts name, width, height
   - Override: `getArea()` → width × height

3. **Create `Circle` extending `Shape`** with:
   - Field: `radius`
   - Constructor: accepts name, radius
   - Override: `getArea()` → π × r²

4. **In main()**: Create instances and call `describe()` for each

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.oop;

public class Ex06_Inheritance {
    
    public static void main(String[] args) {
        Shape generic = new Shape("Generic Shape");
        Rectangle rect = new Rectangle("My Rectangle", 10, 5);
        Circle circle = new Circle("My Circle", 7);
        
        generic.describe();
        rect.describe();
        circle.describe();
        
        // Polymorphism demo
        Shape[] shapes = {generic, rect, circle};
        System.out.println("\n=== All Shapes ===");
        for (Shape s : shapes) {
            s.describe();
        }
    }
}

class Shape {
    protected String name;
    
    public Shape(String name) {
        this.name = name;
    }
    
    public double getArea() {
        return 0.0;
    }
    
    public void describe() {
        System.out.printf("%s has area: %.2f%n", name, getArea());
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(String name, double width, double height) {
        super(name);  // Call Shape constructor
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
```

**Output:**
```
Generic Shape has area: 0.00
My Rectangle has area: 50.00
My Circle has area: 153.94

=== All Shapes ===
Generic Shape has area: 0.00
My Rectangle has area: 50.00
My Circle has area: 153.94
```

</details>

---

## 🎯 Key Takeaways

1. **`extends`** creates parent-child relationship
2. **`@Override`** = always use when overriding methods
3. **`super`** calls parent methods/constructor
4. **`super()` must be first line** in child constructor
5. **"Is-a" = inheritance, "Has-a" = composition**
6. **Don't overuse inheritance** — composition is often better

---

**Next:** [07_Interfaces.md](07_Interfaces.md) — Define contracts for classes
