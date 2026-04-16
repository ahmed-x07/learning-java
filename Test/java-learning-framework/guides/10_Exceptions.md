# 🚨 Topic 10: Exceptions

> **Difficulty:** Intermediate  
> **Exercise File:** `workspace/intermediate/Ex10_Exceptions.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Handle exceptions with try-catch-finally
- Distinguish checked vs unchecked exceptions
- Create custom exceptions
- Use try-with-resources for cleanup
- Follow best practices for error handling

---

## 📚 What is an Exception?

An **exception** is an event that disrupts normal program flow:

```java
int[] arr = {1, 2, 3};
System.out.println(arr[10]);  // ArrayIndexOutOfBoundsException!
// Program crashes here
```

Exception handling lets you **recover gracefully** instead of crashing.

---

## 🛡️ Try-Catch Block

```java
try {
    // Code that might throw exception
    int result = 10 / 0;
} catch (ArithmeticException e) {
    // Handle the exception
    System.out.println("Cannot divide by zero!");
}
System.out.println("Program continues...");  // Still runs!
```

---

## 🎯 Multiple Catch Blocks

Handle different exceptions differently:

```java
try {
    String text = null;
    System.out.println(text.length());  // NullPointerException
    
    int[] arr = {1, 2};
    System.out.println(arr[5]);         // ArrayIndexOutOfBoundsException
    
} catch (NullPointerException e) {
    System.out.println("Null value encountered");
    
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Invalid array index");
    
} catch (Exception e) {
    System.out.println("Some other error: " + e.getMessage());
}
```

**Order matters!** More specific exceptions first, general last.

### Multi-catch (Java 7+):

```java
try {
    // risky code
} catch (IOException | SQLException e) {
    System.out.println("IO or SQL error: " + e.getMessage());
}
```

---

## 🧹 Finally Block

**Always runs** — whether exception occurs or not:

```java
try {
    // risky code
} catch (Exception e) {
    // handle error
} finally {
    // cleanup code — always runs
    System.out.println("Cleanup complete");
}
```

### Common use: Close resources

```java
FileReader reader = null;
try {
    reader = new FileReader("file.txt");
    // read file
} catch (IOException e) {
    System.out.println("Error reading file");
} finally {
    if (reader != null) {
        try {
            reader.close();
        } catch (IOException e) {
            // ignore
        }
    }
}
```

---

## 🔄 Try-With-Resources (Java 7+)

**Better way** to handle resources that need closing:

```java
try (FileReader reader = new FileReader("file.txt");
     BufferedReader br = new BufferedReader(reader)) {
    
    String line = br.readLine();
    System.out.println(line);
    
} catch (IOException e) {
    System.out.println("Error: " + e.getMessage());
}
// Resources automatically closed!
```

**Requirements:** Resource must implement `AutoCloseable` or `Closeable`.

---

## 📊 Exception Hierarchy

```
Throwable
    ├── Error (serious, don't catch)
    │       ├── OutOfMemoryError
    │       └── StackOverflowError
    │
    └── Exception
            ├── RuntimeException (unchecked)
            │       ├── NullPointerException
            │       ├── ArrayIndexOutOfBoundsException
            │       ├── IllegalArgumentException
            │       └── ArithmeticException
            │
            └── Checked Exceptions
                    ├── IOException
                    ├── SQLException
                    └── FileNotFoundException
```

---

## ✅ Checked vs ❌ Unchecked

### Checked Exceptions:

**Must** be handled or declared. Compiler forces you.

```java
// FileNotFoundException is checked — must handle or declare
public void readFile() throws FileNotFoundException {
    FileReader fr = new FileReader("file.txt");
}

// Or handle it:
public void readFile() {
    try {
        FileReader fr = new FileReader("file.txt");
    } catch (FileNotFoundException e) {
        System.out.println("File not found");
    }
}
```

### Unchecked Exceptions:

No requirement to handle. Runtime errors, usually bugs.

```java
// NullPointerException is unchecked — no handling required
public void process(String s) {
    System.out.println(s.length());  // May throw NPE, but compiles
}
```

---

## 🎯 Throwing Exceptions

### Throw an exception:

```java
public void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative: " + age);
    }
    this.age = age;
}
```

### Declare checked exceptions:

```java
public void loadConfig() throws IOException, FileNotFoundException {
    // Code that might throw these
}
```

---

## 🏗️ Custom Exceptions

Create your own exception types:

```java
// Custom exception class
public class InsufficientFundsException extends Exception {
    private final double amount;
    
    public InsufficientFundsException(double amount) {
        super("Insufficient funds: needed " + amount);
        this.amount = amount;
    }
    
    public double getAmount() {
        return amount;
    }
}

// Using it:
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
        throw new InsufficientFundsException(amount);
    }
    balance -= amount;
}

// Handling it:
try {
    account.withdraw(1000);
} catch (InsufficientFundsException e) {
    System.out.println(e.getMessage());
    System.out.println("You need: $" + e.getAmount());
}
```

---

## 🔗 Exception Chaining

Wrap one exception in another:

```java
try {
    loadData();
} catch (SQLException e) {
    throw new DataLoadException("Failed to load data", e);  // Chain
}

// Later:
catch (DataLoadException e) {
    System.out.println("Error: " + e.getMessage());
    System.out.println("Caused by: " + e.getCause());  // Original exception
}
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Catch specific exceptions
try {
    // ...
} catch (FileNotFoundException e) {
    // Handle specifically
}

// Log exception details
catch (Exception e) {
    logger.error("Error processing", e);  // Include exception
}

// Clean up resources with try-with-resources
try (Connection conn = getConnection()) {
    // use connection
}

// Validate early, fail fast
public void process(String data) {
    if (data == null) {
        throw new IllegalArgumentException("data cannot be null");
    }
    // proceed
}

// Use meaningful exception messages
throw new IllegalStateException("Cannot start: server is already running");
```

### ❌ DON'T:

```java
// Don't catch and do nothing (swallow)
try {
    // ...
} catch (Exception e) {
    // Nothing! Silent failure — terrible!
}

// Don't catch Throwable/Error
try {
    // ...
} catch (Throwable t) {  // Too broad!
    // ...
}

// Don't use exceptions for flow control
try {
    int value = array[index];
} catch (ArrayIndexOutOfBoundsException e) {
    // Using exception as if/else — bad!
}
// Better:
if (index >= 0 && index < array.length) {
    int value = array[index];
}

// Don't throw generic Exception
throw new Exception("Error");  // Too vague!
// Better:
throw new IllegalStateException("Specific error message");
```

---

## 🔍 Exception Information

```java
try {
    riskyOperation();
} catch (Exception e) {
    // Get message
    String msg = e.getMessage();
    
    // Get exception type
    String type = e.getClass().getName();
    
    // Get stack trace
    e.printStackTrace();
    
    // Get cause (if chained)
    Throwable cause = e.getCause();
    
    // Get stack trace as array
    StackTraceElement[] trace = e.getStackTrace();
    for (StackTraceElement element : trace) {
        System.out.println(element);
    }
}
```

---

## ✏️ Exercise Instructions

Open `workspace/intermediate/Ex10_Exceptions.java` and complete the TODOs:

1. **Handle ArithmeticException** for division by zero
2. **Handle NumberFormatException** when parsing invalid string to int
3. **Use try-with-resources** to read a file (use StringReader for demo)
4. **Create custom `InvalidAgeException`** and throw it from a validation method
5. **Chain exceptions** — wrap a low-level exception in a higher-level one
6. **Use multi-catch** to handle multiple exceptions the same way

### Hints:
- `Integer.parseInt("abc")` throws NumberFormatException
- StringReader can simulate file reading
- Custom exception should extend Exception (checked) or RuntimeException (unchecked)

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.intermediate;

import java.io.*;

public class Ex10_Exceptions {
    
    public static void main(String[] args) {
        // 1. Handle ArithmeticException
        System.out.println("=== 1. Division ===");
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // 2. Handle NumberFormatException
        System.out.println("\n=== 2. Parse Number ===");
        String[] inputs = {"42", "abc", "100"};
        for (String input : inputs) {
            try {
                int num = Integer.parseInt(input);
                System.out.println("Parsed: " + num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number: " + input);
            }
        }
        
        // 3. Try-with-resources
        System.out.println("\n=== 3. Read with Resources ===");
        String data = "Line 1\nLine 2\nLine 3";
        try (BufferedReader reader = new BufferedReader(new StringReader(data))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
        
        // 4. Custom exception
        System.out.println("\n=== 4. Custom Exception ===");
        try {
            validateAge(25);   // OK
            validateAge(-5);   // Throws
        } catch (InvalidAgeException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        // 5. Exception chaining
        System.out.println("\n=== 5. Exception Chaining ===");
        try {
            loadUserData();
        } catch (DataException e) {
            System.out.println("High-level error: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause().getMessage());
        }
        
        // 6. Multi-catch
        System.out.println("\n=== 6. Multi-catch ===");
        try {
            riskyOperation(1);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Handled: " + e.getClass().getSimpleName());
        }
    }
    
    static int divide(int a, int b) {
        return a / b;
    }
    
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException(age);
        }
        System.out.println("Valid age: " + age);
    }
    
    static void loadUserData() throws DataException {
        try {
            // Simulate low-level error
            throw new IOException("Connection failed");
        } catch (IOException e) {
            // Wrap in higher-level exception
            throw new DataException("Failed to load user data", e);
        }
    }
    
    static void riskyOperation(int mode) {
        if (mode == 1) {
            throw new IllegalArgumentException("Bad argument");
        } else {
            throw new IllegalStateException("Bad state");
        }
    }
}

// Custom exception
class InvalidAgeException extends Exception {
    private final int age;
    
    public InvalidAgeException(int age) {
        super("Age cannot be negative: " + age);
        this.age = age;
    }
    
    public int getAge() {
        return age;
    }
}

// Higher-level exception
class DataException extends Exception {
    public DataException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Try-catch** prevents crashes
2. **Finally** always runs (cleanup)
3. **Try-with-resources** is best for closeable resources
4. **Checked** = must handle, **Unchecked** = runtime bugs
5. **Custom exceptions** add clarity
6. **Never swallow exceptions** silently

---

**Next:** [11_Generics.md](11_Generics.md) — Write type-safe, reusable code
