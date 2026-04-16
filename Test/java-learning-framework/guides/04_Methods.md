# 🔧 Topic 4: Methods

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/basics/Ex04_Methods.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Define and call methods with parameters
- Return values from methods
- Understand method overloading
- Use static vs instance methods
- Know when to extract code into methods

---

## 📚 What is a Method?

A method is a reusable block of code that:
- Has a **name**
- Can take **inputs** (parameters)
- Can produce an **output** (return value)
- Does **one thing** well

```java
public static int add(int a, int b) {
    return a + b;
}
```

---

## 🏗️ Method Anatomy

```java
accessModifier returnType methodName(parameters) {
    // method body
    return value;  // if not void
}
```

| Part | Example | Purpose |
|------|---------|---------|
| Access modifier | `public` | Who can call it |
| Return type | `int` | What it gives back (or `void`) |
| Name | `calculateSum` | How you call it |
| Parameters | `(int a, int b)` | What it needs |
| Body | `{ ... }` | What it does |

---

## 📥 Parameters and Arguments

**Parameters** = variables in method definition  
**Arguments** = actual values you pass when calling

```java
// 'a' and 'b' are parameters
public static int multiply(int a, int b) {
    return a * b;
}

// 5 and 3 are arguments
int result = multiply(5, 3);  // result = 15
```

### Multiple parameters:

```java
public static void greet(String name, int times) {
    for (int i = 0; i < times; i++) {
        System.out.println("Hello, " + name + "!");
    }
}

greet("Alice", 3);
```

---

## 📤 Return Values

### With return value:

```java
public static double calculateArea(double radius) {
    return Math.PI * radius * radius;
}

double area = calculateArea(5.0);
System.out.println("Area: " + area);
```

### Without return value (`void`):

```java
public static void printLine(int length) {
    for (int i = 0; i < length; i++) {
        System.out.print("-");
    }
    System.out.println();
}

printLine(50);  // Prints 50 dashes
```

### Return early:

```java
public static String getGrade(int score) {
    if (score < 0 || score > 100) {
        return "Invalid";  // Exit early
    }
    if (score >= 90) return "A";
    if (score >= 80) return "B";
    if (score >= 70) return "C";
    return "F";
}
```

---

## 🔄 Method Overloading

Same name, different parameters:

```java
public static int add(int a, int b) {
    return a + b;
}

public static int add(int a, int b, int c) {
    return a + b + c;
}

public static double add(double a, double b) {
    return a + b;
}

// Java picks the right one based on arguments:
add(1, 2);        // calls int version → 3
add(1, 2, 3);     // calls 3-param version → 6
add(1.5, 2.5);    // calls double version → 4.0
```

**Rules:**
- Must differ by parameter types or count
- Return type alone doesn't count

---

## 📍 Static vs Instance Methods

### Static methods:

```java
public class MathUtils {
    public static int square(int n) {
        return n * n;
    }
}

// Call on the class:
int result = MathUtils.square(5);
```

### Instance methods:

```java
public class Counter {
    private int count = 0;
    
    public void increment() {  // No 'static'
        count++;
    }
    
    public int getCount() {
        return count;
    }
}

// Need an object:
Counter c = new Counter();
c.increment();
System.out.println(c.getCount());  // 1
```

### When to use which:

| Use Static | Use Instance |
|------------|--------------|
| Utility functions (`Math.sqrt`) | Object behavior |
| No object state needed | Needs object data |
| Factory methods | Modifies object state |

---

## 🎁 Varargs (Variable Arguments)

Accept any number of arguments:

```java
public static int sum(int... numbers) {
    int total = 0;
    for (int n : numbers) {
        total += n;
    }
    return total;
}

sum(1, 2);           // → 3
sum(1, 2, 3, 4, 5);  // → 15
sum();               // → 0 (empty is ok)
```

**Rules:**
- Only one varargs per method
- Must be the last parameter

```java
// OK
public static void log(String prefix, int... values) { }

// ERROR
public static void bad(int... a, int... b) { }
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use verb names for methods
public void calculateTotal() { }
public boolean isValid() { }
public String getName() { }

// Keep methods short (< 20 lines ideally)
public void processOrder(Order order) {
    validateOrder(order);
    calculatePricing(order);
    saveToDatabase(order);
    sendConfirmation(order);
}

// Return early for edge cases
public static int divide(int a, int b) {
    if (b == 0) {
        throw new IllegalArgumentException("Cannot divide by zero");
    }
    return a / b;
}

// Use parameters instead of hardcoding
public static void printMessage(String message, int times) {
    for (int i = 0; i < times; i++) {
        System.out.println(message);
    }
}
```

### ❌ DON'T:

```java
// Don't write monster methods
public void doEverything() {
    // 500 lines of code...
}

// Don't use too many parameters (3-4 max)
public void create(String a, int b, double c, boolean d, String e, int f) {
    // Too many! Use an object instead.
}

// Don't return and modify (pick one)
public int addAndPrint(int a, int b) {
    int sum = a + b;
    System.out.println(sum);  // Side effect!
    return sum;               // And return!
}

// Don't name methods after implementation
public void loopThroughArray() { }  // Bad
public void processItems() { }      // Better
```

---

## 🔍 When to Extract a Method?

Extract code into a method when:

1. **You repeat similar code 2+ times**
2. **Code can be named meaningfully**
3. **Method becomes too long (20+ lines)**
4. **Logic can be reused elsewhere**
5. **To improve readability**

### Before:

```java
// Long method doing many things
public void processData() {
    // 20 lines of validation
    // 15 lines of calculation
    // 10 lines of formatting
    // 15 lines of output
}
```

### After:

```java
public void processData() {
    if (!validateInput()) return;
    double result = calculate();
    String formatted = format(result);
    output(formatted);
}
```

---

## ✏️ Exercise Instructions

Open `workspace/basics/Ex04_Methods.java` and complete the TODOs:

1. **Write `max(int, int)`** — returns larger of two numbers
2. **Write `max(int, int, int)`** — overload for three numbers
3. **Write `factorial(int)`** — returns n! (1×2×3×...×n)
4. **Write `isPalindrome(String)`** — checks if string reads same forward/backward
5. **Write `average(int...)`** — returns average using varargs
6. **Write `printTriangle(int)`** — prints a right triangle of given height

### Sample outputs:

```
isPalindrome("radar") → true
isPalindrome("hello") → false

printTriangle(4):
*
**
***
****
```

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.basics;

public class Ex04_Methods {
    
    // 1. Max of two numbers
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }
    
    // 2. Max of three numbers (overloaded)
    public static int max(int a, int b, int c) {
        return max(max(a, b), c);  // Reuse the 2-param version!
    }
    
    // 3. Factorial
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    // 4. Palindrome check
    public static boolean isPalindrome(String text) {
        String clean = text.toLowerCase().replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = clean.length() - 1;
        
        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    // 5. Average with varargs
    public static double average(int... numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return (double) sum / numbers.length;
    }
    
    // 6. Print triangle
    public static void printTriangle(int height) {
        for (int row = 1; row <= height; row++) {
            for (int col = 0; col < row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        // Test max
        System.out.println("max(5, 8) = " + max(5, 8));
        System.out.println("max(5, 8, 3) = " + max(5, 8, 3));
        
        // Test factorial
        System.out.println("5! = " + factorial(5));  // 120
        
        // Test palindrome
        System.out.println("isPalindrome('radar') = " + isPalindrome("radar"));
        System.out.println("isPalindrome('hello') = " + isPalindrome("hello"));
        
        // Test average
        System.out.println("average(10, 20, 30) = " + average(10, 20, 30));
        
        // Test triangle
        System.out.println("\nTriangle (height 4):");
        printTriangle(4);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Methods = reusable code blocks** with name, inputs, and output
2. **Name with verbs** — `calculate`, `is`, `get`, `process`
3. **Keep methods short** and focused on one task
4. **Use overloading** for same operation with different inputs
5. **Extract methods** when code repeats or gets long
6. **Static = no object, Instance = needs object**

---

**Next:** [05_Classes.md](05_Classes.md) — Create your own data types
