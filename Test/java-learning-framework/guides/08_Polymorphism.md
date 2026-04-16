# 🎭 Topic 8: Polymorphism

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/oop/Ex08_Polymorphism.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Understand compile-time vs runtime polymorphism
- Use method overloading and overriding
- Work with parent references to child objects
- Apply casting safely
- Design flexible systems using polymorphism

---

## 📚 What is Polymorphism?

**Polymorphism** = "many forms" — same method, different behavior depending on the object.

```java
Animal[] animals = {new Dog(), new Cat(), new Bird()};

for (Animal a : animals) {
    a.speak();  // Each animal speaks differently!
}
// Output:
// Woof!
// Meow!
// Tweet!
```

---

## 🔄 Two Types of Polymorphism

### 1. Compile-Time (Static) — Method Overloading

Same method name, different parameters. Decision made at **compile time**.

```java
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    
    double add(double a, double b) {
        return a + b;
    }
    
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

Calculator calc = new Calculator();
calc.add(1, 2);        // Calls int version
calc.add(1.5, 2.5);    // Calls double version
calc.add(1, 2, 3);     // Calls 3-param version
```

### 2. Runtime (Dynamic) — Method Overriding

Same method signature, different implementations. Decision made at **runtime** based on actual object type.

```java
class Animal {
    void speak() {
        System.out.println("...");
    }
}

class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    void speak() {
        System.out.println("Meow!");
    }
}

Animal a = new Dog();  // Runtime type is Dog
a.speak();             // Output: Woof!

a = new Cat();         // Now runtime type is Cat
a.speak();             // Output: Meow!
```

---

## 📦 Parent Reference, Child Object

A parent type can hold a child object:

```java
Animal myPet = new Dog();  // ✓ Valid
//  ↑ compile-time type    ↑ runtime type

// Can call Animal methods
myPet.speak();     // Works — defined in Animal

// Cannot call Dog-specific methods
// myPet.fetch();  // Error! Animal doesn't have fetch()
```

**The variable type determines what you CAN call.**  
**The object type determines what actually RUNS.**

---

## 🎪 Polymorphism in Action

### Processing different objects uniformly:

```java
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double radius;
    Circle(double r) { radius = r; }
    
    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double width, height;
    Rectangle(double w, double h) { width = w; height = h; }
    
    @Override
    double area() {
        return width * height;
    }
}

// Process any shape the same way:
void printArea(Shape s) {
    System.out.println("Area: " + s.area());
}

printArea(new Circle(5));       // Circle's area()
printArea(new Rectangle(4, 6)); // Rectangle's area()
```

---

## 🔀 Casting

### Upcasting (automatic):

Child → Parent (always safe)

```java
Dog dog = new Dog();
Animal animal = dog;  // Automatic upcast
```

### Downcasting (manual):

Parent → Child (can fail at runtime!)

```java
Animal animal = new Dog();

// Must cast explicitly
Dog dog = (Dog) animal;  // OK — it really is a Dog

Animal cat = new Cat();
// Dog dog2 = (Dog) cat;  // ClassCastException! Cat is not Dog
```

### Safe casting with `instanceof`:

```java
if (animal instanceof Dog) {
    Dog dog = (Dog) animal;
    dog.fetch();
}

// Java 16+ pattern matching:
if (animal instanceof Dog dog) {
    dog.fetch();  // Cast done automatically!
}
```

---

## 🏗️ Real-World Pattern: Strategy

Polymorphism enables swappable algorithms:

```java
interface SortStrategy {
    void sort(int[] data);
}

class QuickSort implements SortStrategy {
    @Override
    public void sort(int[] data) {
        System.out.println("Quick sorting...");
        // Quick sort logic
    }
}

class MergeSort implements SortStrategy {
    @Override
    public void sort(int[] data) {
        System.out.println("Merge sorting...");
        // Merge sort logic
    }
}

class DataProcessor {
    private SortStrategy strategy;
    
    void setStrategy(SortStrategy s) {
        this.strategy = s;
    }
    
    void process(int[] data) {
        strategy.sort(data);  // Which sort? Depends on strategy!
    }
}

DataProcessor dp = new DataProcessor();
dp.setStrategy(new QuickSort());
dp.process(data);  // Uses quick sort

dp.setStrategy(new MergeSort());
dp.process(data);  // Now uses merge sort
```

---

## 📋 Method Resolution

Java decides which method to call:

| Aspect | Resolved At | Example |
|--------|-------------|---------|
| Overloaded method | Compile time | Based on parameter types |
| Overridden method | Runtime | Based on actual object |
| Static method | Compile time | Based on reference type |

```java
class Parent {
    void instance() { System.out.println("Parent instance"); }
    static void stat() { System.out.println("Parent static"); }
}

class Child extends Parent {
    @Override
    void instance() { System.out.println("Child instance"); }
    static void stat() { System.out.println("Child static"); }
}

Parent p = new Child();
p.instance();  // "Child instance" — runtime polymorphism
p.stat();      // "Parent static" — static, no polymorphism!
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use parent type for flexibility
List<String> items = new ArrayList<>();  // Can swap to LinkedList

// Use polymorphism to eliminate if-else chains
// Instead of:
if (animal instanceof Dog) { ((Dog) animal).bark(); }
else if (animal instanceof Cat) { ((Cat) animal).meow(); }

// Do this:
animal.speak();  // Each type knows what to do

// Check before casting
if (x instanceof SpecificType t) {
    t.specificMethod();
}
```

### ❌ DON'T:

```java
// Don't cast without checking
Dog d = (Dog) animal;  // Dangerous! May throw ClassCastException

// Don't rely on static methods for polymorphism
Parent.staticMethod();  // Always calls Parent's version

// Don't override static methods expecting polymorphism
class Child extends Parent {
    static void method() { }  // This hides, not overrides!
}

// Don't create deep inheritance just for polymorphism
// Use interfaces instead
```

---

## 🔗 Polymorphism with Interfaces

Interfaces enable the cleanest polymorphism:

```java
interface Drawable {
    void draw();
}

class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing circle ○");
    }
}

class Square implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing square □");
    }
}

class Line implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing line —");
    }
}

// Works with ANY Drawable:
void render(List<Drawable> shapes) {
    for (Drawable d : shapes) {
        d.draw();
    }
}

List<Drawable> canvas = List.of(new Circle(), new Square(), new Line());
render(canvas);
```

---

## ✏️ Exercise Instructions

Open `workspace/oop/Ex08_Polymorphism.java` and complete the TODOs:

1. **Create abstract class `Employee`** with:
   - Fields: `name`, `baseSalary`
   - Abstract method: `double calculateSalary()`
   - Concrete method: `void displayInfo()` → prints name and calculated salary

2. **Create `Manager` extending `Employee`** with:
   - Field: `bonus`
   - `calculateSalary()` = baseSalary + bonus

3. **Create `Developer` extending `Employee`** with:
   - Field: `overtimeHours`
   - `calculateSalary()` = baseSalary + (overtimeHours × 50)

4. **Create `Intern` extending `Employee`** with:
   - `calculateSalary()` = baseSalary × 0.5

5. **In main()**:
   - Create one of each
   - Store in `Employee[]` array
   - Loop and call `displayInfo()` on each

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.oop;

public class Ex08_Polymorphism {
    
    public static void main(String[] args) {
        Employee[] team = {
            new Manager("Alice", 5000, 2000),
            new Developer("Bob", 4000, 20),
            new Intern("Charlie", 2000)
        };
        
        System.out.println("=== Team Salaries ===\n");
        
        for (Employee e : team) {
            e.displayInfo();
            System.out.println();
        }
        
        // Demonstrate instanceof and casting
        for (Employee e : team) {
            if (e instanceof Manager m) {
                System.out.println(m.getName() + " is a manager with bonus!");
            }
        }
    }
}

abstract class Employee {
    protected String name;
    protected double baseSalary;
    
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    
    public String getName() {
        return name;
    }
    
    public abstract double calculateSalary();
    
    public void displayInfo() {
        System.out.printf("%s (%s)%n", name, getClass().getSimpleName());
        System.out.printf("  Base: $%.2f%n", baseSalary);
        System.out.printf("  Total: $%.2f%n", calculateSalary());
    }
}

class Manager extends Employee {
    private double bonus;
    
    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Developer extends Employee {
    private int overtimeHours;
    private static final double OVERTIME_RATE = 50.0;
    
    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + (overtimeHours * OVERTIME_RATE);
    }
}

class Intern extends Employee {
    
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary * 0.5;
    }
}
```

**Output:**
```
=== Team Salaries ===

Alice (Manager)
  Base: $5000.00
  Total: $7000.00

Bob (Developer)
  Base: $4000.00
  Total: $5000.00

Charlie (Intern)
  Base: $2000.00
  Total: $1000.00

Alice is a manager with bonus!
```

</details>

---

## 🎯 Key Takeaways

1. **Polymorphism = same method, different behavior**
2. **Compile-time** = method overloading (parameters differ)
3. **Runtime** = method overriding (objects differ)
4. **Parent reference can hold child** — but can only call parent's methods
5. **Use `instanceof`** before downcasting
6. **Polymorphism eliminates if-else chains** — let objects decide

---

**Next:** [09_Collections.md](09_Collections.md) — Work with groups of objects
