# 📦 Topic 1: Variables & Data Types

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/basics/Ex01_Variables.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Declare and initialize variables
- Choose the right data type for different situations
- Understand the difference between primitive types and objects
- Use type casting when needed
- Work with constants using `final`

---

## 📚 What is a Variable?

A **variable** is a named container that stores a value in memory.

```java
int age = 25;        // 'age' is the variable name, 25 is the value
String name = "Ali"; // 'name' holds text
```

Think of it like a labeled box — the label is the variable name, and what's inside is the value.

---

## 🧱 Primitive Data Types

Java has **8 primitive types** — they store simple values directly in memory:

| Type | Size | Range | Example |
|------|------|-------|---------|
| `byte` | 1 byte | -128 to 127 | `byte b = 100;` |
| `short` | 2 bytes | -32,768 to 32,767 | `short s = 30000;` |
| `int` | 4 bytes | ±2 billion | `int x = 42;` |
| `long` | 8 bytes | Very large | `long l = 9999999999L;` |
| `float` | 4 bytes | ~7 decimal digits | `float f = 3.14f;` |
| `double` | 8 bytes | ~15 decimal digits | `double d = 3.14159;` |
| `char` | 2 bytes | Single character | `char c = 'A';` |
| `boolean` | 1 bit | true/false | `boolean flag = true;` |

### When to Use What?

- **Whole numbers:** Use `int` (default choice), `long` for very big numbers
- **Decimals:** Use `double` (default), `float` if memory is tight
- **True/False:** Use `boolean`
- **Single character:** Use `char`

---

## 📝 Reference Types (Objects)

Unlike primitives, **reference types** store the memory address of an object:

```java
String greeting = "Hello";   // String is a reference type
int[] numbers = {1, 2, 3};   // Arrays are reference types
```

**Key difference:**  
- Primitives hold the actual value: `int x = 5;` → x contains 5
- References hold an address: `String s = "Hi";` → s points to where "Hi" is stored

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use meaningful variable names
int studentAge = 21;
double accountBalance = 1500.50;
boolean isLoggedIn = true;

// Use camelCase for variable names
String firstName = "John";
int totalItemCount = 42;

// Declare close to first use
public void process() {
    int count = 0;  // declared where it's needed
    // ... use count here
}
```

### ❌ DON'T:

```java
// Don't use single letters (except in loops)
int x = 21;          // Bad: what is x?
int a = 1500;        // Bad: unclear

// Don't use ALL_CAPS for variables (that's for constants)
int STUDENT_AGE = 21;  // Wrong convention

// Don't leave variables uninitialized when you know the value
int count;           // Bad if you know it starts at 0
count = 0;

// Don't use magic numbers
double result = price * 0.18;  // What is 0.18??
// Better:
final double TAX_RATE = 0.18;
double result = price * TAX_RATE;
```

---

## 🔄 Type Casting

**Widening (automatic):** Smaller type → larger type (safe, no data loss)

```java
int x = 100;
long y = x;      // int → long (automatic)
double z = x;    // int → double (automatic)
```

**Narrowing (manual):** Larger type → smaller type (may lose data)

```java
double pi = 3.14159;
int rounded = (int) pi;  // → 3 (decimal part lost!)

long bigNumber = 9999999999L;
int smaller = (int) bigNumber;  // May overflow!
```

### ⚠️ Common Pitfall:

```java
int a = 5;
int b = 2;
double result = a / b;  // result = 2.0, NOT 2.5!

// Fix: cast BEFORE division
double result = (double) a / b;  // result = 2.5
```

---

## 🔒 Constants with `final`

Use `final` for values that should never change:

```java
final double PI = 3.14159;
final int MAX_USERS = 100;
final String APP_NAME = "MyApp";

// PI = 3.14;  // Compile error! Cannot reassign
```

**Convention:** Use `ALL_CAPS_WITH_UNDERSCORES` for constant names.

---

## 🆕 Local Variable Type Inference (`var`)

Java 10+ lets you skip the type when it's obvious:

```java
var message = "Hello";     // Compiler knows it's String
var count = 42;            // Compiler knows it's int
var prices = new ArrayList<Double>();  // Compiler infers the type
```

**Rules:**
- Only works for local variables (not fields or parameters)
- Must be initialized on the same line
- Use when the type is obvious; avoid when it hurts readability

---

## ✏️ Exercise Instructions

Open `workspace/basics/Ex01_Variables.java` and complete the TODOs:

1. **Declare a `String` variable** named `fullName` with your name
2. **Declare an `int` variable** named `birthYear` with your birth year
3. **Calculate your age** using the current year (2026)
4. **Declare a `boolean`** named `isAdult` that's true if age >= 18
5. **Calculate a `double`** temperature conversion: Celsius to Fahrenheit
6. **Declare a constant** `PI` and use it to calculate circle area

### Hints:
- Fahrenheit formula: `F = C * 9/5 + 32`
- Circle area formula: `A = π * r²`
- Use `Math.pow(r, 2)` or just `r * r` for squaring

---

## 💡 Solution

<details>
<summary>Click to reveal solution (try it yourself first!)</summary>

```java
package com.learnjava.workspace.basics;

public class Ex01_Variables {
    public static void main(String[] args) {
        // 1. Your name
        String fullName = "Alice Johnson";
        System.out.println("Name: " + fullName);
        
        // 2. Birth year
        int birthYear = 2000;
        System.out.println("Birth Year: " + birthYear);
        
        // 3. Calculate age
        int currentYear = 2026;
        int age = currentYear - birthYear;
        System.out.println("Age: " + age);
        
        // 4. Check if adult
        boolean isAdult = age >= 18;
        System.out.println("Is Adult: " + isAdult);
        
        // 5. Temperature conversion
        double celsius = 25.0;
        double fahrenheit = celsius * 9.0 / 5.0 + 32;
        System.out.println(celsius + "°C = " + fahrenheit + "°F");
        
        // 6. Circle area with PI constant
        final double PI = 3.14159;
        double radius = 5.0;
        double area = PI * radius * radius;
        System.out.println("Circle area (r=" + radius + "): " + area);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Choose the right type** — `int` for whole numbers, `double` for decimals, `boolean` for true/false
2. **Name meaningfully** — `studentAge` beats `x`
3. **Use constants** — `final` + ALL_CAPS for values that don't change
4. **Watch for integer division** — cast to `double` before dividing if you need decimals
5. **Initialize early** — declare variables close to where you use them

---

**Next:** [02_Loops.md](02_Loops.md) — Learn to repeat actions efficiently
