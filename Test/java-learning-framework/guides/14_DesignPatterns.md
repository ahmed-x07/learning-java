# 🏛️ Topic 14: Design Patterns

> **Difficulty:** Advanced  
> **Exercise File:** `workspace/advanced/Ex14_DesignPatterns.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Recognize common design patterns
- Implement Singleton, Factory, Builder, Observer, Strategy
- Know when to use each pattern
- Avoid over-engineering

---

## 📚 What are Design Patterns?

**Design Patterns** = Proven solutions to recurring problems.

They're not code to copy-paste, but **templates** for solving design challenges.

### Categories:

| Category | Purpose | Examples |
|----------|---------|----------|
| **Creational** | Object creation | Singleton, Factory, Builder |
| **Structural** | Object composition | Adapter, Decorator, Facade |
| **Behavioral** | Object interaction | Observer, Strategy, Command |

---

## 1️⃣ Singleton Pattern

**Intent:** Ensure only ONE instance exists.

**Use when:**
- Database connection pools
- Configuration managers
- Logging services

```java
public class DatabaseConnection {
    // The one instance
    private static DatabaseConnection instance;
    
    // Private constructor — no external instantiation
    private DatabaseConnection() {
        System.out.println("Connecting to database...");
    }
    
    // Global access point
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }
}

// Usage:
DatabaseConnection db1 = DatabaseConnection.getInstance();
DatabaseConnection db2 = DatabaseConnection.getInstance();
// db1 == db2 → true (same instance)
```

### Thread-safe Singleton:

```java
public class SafeSingleton {
    private static volatile SafeSingleton instance;
    
    private SafeSingleton() { }
    
    public static SafeSingleton getInstance() {
        if (instance == null) {
            synchronized (SafeSingleton.class) {
                if (instance == null) {
                    instance = new SafeSingleton();
                }
            }
        }
        return instance;
    }
}
```

### Best approach (enum):

```java
public enum Logger {
    INSTANCE;
    
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

// Usage:
Logger.INSTANCE.log("Application started");
```

---

## 2️⃣ Factory Pattern

**Intent:** Create objects without exposing creation logic.

**Use when:**
- Object creation is complex
- Type determined at runtime
- Want to centralize object creation

```java
// Product interface
interface Animal {
    void speak();
}

// Concrete products
class Dog implements Animal {
    @Override
    public void speak() { System.out.println("Woof!"); }
}

class Cat implements Animal {
    @Override
    public void speak() { System.out.println("Meow!"); }
}

// Factory
class AnimalFactory {
    public static Animal create(String type) {
        return switch (type.toLowerCase()) {
            case "dog" -> new Dog();
            case "cat" -> new Cat();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}

// Usage:
Animal pet = AnimalFactory.create("dog");
pet.speak();  // Woof!
```

### Benefits:
- Client doesn't need to know concrete classes
- Easy to add new types
- Centralized creation logic

---

## 3️⃣ Builder Pattern

**Intent:** Construct complex objects step by step.

**Use when:**
- Many constructor parameters
- Some parameters optional
- Want readable construction code

```java
class Pizza {
    private final String size;      // Required
    private final String crust;     // Required
    private final boolean cheese;   // Optional
    private final boolean pepperoni;// Optional
    private final boolean mushrooms;// Optional
    
    private Pizza(Builder builder) {
        this.size = builder.size;
        this.crust = builder.crust;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushrooms = builder.mushrooms;
    }
    
    // Static inner builder class
    public static class Builder {
        private final String size;
        private final String crust;
        private boolean cheese = false;
        private boolean pepperoni = false;
        private boolean mushrooms = false;
        
        public Builder(String size, String crust) {
            this.size = size;
            this.crust = crust;
        }
        
        public Builder cheese() {
            this.cheese = true;
            return this;
        }
        
        public Builder pepperoni() {
            this.pepperoni = true;
            return this;
        }
        
        public Builder mushrooms() {
            this.mushrooms = true;
            return this;
        }
        
        public Pizza build() {
            return new Pizza(this);
        }
    }
    
    @Override
    public String toString() {
        return size + " " + crust + " pizza" +
            (cheese ? " +cheese" : "") +
            (pepperoni ? " +pepperoni" : "") +
            (mushrooms ? " +mushrooms" : "");
    }
}

// Usage — fluent, readable:
Pizza myPizza = new Pizza.Builder("Large", "Thin")
    .cheese()
    .pepperoni()
    .build();

System.out.println(myPizza);
// Large Thin pizza +cheese +pepperoni
```

---

## 4️⃣ Observer Pattern

**Intent:** Notify multiple objects when state changes.

**Use when:**
- Event-driven systems
- UI updates based on data changes
- Publish-subscribe scenarios

```java
// Observer interface
interface Observer {
    void update(String event);
}

// Subject (Observable)
class NewsAgency {
    private List<Observer> observers = new ArrayList<>();
    private String news;
    
    public void addObserver(Observer o) {
        observers.add(o);
    }
    
    public void removeObserver(Observer o) {
        observers.remove(o);
    }
    
    public void setNews(String news) {
        this.news = news;
        notifyObservers();
    }
    
    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(news);
        }
    }
}

// Concrete observers
class NewsChannel implements Observer {
    private String name;
    
    public NewsChannel(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String news) {
        System.out.println(name + " received: " + news);
    }
}

// Usage:
NewsAgency agency = new NewsAgency();
agency.addObserver(new NewsChannel("CNN"));
agency.addObserver(new NewsChannel("BBC"));

agency.setNews("Breaking: Java 21 released!");
// CNN received: Breaking: Java 21 released!
// BBC received: Breaking: Java 21 released!
```

### Java's built-in support:

```java
// Using PropertyChangeListener (java.beans)
import java.beans.*;

class Model {
    private PropertyChangeSupport support = new PropertyChangeSupport(this);
    private String value;
    
    public void addListener(PropertyChangeListener l) {
        support.addPropertyChangeListener(l);
    }
    
    public void setValue(String newValue) {
        String old = this.value;
        this.value = newValue;
        support.firePropertyChange("value", old, newValue);
    }
}
```

---

## 5️⃣ Strategy Pattern

**Intent:** Define interchangeable algorithms.

**Use when:**
- Multiple ways to do something
- Algorithm should be swappable at runtime
- Avoid big if-else/switch for selecting behavior

```java
// Strategy interface
interface PaymentStrategy {
    void pay(double amount);
}

// Concrete strategies
class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    
    public CreditCardPayment(String card) {
        this.cardNumber = card;
    }
    
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f with card %s%n", amount, cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;
    
    public PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f via PayPal (%s)%n", amount, email);
    }
}

class CryptoPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f in crypto%n", amount);
    }
}

// Context that uses strategy
class ShoppingCart {
    private List<Double> items = new ArrayList<>();
    
    public void addItem(double price) {
        items.add(price);
    }
    
    public void checkout(PaymentStrategy strategy) {
        double total = items.stream().mapToDouble(Double::doubleValue).sum();
        strategy.pay(total);
    }
}

// Usage:
ShoppingCart cart = new ShoppingCart();
cart.addItem(99.99);
cart.addItem(49.99);

// Choose strategy at runtime
cart.checkout(new CreditCardPayment("1234-5678"));
cart.checkout(new PayPalPayment("user@email.com"));
```

---

## 6️⃣ Decorator Pattern

**Intent:** Add behavior to objects dynamically.

**Use when:**
- Add features without modifying original class
- More flexible than inheritance

```java
// Component interface
interface Coffee {
    String getDescription();
    double getCost();
}

// Concrete component
class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() { return "Coffee"; }
    @Override
    public double getCost() { return 2.0; }
}

// Decorator base
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete decorators
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) { super(coffee); }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }
    
    @Override
    public double getCost() {
        return coffee.getCost() + 0.5;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) { super(coffee); }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }
    
    @Override
    public double getCost() {
        return coffee.getCost() + 0.2;
    }
}

// Usage:
Coffee order = new SimpleCoffee();
order = new MilkDecorator(order);
order = new SugarDecorator(order);

System.out.println(order.getDescription());  // Coffee + Milk + Sugar
System.out.println("$" + order.getCost());   // $2.7
```

---

## ✅ When to Use Each Pattern

| Pattern | Use When |
|---------|----------|
| **Singleton** | Need exactly one instance globally |
| **Factory** | Object type determined at runtime |
| **Builder** | Complex object with many parameters |
| **Observer** | Objects need to react to state changes |
| **Strategy** | Multiple interchangeable algorithms |
| **Decorator** | Add behavior without changing class |

---

## ⚠️ Don't Over-Engineer!

```java
// ❌ Over-engineered — don't create a factory for one class!
class PersonFactory {
    public Person create(String name) {
        return new Person(name);
    }
}

// ✅ Just use the constructor
Person p = new Person("Alice");

// ❌ Over-engineered — singleton for everything
class StringFormatterSingleton { ... }

// ✅ Just use a static method or utility class
StringUtils.format(text);
```

**Rules:**
- Use patterns when they solve real problems
- Don't use patterns just because they exist
- Start simple, refactor to patterns when needed

---

## ✏️ Exercise Instructions

Open `workspace/advanced/Ex14_DesignPatterns.java` and complete the TODOs:

1. **Singleton**: Create `AppConfig` singleton with get/set settings
2. **Factory**: Create `ShapeFactory` that creates Circle, Square, Triangle
3. **Builder**: Create `Email.Builder` with to, from, subject, body, cc (optional)
4. **Observer**: Create `WeatherStation` that notifies `Display` observers
5. **Strategy**: Create `CompressionStrategy` (ZIP, RAR, TAR) and `FileArchiver` context

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.advanced;

import java.util.*;

public class Ex14_DesignPatterns {
    
    public static void main(String[] args) {
        // 1. Singleton
        System.out.println("=== 1. Singleton ===");
        AppConfig config1 = AppConfig.getInstance();
        config1.set("theme", "dark");
        
        AppConfig config2 = AppConfig.getInstance();
        System.out.println("Same instance: " + (config1 == config2));
        System.out.println("Theme: " + config2.get("theme"));
        
        // 2. Factory
        System.out.println("\n=== 2. Factory ===");
        Shape circle = ShapeFactory.create("circle");
        Shape square = ShapeFactory.create("square");
        circle.draw();
        square.draw();
        
        // 3. Builder
        System.out.println("\n=== 3. Builder ===");
        Email email = new Email.Builder()
            .from("sender@mail.com")
            .to("receiver@mail.com")
            .subject("Hello!")
            .body("This is the message body.")
            .cc("cc@mail.com")
            .build();
        System.out.println(email);
        
        // 4. Observer
        System.out.println("\n=== 4. Observer ===");
        WeatherStation station = new WeatherStation();
        station.addObserver(new PhoneDisplay("Phone"));
        station.addObserver(new PhoneDisplay("Tablet"));
        station.setTemperature(25);
        station.setTemperature(30);
        
        // 5. Strategy
        System.out.println("\n=== 5. Strategy ===");
        FileArchiver archiver = new FileArchiver();
        archiver.setStrategy(new ZipCompression());
        archiver.compress("document.txt");
        
        archiver.setStrategy(new RarCompression());
        archiver.compress("document.txt");
    }
}

// 1. Singleton
class AppConfig {
    private static AppConfig instance;
    private Map<String, String> settings = new HashMap<>();
    
    private AppConfig() { }
    
    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    
    public void set(String key, String value) {
        settings.put(key, value);
    }
    
    public String get(String key) {
        return settings.get(key);
    }
}

// 2. Factory
interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() { System.out.println("Drawing ○ Circle"); }
}

class Square implements Shape {
    public void draw() { System.out.println("Drawing □ Square"); }
}

class Triangle implements Shape {
    public void draw() { System.out.println("Drawing △ Triangle"); }
}

class ShapeFactory {
    public static Shape create(String type) {
        return switch (type.toLowerCase()) {
            case "circle" -> new Circle();
            case "square" -> new Square();
            case "triangle" -> new Triangle();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}

// 3. Builder
class Email {
    private final String from;
    private final String to;
    private final String subject;
    private final String body;
    private final String cc;
    
    private Email(Builder b) {
        this.from = b.from;
        this.to = b.to;
        this.subject = b.subject;
        this.body = b.body;
        this.cc = b.cc;
    }
    
    @Override
    public String toString() {
        return String.format("Email{from=%s, to=%s, subject=%s, cc=%s}", 
            from, to, subject, cc != null ? cc : "none");
    }
    
    public static class Builder {
        private String from;
        private String to;
        private String subject;
        private String body;
        private String cc;
        
        public Builder from(String from) { this.from = from; return this; }
        public Builder to(String to) { this.to = to; return this; }
        public Builder subject(String s) { this.subject = s; return this; }
        public Builder body(String b) { this.body = b; return this; }
        public Builder cc(String cc) { this.cc = cc; return this; }
        
        public Email build() { return new Email(this); }
    }
}

// 4. Observer
interface WeatherObserver {
    void update(int temperature);
}

class WeatherStation {
    private List<WeatherObserver> observers = new ArrayList<>();
    private int temperature;
    
    public void addObserver(WeatherObserver o) { observers.add(o); }
    public void removeObserver(WeatherObserver o) { observers.remove(o); }
    
    public void setTemperature(int temp) {
        this.temperature = temp;
        notifyObservers();
    }
    
    private void notifyObservers() {
        for (WeatherObserver o : observers) {
            o.update(temperature);
        }
    }
}

class PhoneDisplay implements WeatherObserver {
    private String name;
    
    public PhoneDisplay(String name) { this.name = name; }
    
    @Override
    public void update(int temperature) {
        System.out.println(name + " display: " + temperature + "°C");
    }
}

// 5. Strategy
interface CompressionStrategy {
    void compress(String filename);
}

class ZipCompression implements CompressionStrategy {
    public void compress(String file) {
        System.out.println("Compressing " + file + " to ZIP format");
    }
}

class RarCompression implements CompressionStrategy {
    public void compress(String file) {
        System.out.println("Compressing " + file + " to RAR format");
    }
}

class TarCompression implements CompressionStrategy {
    public void compress(String file) {
        System.out.println("Compressing " + file + " to TAR format");
    }
}

class FileArchiver {
    private CompressionStrategy strategy;
    
    public void setStrategy(CompressionStrategy s) {
        this.strategy = s;
    }
    
    public void compress(String filename) {
        strategy.compress(filename);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Singleton** = one instance globally
2. **Factory** = create without knowing concrete types
3. **Builder** = step-by-step construction
4. **Observer** = notify on changes
5. **Strategy** = swap algorithms
6. **Don't over-engineer** — use patterns when they help

---

## 🎓 Congratulations!

You've completed all 14 topics of the Java Learning Framework!

**What's next?**
- Practice by building your own projects
- Explore frameworks like Spring, Hibernate
- Read "Effective Java" by Joshua Bloch
- Keep coding, keep learning!

🎉 **You did it!** 🎉

---

**Back to:** [All Topics](README.md)
