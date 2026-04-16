# ❓ Topic 3: Conditionals

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/basics/Ex03_Conditionals.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Use `if`, `else if`, and `else` statements
- Write complex conditions with logical operators
- Use the ternary operator for simple decisions
- Implement `switch` statements (classic and modern)
- Avoid common conditional pitfalls

---

## 📚 The `if` Statement

The simplest way to make a decision:

```java
if (condition) {
    // runs if condition is true
}
```

### Example:

```java
int temperature = 35;

if (temperature > 30) {
    System.out.println("It's hot outside!");
}
```

---

## 🔀 `if-else` Statement

Handle both true and false cases:

```java
int age = 16;

if (age >= 18) {
    System.out.println("You can vote");
} else {
    System.out.println("Too young to vote");
}
```

---

## 📊 `if-else if-else` Chain

Check multiple conditions in order:

```java
int score = 85;

if (score >= 90) {
    System.out.println("Grade: A");
} else if (score >= 80) {
    System.out.println("Grade: B");
} else if (score >= 70) {
    System.out.println("Grade: C");
} else if (score >= 60) {
    System.out.println("Grade: D");
} else {
    System.out.println("Grade: F");
}
```

**Important:** Conditions are checked top-to-bottom. First match wins!

---

## 🧮 Comparison Operators

| Operator | Meaning | Example |
|----------|---------|---------|
| `==` | Equal to | `x == 5` |
| `!=` | Not equal to | `x != 5` |
| `>` | Greater than | `x > 5` |
| `<` | Less than | `x < 5` |
| `>=` | Greater or equal | `x >= 5` |
| `<=` | Less or equal | `x <= 5` |

---

## 🔗 Logical Operators

Combine multiple conditions:

| Operator | Meaning | Example |
|----------|---------|---------|
| `&&` | AND (both true) | `age >= 18 && hasID` |
| `\|\|` | OR (at least one true) | `isAdmin \|\| isOwner` |
| `!` | NOT (inverts) | `!isLocked` |

### Examples:

```java
// AND: both conditions must be true
if (age >= 18 && hasLicense) {
    System.out.println("Can drive");
}

// OR: at least one must be true
if (isWeekend || isHoliday) {
    System.out.println("Day off!");
}

// NOT: inverts the condition
if (!isRaining) {
    System.out.println("Go outside");
}

// Combined
if ((age >= 18 && hasID) || isVIP) {
    System.out.println("Entry allowed");
}
```

---

## ⚡ Ternary Operator

A shorthand for simple if-else:

```java
// Syntax: condition ? valueIfTrue : valueIfFalse

int age = 20;
String status = age >= 18 ? "Adult" : "Minor";

// Same as:
String status;
if (age >= 18) {
    status = "Adult";
} else {
    status = "Minor";
}
```

### Good for:
- Simple value assignment
- Inline decisions

### Don't use for:
- Complex logic
- Multiple statements

```java
// Good: simple value choice
int max = (a > b) ? a : b;

// Bad: too complex
String result = (a > 0) ? (a > 100 ? "big" : "small") : (a < -100 ? "very negative" : "negative");
```

---

## 🔀 Switch Statement

Better than long if-else chains for checking one value against many options:

### Classic Switch:

```java
int day = 3;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    // ... more cases
    default:
        System.out.println("Invalid day");
}
```

**⚠️ Don't forget `break`!** Without it, execution "falls through" to next case.

### Modern Switch (Java 14+):

```java
int day = 3;

String dayName = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    case 4 -> "Thursday";
    case 5 -> "Friday";
    case 6, 7 -> "Weekend";  // Multiple values
    default -> "Invalid";
};

System.out.println(dayName);  // Wednesday
```

Benefits:
- No `break` needed
- Can return values directly
- Cleaner syntax

### Switch with Strings:

```java
String command = "start";

switch (command) {
    case "start" -> System.out.println("Starting...");
    case "stop" -> System.out.println("Stopping...");
    case "pause" -> System.out.println("Pausing...");
    default -> System.out.println("Unknown command");
}
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use braces even for single statements
if (x > 0) {
    count++;
}

// Compare strings with .equals(), not ==
if (name.equals("Alice")) {
    System.out.println("Hello Alice!");
}

// Put the constant first to avoid null issues
if ("Alice".equals(name)) {  // Safe even if name is null
    System.out.println("Hello Alice!");
}

// Use switch for multiple value checks
switch (status) {
    case "PENDING" -> handlePending();
    case "APPROVED" -> handleApproved();
    case "REJECTED" -> handleRejected();
}
```

### ❌ DON'T:

```java
// Don't compare strings with ==
if (name == "Alice") {  // Wrong! Compares references, not values
    // ...
}

// Don't use = in conditions (assignment, not comparison!)
if (x = 5) {  // Compile error / logic bug!
    // ...
}

// Don't nest too deeply (refactor instead)
if (a) {
    if (b) {
        if (c) {
            if (d) {
                // Too deep! Refactor this.
            }
        }
    }
}

// Don't use == for floating-point comparison
if (result == 0.3) {  // May fail due to precision!
    // ...
}
// Better:
if (Math.abs(result - 0.3) < 0.0001) {
    // ...
}
```

---

## ⚠️ Common Pitfalls

### Assignment vs Comparison:

```java
int x = 5;
if (x = 10) {  // Wrong! This assigns 10 to x
    // ...
}
if (x == 10) { // Correct! This compares
    // ...
}
```

### String Comparison:

```java
String a = new String("hello");
String b = new String("hello");

if (a == b) {
    // FALSE! Different objects in memory
}

if (a.equals(b)) {
    // TRUE! Same content
}
```

### Null Check Order:

```java
// Crashes if name is null
if (name.equals("test")) { }

// Safe: check null first
if (name != null && name.equals("test")) { }

// Even safer: constant first
if ("test".equals(name)) { }
```

---

## ✏️ Exercise Instructions

Open `workspace/basics/Ex03_Conditionals.java` and complete the TODOs:

1. **Check if a number is positive, negative, or zero**
2. **Determine letter grade** from a numeric score (A/B/C/D/F)
3. **Check leap year** (divisible by 4, but not 100, unless also by 400)
4. **Find the maximum of three numbers**
5. **Calculate shipping cost** based on weight using switch
6. **Use ternary operator** to check odd/even

### Hints:
- Leap year: `(year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)`
- For maximum: compare pairs or use nested conditions
- Odd/even: `number % 2 == 0`

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.basics;

public class Ex03_Conditionals {
    public static void main(String[] args) {
        // 1. Positive, negative, or zero
        int number = -5;
        if (number > 0) {
            System.out.println(number + " is positive");
        } else if (number < 0) {
            System.out.println(number + " is negative");
        } else {
            System.out.println("It's zero");
        }
        
        // 2. Letter grade
        int score = 85;
        char grade;
        if (score >= 90) {
            grade = 'A';
        } else if (score >= 80) {
            grade = 'B';
        } else if (score >= 70) {
            grade = 'C';
        } else if (score >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("Score " + score + " = Grade " + grade);
        
        // 3. Leap year
        int year = 2024;
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + " is leap year: " + isLeap);
        
        // 4. Maximum of three
        int a = 15, b = 42, c = 8;
        int max;
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        System.out.println("Max of " + a + ", " + b + ", " + c + " = " + max);
        
        // 5. Shipping cost by weight
        double weight = 3.5;  // kg
        double cost = switch ((int) Math.ceil(weight)) {
            case 1 -> 5.0;
            case 2 -> 8.0;
            case 3 -> 10.0;
            case 4, 5 -> 12.0;
            default -> 15.0 + (weight - 5) * 2;
        };
        System.out.println("Shipping for " + weight + "kg: $" + cost);
        
        // 6. Odd/even with ternary
        int num = 7;
        String oddEven = (num % 2 == 0) ? "even" : "odd";
        System.out.println(num + " is " + oddEven);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Use `if-else`** for boolean decisions
2. **Use `switch`** for multiple value matching
3. **Always use `.equals()`** for String comparison
4. **Check for null** before calling methods on objects
5. **Use ternary** only for simple value assignments
6. **Avoid deep nesting** — refactor into methods

---

**Next:** [04_Methods.md](04_Methods.md) — Organize code into reusable blocks
