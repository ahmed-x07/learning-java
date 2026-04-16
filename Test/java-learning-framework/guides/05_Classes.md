# 🏛️ Topic 5: Classes & Objects

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/oop/Ex05_Classes.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Create classes with fields and methods
- Understand the difference between class and object
- Use constructors to initialize objects
- Apply encapsulation with access modifiers
- Work with getters and setters

---

## 📚 Class vs Object

**Class** = Blueprint (template, recipe)  
**Object** = Instance (actual thing built from blueprint)

```java
// Class = blueprint for a Car
class Car {
    String brand;
    int speed;
}

// Objects = actual cars
Car myCar = new Car();
Car yourCar = new Car();
```

Analogy:
- Class `Cookie` = cookie cutter shape
- Objects = actual cookies made from the cutter

---

## 🏗️ Creating a Class

```java
public class Person {
    // Fields (attributes)
    String name;
    int age;
    
    // Methods (behavior)
    void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age);
    }
}
```

---

## 🆕 Creating Objects

```java
// 1. Declare and create
Person p1 = new Person();

// 2. Set fields
p1.name = "Alice";
p1.age = 30;

// 3. Call methods
p1.introduce();  // Output: Hi, I'm Alice and I'm 30
```

---

## 🔨 Constructors

A **constructor** is called when `new` creates an object. It initializes the object.

### Default constructor:

```java
public class Product {
    String name;
    double price;
    
    // Default constructor (no parameters)
    public Product() {
        name = "Unknown";
        price = 0.0;
    }
}

Product p = new Product();  // name="Unknown", price=0.0
```

### Parameterized constructor:

```java
public class Product {
    String name;
    double price;
    
    // Constructor with parameters
    public Product(String name, double price) {
        this.name = name;    // 'this' refers to the object's field
        this.price = price;
    }
}

Product laptop = new Product("MacBook", 1999.00);
```

### Multiple constructors (overloading):

```java
public class Book {
    String title;
    String author;
    int pages;
    
    // Minimal constructor
    public Book(String title) {
        this.title = title;
        this.author = "Unknown";
        this.pages = 0;
    }
    
    // Full constructor
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
}

Book b1 = new Book("Java Guide");
Book b2 = new Book("Clean Code", "Robert Martin", 464);
```

---

## 🔒 Encapsulation

**Encapsulation** = Hide internal details, expose only what's needed.

### Access Modifiers:

| Modifier | Same Class | Same Package | Subclass | Everywhere |
|----------|------------|--------------|----------|------------|
| `private` | ✅ | ❌ | ❌ | ❌ |
| (default) | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

### Example:

```java
public class BankAccount {
    private double balance;  // Hidden!
    
    public BankAccount(double initial) {
        this.balance = initial;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

// Usage:
BankAccount acc = new BankAccount(1000);
acc.deposit(500);
// acc.balance = -999;  // Compile error! balance is private
```

---

## 🔓 Getters and Setters

Controlled access to private fields:

```java
public class Employee {
    private String name;
    private int age;
    private double salary;
    
    // Getter
    public String getName() {
        return name;
    }
    
    // Setter with validation
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }
    
    // Getter
    public int getAge() {
        return age;
    }
    
    // Setter with validation
    public void setAge(int age) {
        if (age >= 18 && age <= 100) {
            this.age = age;
        }
    }
    
    // Read-only (getter only)
    public double getSalary() {
        return salary;
    }
}
```

---

## 📦 The `this` Keyword

`this` = "the current object"

### Common uses:

```java
public class Rectangle {
    private int width;
    private int height;
    
    // 1. Distinguish field from parameter
    public Rectangle(int width, int height) {
        this.width = width;   // this.width = field, width = parameter
        this.height = height;
    }
    
    // 2. Call another constructor
    public Rectangle(int size) {
        this(size, size);  // Calls the 2-parameter constructor
    }
    
    // 3. Return current object (for chaining)
    public Rectangle setWidth(int width) {
        this.width = width;
        return this;
    }
    
    public Rectangle setHeight(int height) {
        this.height = height;
        return this;
    }
}

// Method chaining:
Rectangle r = new Rectangle(10, 20)
    .setWidth(15)
    .setHeight(25);
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Make fields private
private String name;
private int age;

// Validate in setters
public void setAge(int age) {
    if (age >= 0) {
        this.age = age;
    }
}

// Use meaningful class names (nouns)
public class Customer { }
public class ShoppingCart { }
public class OrderItem { }

// Initialize in constructor
public User(String name) {
    this.name = Objects.requireNonNull(name);
}
```

### ❌ DON'T:

```java
// Don't expose internal mutable objects
public List<String> getItems() {
    return items;  // Dangerous! Caller can modify
}
// Better:
public List<String> getItems() {
    return Collections.unmodifiableList(items);
}

// Don't use public fields (except constants)
public String name;  // Bad
public final String NAME = "fixed";  // OK (constant)

// Don't do complex logic in constructors
public DataProcessor(String filename) {
    this.data = readFile(filename);    // Too much!
    this.processed = process(data);    // Keep simple
}
```

---

## 🔗 Object References

Objects are passed by reference (not copied):

```java
Person p1 = new Person("Alice");
Person p2 = p1;  // Same object!

p2.setName("Bob");
System.out.println(p1.getName());  // "Bob" (not "Alice"!)

// p1 and p2 point to the same Person
```

### Comparing objects:

```java
Person a = new Person("Alice");
Person b = new Person("Alice");

// == compares references
System.out.println(a == b);        // false (different objects)

// .equals() compares content (if overridden)
System.out.println(a.equals(b));   // depends on implementation
```

---

## ✏️ Exercise Instructions

Open `workspace/oop/Ex05_Classes.java` and complete the TODOs:

1. **Create a `Student` class** with private fields: `name`, `studentId`, `gpa`
2. **Add a constructor** that takes all three fields
3. **Add getters** for all fields
4. **Add a setter for `gpa`** with validation (0.0 - 4.0)
5. **Add an `isHonorRoll()` method** that returns true if GPA >= 3.5
6. **Add a `toString()` method** that returns a formatted string
7. **Create 2 Student objects in `main()`** and test all methods

### Expected output:

```
Student{name='Alice', id=12345, gpa=3.8}
Honor Roll: true
Setting invalid GPA -1.0... (should fail)
GPA is still: 3.8
```

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.oop;

public class Ex05_Classes {
    
    public static void main(String[] args) {
        // Create students
        Student alice = new Student("Alice", 12345, 3.8);
        Student bob = new Student("Bob", 67890, 2.9);
        
        // Test toString
        System.out.println(alice);
        System.out.println(bob);
        
        // Test honor roll
        System.out.println("Alice Honor Roll: " + alice.isHonorRoll());  // true
        System.out.println("Bob Honor Roll: " + bob.isHonorRoll());      // false
        
        // Test setter validation
        System.out.println("\nSetting invalid GPA -1.0...");
        alice.setGpa(-1.0);  // Should fail silently
        System.out.println("GPA is still: " + alice.getGpa());  // 3.8
        
        // Test valid setter
        alice.setGpa(4.0);
        System.out.println("New GPA: " + alice.getGpa());  // 4.0
    }
}

class Student {
    private String name;
    private int studentId;
    private double gpa;
    
    // Constructor
    public Student(String name, int studentId, double gpa) {
        this.name = name;
        this.studentId = studentId;
        setGpa(gpa);  // Use setter for validation
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    // Setter with validation
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }
    
    // Honor roll check
    public boolean isHonorRoll() {
        return gpa >= 3.5;
    }
    
    // toString
    @Override
    public String toString() {
        return String.format("Student{name='%s', id=%d, gpa=%.1f}", 
                           name, studentId, gpa);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Class = blueprint, Object = instance**
2. **Make fields `private`** — encapsulation protects data
3. **Use constructors** to initialize objects properly
4. **Validate in setters** — don't allow invalid state
5. **`this`** refers to the current object
6. **Objects are references** — assignment doesn't copy

---

**Next:** [06_Inheritance.md](06_Inheritance.md) — Extend and reuse classes
