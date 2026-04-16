# 📜 Topic 7: Interfaces

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/oop/Ex07_Interfaces.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Define and implement interfaces
- Understand abstract methods vs default methods
- Implement multiple interfaces
- Use interfaces for polymorphism
- Know when to use interface vs abstract class

---

## 📚 What is an Interface?

An **interface** is a contract — it says "any class that implements me must provide these methods."

```java
interface Drivable {
    void accelerate();
    void brake();
}

class Car implements Drivable {
    @Override
    public void accelerate() {
        System.out.println("Car speeds up");
    }
    
    @Override
    public void brake() {
        System.out.println("Car slows down");
    }
}
```

---

## 🏗️ Defining an Interface

```java
public interface InterfaceName {
    // Constants (implicitly public static final)
    int MAX_SPEED = 200;
    
    // Abstract methods (implicitly public abstract)
    void doSomething();
    int calculate(int x);
    
    // Default methods (Java 8+)
    default void helper() {
        System.out.println("Default implementation");
    }
    
    // Static methods (Java 8+)
    static void utility() {
        System.out.println("Utility method");
    }
}
```

---

## ✍️ Implementing an Interface

Use `implements` keyword:

```java
interface Printable {
    void print();
}

class Document implements Printable {
    @Override
    public void print() {
        System.out.println("Printing document...");
    }
}

class Photo implements Printable {
    @Override
    public void print() {
        System.out.println("Printing photo...");
    }
}
```

**Rule:** You MUST implement ALL abstract methods, or mark your class `abstract`.

---

## 🔗 Multiple Interfaces

Unlike classes, you can implement multiple interfaces:

```java
interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("Duck flies");
    }
    
    @Override
    public void swim() {
        System.out.println("Duck swims");
    }
}
```

---

## 🎭 Polymorphism with Interfaces

Use interface type for flexibility:

```java
interface Payment {
    void pay(double amount);
}

class CreditCard implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with credit card");
    }
}

class PayPal implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with PayPal");
    }
}

// Use interface type:
Payment p1 = new CreditCard();
Payment p2 = new PayPal();

p1.pay(100);  // Credit card
p2.pay(100);  // PayPal

// Even better — works with any Payment:
void checkout(Payment payment, double total) {
    payment.pay(total);
}
```

---

## 🔧 Default Methods (Java 8+)

Interfaces can provide method implementations:

```java
interface Logger {
    void log(String message);  // Abstract
    
    default void info(String msg) {
        log("INFO: " + msg);
    }
    
    default void error(String msg) {
        log("ERROR: " + msg);
    }
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println(message);
    }
    // info() and error() are inherited!
}

ConsoleLogger logger = new ConsoleLogger();
logger.info("Started");   // INFO: Started
logger.error("Crashed");  // ERROR: Crashed
```

**Why default methods?**
- Add new methods without breaking existing implementations
- Provide common functionality

---

## 📊 Static Methods in Interfaces

```java
interface MathOperations {
    static int add(int a, int b) {
        return a + b;
    }
    
    static int multiply(int a, int b) {
        return a * b;
    }
}

// Call on interface, not on implementing class:
int sum = MathOperations.add(5, 3);
```

---

## 🆚 Interface vs Abstract Class

| Feature | Interface | Abstract Class |
|---------|-----------|----------------|
| Multiple inheritance | ✅ Yes | ❌ No |
| Fields | Only constants | Any fields |
| Constructors | ❌ No | ✅ Yes |
| Access modifiers | Public only | Any |
| Method implementation | Default methods | Regular methods |

### When to use which:

**Use Interface when:**
- Defining a capability (`Comparable`, `Serializable`)
- Multiple inheritance needed
- Unrelated classes share behavior

**Use Abstract Class when:**
- Classes share code (not just contract)
- You need constructors
- You need non-public members

---

## 🔌 Functional Interfaces (Java 8+)

An interface with exactly ONE abstract method:

```java
@FunctionalInterface
interface Calculator {
    int compute(int a, int b);
}

// Can use lambda expression:
Calculator add = (a, b) -> a + b;
Calculator multiply = (a, b) -> a * b;

System.out.println(add.compute(5, 3));      // 8
System.out.println(multiply.compute(5, 3)); // 15
```

Common built-in functional interfaces:
- `Runnable` → `void run()`
- `Comparator<T>` → `int compare(T a, T b)`
- `Predicate<T>` → `boolean test(T t)`
- `Function<T,R>` → `R apply(T t)`

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use interfaces for "can-do" capabilities
interface Comparable<T> {
    int compareTo(T other);
}

// Program to interfaces, not implementations
List<String> items = new ArrayList<>();  // Good
// ArrayList<String> items = new ArrayList<>();  // Less flexible

// Keep interfaces small and focused (ISP)
interface Printable { void print(); }
interface Scannable { void scan(); }
// Better than one big interface

// Use @FunctionalInterface for lambdas
@FunctionalInterface
interface Validator {
    boolean isValid(String input);
}
```

### ❌ DON'T:

```java
// Don't create "fat" interfaces
interface DoEverything {
    void print();
    void save();
    void delete();
    void email();
    void backup();
    // Too many unrelated methods!
}

// Don't use interfaces for constants (use enum or class)
interface Constants {  // Bad
    int MAX = 100;
    int MIN = 0;
}

// Don't add too many default methods (becomes like a class)
interface NotReallyAnInterface {
    default void method1() { }
    default void method2() { }
    default void method3() { }
    // Just one abstract method... is this really an interface?
}
```

---

## 🔗 Interface Inheritance

Interfaces can extend other interfaces:

```java
interface Animal {
    void eat();
}

interface Pet extends Animal {
    void play();
}

class Dog implements Pet {
    @Override
    public void eat() {
        System.out.println("Dog eats");
    }
    
    @Override
    public void play() {
        System.out.println("Dog plays fetch");
    }
}
```

---

## ✏️ Exercise Instructions

Open `workspace/oop/Ex07_Interfaces.java` and complete the TODOs:

1. **Create `Playable` interface** with:
   - `void play()`
   - `void pause()`
   - `void stop()`
   - Default method: `void restart()` → calls `stop()` then `play()`

2. **Create `MusicPlayer` implementing `Playable`** with:
   - Field: `songName`
   - Implement all methods (print actions)

3. **Create `VideoPlayer` implementing `Playable`** with:
   - Field: `videoTitle`
   - Implement all methods

4. **In main()**: 
   - Create both players
   - Store them in a `Playable` array
   - Call methods on each using polymorphism

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.oop;

public class Ex07_Interfaces {
    
    public static void main(String[] args) {
        MusicPlayer music = new MusicPlayer("Bohemian Rhapsody");
        VideoPlayer video = new VideoPlayer("Inception");
        
        // Polymorphism — treat both as Playable
        Playable[] players = {music, video};
        
        for (Playable p : players) {
            System.out.println("--- Testing player ---");
            p.play();
            p.pause();
            p.restart();  // Uses default method
            p.stop();
            System.out.println();
        }
    }
}

interface Playable {
    void play();
    void pause();
    void stop();
    
    default void restart() {
        System.out.println("Restarting...");
        stop();
        play();
    }
}

class MusicPlayer implements Playable {
    private String songName;
    
    public MusicPlayer(String songName) {
        this.songName = songName;
    }
    
    @Override
    public void play() {
        System.out.println("♪ Playing music: " + songName);
    }
    
    @Override
    public void pause() {
        System.out.println("⏸ Music paused");
    }
    
    @Override
    public void stop() {
        System.out.println("⏹ Music stopped");
    }
}

class VideoPlayer implements Playable {
    private String videoTitle;
    
    public VideoPlayer(String videoTitle) {
        this.videoTitle = videoTitle;
    }
    
    @Override
    public void play() {
        System.out.println("▶ Playing video: " + videoTitle);
    }
    
    @Override
    public void pause() {
        System.out.println("⏸ Video paused");
    }
    
    @Override
    public void stop() {
        System.out.println("⏹ Video stopped");
    }
}
```

**Output:**
```
--- Testing player ---
♪ Playing music: Bohemian Rhapsody
⏸ Music paused
Restarting...
⏹ Music stopped
♪ Playing music: Bohemian Rhapsody
⏹ Music stopped

--- Testing player ---
▶ Playing video: Inception
⏸ Video paused
Restarting...
⏹ Video stopped
▶ Playing video: Inception
⏹ Video stopped
```

</details>

---

## 🎯 Key Takeaways

1. **Interface = contract** — "must have these methods"
2. **`implements`** to use an interface
3. **Multiple interfaces OK** — unlike classes
4. **Default methods** provide shared implementation
5. **Program to interfaces** — `List`, not `ArrayList`
6. **Small, focused interfaces** > one fat interface

---

**Next:** [08_Polymorphism.md](08_Polymorphism.md) — One interface, many implementations
