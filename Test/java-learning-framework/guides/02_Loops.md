# 🔁 Topic 2: Loops

> **Difficulty:** Beginner  
> **Exercise File:** `workspace/basics/Ex02_Loops.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Use `for`, `while`, and `do-while` loops correctly
- Choose the right loop for different situations
- Iterate over arrays and collections with enhanced for-loop
- Avoid infinite loops and off-by-one errors

---

## 📚 Why Loops?

Loops let you repeat code without writing it multiple times:

```java
// Without loop (repetitive!)
System.out.println("Hello 1");
System.out.println("Hello 2");
System.out.println("Hello 3");

// With loop (clean!)
for (int i = 1; i <= 3; i++) {
    System.out.println("Hello " + i);
}
```

---

## 🔄 The `for` Loop

**Best for:** When you know exactly how many times to repeat.

```java
for (initialization; condition; update) {
    // code to repeat
}
```

### Example: Count from 1 to 5

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
// Output: 1, 2, 3, 4, 5
```

### Breaking it down:
| Part | Example | Meaning |
|------|---------|---------|
| Initialization | `int i = 1` | Runs once at start |
| Condition | `i <= 5` | Checked before each iteration |
| Update | `i++` | Runs after each iteration |

### Counting backwards:

```java
for (int i = 10; i >= 1; i--) {
    System.out.println(i);
}
// Output: 10, 9, 8, ... 1
```

### Skipping numbers (step by 2):

```java
for (int i = 0; i <= 10; i += 2) {
    System.out.println(i);
}
// Output: 0, 2, 4, 6, 8, 10
```

---

## 🔁 The `while` Loop

**Best for:** When you don't know how many times to repeat (condition-based).

```java
while (condition) {
    // code to repeat
}
```

### Example: Keep halving until less than 1

```java
double value = 100;
while (value >= 1) {
    System.out.println(value);
    value = value / 2;
}
// Output: 100, 50, 25, 12.5, 6.25, 3.125, 1.5625
```

### Example: User input validation

```java
Scanner scanner = new Scanner(System.in);
int number = -1;

while (number < 0) {
    System.out.print("Enter a positive number: ");
    number = scanner.nextInt();
}
```

---

## 🔂 The `do-while` Loop

**Best for:** When you need to run at least once, then check condition.

```java
do {
    // code to repeat
} while (condition);
```

### Key difference from `while`:

```java
// while: might run 0 times
int x = 10;
while (x < 5) {
    System.out.println("Never runs");
}

// do-while: always runs at least once
int y = 10;
do {
    System.out.println("Runs once!");
} while (y < 5);
```

### Example: Menu that shows at least once

```java
int choice;
do {
    System.out.println("1. Play");
    System.out.println("2. Settings");
    System.out.println("3. Exit");
    choice = scanner.nextInt();
} while (choice != 3);
```

---

## 📦 Enhanced For-Loop (For-Each)

**Best for:** Iterating over arrays or collections cleanly.

```java
for (Type element : collection) {
    // use element
}
```

### Example: Loop through array

```java
String[] fruits = {"Apple", "Banana", "Cherry"};

for (String fruit : fruits) {
    System.out.println(fruit);
}
// Output: Apple, Banana, Cherry
```

### When to use which:

| Need | Use |
|------|-----|
| Just read each element | Enhanced for-loop ✅ |
| Need the index | Regular for-loop |
| Need to modify array | Regular for-loop |

```java
// Need index? Use regular for
for (int i = 0; i < fruits.length; i++) {
    System.out.println((i + 1) + ". " + fruits[i]);
}
// Output: 1. Apple, 2. Banana, 3. Cherry
```

---

## ⏹️ `break` and `continue`

### `break` — Exit the loop immediately

```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) {
        break;  // Stop at 5
    }
    System.out.println(i);
}
// Output: 1, 2, 3, 4
```

### `continue` — Skip to next iteration

```java
for (int i = 1; i <= 5; i++) {
    if (i == 3) {
        continue;  // Skip 3
    }
    System.out.println(i);
}
// Output: 1, 2, 4, 5
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use meaningful loop variable names for nested loops
for (int row = 0; row < 3; row++) {
    for (int col = 0; col < 3; col++) {
        System.out.print(grid[row][col] + " ");
    }
}

// Use enhanced for-loop when you don't need the index
for (String name : names) {
    System.out.println(name);
}

// Keep loop body small and focused
for (int i = 0; i < items.length; i++) {
    processItem(items[i]);  // Delegate to method
}
```

### ❌ DON'T:

```java
// Don't modify collection while iterating with for-each
for (String item : list) {
    list.remove(item);  // ConcurrentModificationException!
}

// Don't use floating-point loop counters
for (double d = 0; d != 1.0; d += 0.1) {
    // May never end! (floating-point precision issues)
}

// Don't forget to update loop variable (infinite loop!)
int i = 0;
while (i < 10) {
    System.out.println(i);
    // Forgot i++; — runs forever!
}

// Don't use magic numbers for bounds
for (int i = 0; i < 7; i++) {  // What is 7?
    // ...
}
// Better:
for (int i = 0; i < DAYS_IN_WEEK; i++) {
    // ...
}
```

---

## ⚠️ Common Pitfalls

### Off-by-one error:

```java
// Wrong: misses last element
for (int i = 0; i < array.length - 1; i++) {  // Should be <= or just <
    System.out.println(array[i]);
}

// Wrong: goes one past the end
for (int i = 0; i <= array.length; i++) {  // ArrayIndexOutOfBoundsException!
    System.out.println(array[i]);
}

// Correct:
for (int i = 0; i < array.length; i++) {
    System.out.println(array[i]);
}
```

### Infinite loop:

```java
// Missing update
while (x > 0) {
    System.out.println(x);
    // Forgot: x--;
}

// Condition can never be false
while (true) {
    // Must have break somewhere!
}
```

---

## ✏️ Exercise Instructions

Open `workspace/basics/Ex02_Loops.java` and complete the TODOs:

1. **Print numbers 1-10** using a `for` loop
2. **Print even numbers 2-20** using a `for` loop with step
3. **Sum numbers 1-100** using a `while` loop
4. **Find first number divisible by 7** (from 100 down) using `do-while`
5. **Print array elements** using enhanced for-loop
6. **Print multiplication table** (5x5) using nested loops

### Hints:
- Even numbers: start at 2, increment by 2
- Divisibility check: `number % 7 == 0`
- Nested loops: outer loop for rows, inner loop for columns

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.basics;

public class Ex02_Loops {
    public static void main(String[] args) {
        // 1. Print 1-10
        System.out.println("=== Numbers 1-10 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 2. Even numbers 2-20
        System.out.println("\n=== Even numbers 2-20 ===");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 3. Sum 1-100
        System.out.println("\n=== Sum of 1-100 ===");
        int sum = 0;
        int n = 1;
        while (n <= 100) {
            sum += n;
            n++;
        }
        System.out.println("Sum = " + sum);  // 5050
        
        // 4. First number divisible by 7 (from 100 down)
        System.out.println("\n=== First divisible by 7 ===");
        int num = 100;
        do {
            num--;
        } while (num % 7 != 0);
        System.out.println("Found: " + num);  // 98
        
        // 5. Array with for-each
        System.out.println("\n=== Fruits ===");
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }
        
        // 6. Multiplication table 5x5
        System.out.println("\n=== 5x5 Multiplication Table ===");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **`for`** — Use when you know the count upfront
2. **`while`** — Use when looping until a condition changes
3. **`do-while`** — Use when you need at least one execution
4. **Enhanced for** — Use for clean iteration (no index needed)
5. **Watch for off-by-one errors** — `< length` not `<= length`
6. **Always ensure loop terminates** — Update your counter!

---

**Next:** [03_Conditionals.md](03_Conditionals.md) — Make decisions in your code
