# 🏷️ Topic 11: Generics

> **Difficulty:** Intermediate  
> **Exercise File:** `workspace/intermediate/Ex11_Generics.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Create generic classes and methods
- Use bounded type parameters
- Understand wildcards (`?`, `extends`, `super`)
- Avoid common generic pitfalls
- Write type-safe, reusable code

---

## 📚 Why Generics?

### Without generics (dangerous):

```java
List items = new ArrayList();  // Raw type
items.add("Hello");
items.add(123);        // Allowed! No type check

String s = (String) items.get(1);  // ClassCastException at runtime!
```

### With generics (safe):

```java
List<String> items = new ArrayList<>();
items.add("Hello");
// items.add(123);     // Compile error! Only String allowed

String s = items.get(0);  // No cast needed
```

**Generics** = Type safety at compile time.

---

## 📦 Generic Classes

Create a class that works with any type:

```java
public class Box<T> {
    private T content;
    
    public void put(T item) {
        this.content = item;
    }
    
    public T get() {
        return content;
    }
}

// Usage:
Box<String> stringBox = new Box<>();
stringBox.put("Hello");
String s = stringBox.get();

Box<Integer> intBox = new Box<>();
intBox.put(42);
int n = intBox.get();
```

### Multiple type parameters:

```java
public class Pair<K, V> {
    private K key;
    private V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() { return key; }
    public V getValue() { return value; }
}

Pair<String, Integer> age = new Pair<>("Alice", 30);
String name = age.getKey();
int years = age.getValue();
```

---

## 🔧 Generic Methods

A method with its own type parameter:

```java
public class Util {
    // Generic method — <T> before return type
    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.println(item);
        }
    }
    
    // Generic method that returns generic type
    public static <T> T getFirst(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
}

// Usage:
Integer[] nums = {1, 2, 3};
String[] words = {"a", "b", "c"};

Util.printArray(nums);    // Works!
Util.printArray(words);   // Works!

String first = Util.getFirst(List.of("x", "y"));  // Type inferred
```

---

## 📏 Bounded Type Parameters

Restrict what types are allowed:

### Upper bound — `extends`:

```java
// T must be Number or subclass of Number
public class Calculator<T extends Number> {
    private T value;
    
    public Calculator(T value) {
        this.value = value;
    }
    
    public double square() {
        return value.doubleValue() * value.doubleValue();
    }
}

Calculator<Integer> ci = new Calculator<>(5);
Calculator<Double> cd = new Calculator<>(3.5);
// Calculator<String> cs = new Calculator<>("x");  // Error! String not a Number
```

### Multiple bounds:

```java
// T must implement both Comparable AND Serializable
public <T extends Comparable<T> & Serializable> T findMax(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
}
```

---

## ❓ Wildcards

When you don't know or care about the exact type:

### Unbounded wildcard `<?>`:

```java
public void printList(List<?> list) {
    for (Object item : list) {
        System.out.println(item);
    }
}

printList(List.of(1, 2, 3));       // OK
printList(List.of("a", "b", "c")); // OK
```

### Upper bounded `<? extends T>`:

"Something that IS or EXTENDS T" — read-only

```java
// Accept List of Number or any subclass (Integer, Double, etc.)
public double sum(List<? extends Number> numbers) {
    double total = 0;
    for (Number n : numbers) {
        total += n.doubleValue();
    }
    return total;
}

sum(List.of(1, 2, 3));              // List<Integer> — OK
sum(List.of(1.5, 2.5));             // List<Double> — OK
// numbers.add(5);                   // Can't add! Could be List<Double>
```

### Lower bounded `<? super T>`:

"Something that IS or is a SUPERTYPE of T" — write-only

```java
// Accept List of Integer or any superclass (Number, Object)
public void addNumbers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
    list.add(3);
}

List<Object> objects = new ArrayList<>();
List<Number> numbers = new ArrayList<>();
List<Integer> integers = new ArrayList<>();

addNumbers(objects);   // OK
addNumbers(numbers);   // OK
addNumbers(integers);  // OK
```

---

## 📊 PECS Principle

**P**roducer **E**xtends, **C**onsumer **S**uper

| If the collection... | Use |
|---------------------|-----|
| Produces/provides values (read) | `? extends T` |
| Consumes/accepts values (write) | `? super T` |
| Both | Use exact type `T` |

```java
// Producer (read from source)
public void copyFrom(List<? extends Number> source) {
    for (Number n : source) {
        // read from source
    }
}

// Consumer (write to destination)
public void copyTo(List<? super Integer> dest) {
    dest.add(1);  // write to dest
}
```

---

## 🚫 Type Erasure

Generics exist only at **compile time**. At runtime, they're "erased":

```java
// At compile time:
List<String> strings = new ArrayList<>();
List<Integer> ints = new ArrayList<>();

// At runtime, both become:
List strings = new ArrayList();
List ints = new ArrayList();

// This is why you can't do:
// if (obj instanceof List<String>) { }  // Error!
// new T[];                               // Error!
// T.class;                               // Error!
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use diamond operator
List<String> list = new ArrayList<>();  // Type inferred

// Prefer List<T> over T[] for generics
public <T> List<T> combine(List<T> a, List<T> b) { }

// Use bounded wildcards for flexibility
public void process(List<? extends Readable> readers) { }

// Use meaningful type parameter names
class Response<T, E> { }  // T = Type, E = Error
class Map<K, V> { }       // K = Key, V = Value
```

### ❌ DON'T:

```java
// Don't use raw types
List list = new ArrayList();  // Bad! No type safety

// Don't ignore compiler warnings about unchecked casts
@SuppressWarnings("unchecked")  // Be very careful!
List<String> list = (List<String>) obj;

// Don't create arrays of generic types
// T[] arr = new T[10];         // Won't compile
// List<String>[] arr = new List<String>[10];  // Won't compile

// Don't use primitives (use wrappers)
// List<int> nums = new ArrayList<>();  // Error!
List<Integer> nums = new ArrayList<>();  // OK
```

---

## 🔧 Generic Constructors

```java
public class Container<T> {
    private T item;
    
    // Generic constructor
    public <U> Container(U source, Function<U, T> converter) {
        this.item = converter.apply(source);
    }
}

Container<Integer> c = new Container<>("42", Integer::parseInt);
```

---

## 🔗 Inheritance with Generics

```java
class Animal { }
class Dog extends Animal { }

// List<Dog> is NOT a subtype of List<Animal>!
List<Dog> dogs = new ArrayList<>();
// List<Animal> animals = dogs;  // Error!

// Because you could then do:
// animals.add(new Cat());  // Adding cat to dog list!

// Use wildcards for flexibility:
List<? extends Animal> animals = dogs;  // OK, read-only
```

---

## ✏️ Exercise Instructions

Open `workspace/intermediate/Ex11_Generics.java` and complete the TODOs:

1. **Create generic `Stack<T>` class** with `push(T)`, `pop()`, `peek()`, `isEmpty()`
2. **Create generic `swap` method** that swaps two elements in an array
3. **Create `findMax` method** with bounded type `<T extends Comparable<T>>`
4. **Create a method using wildcards** that prints any list
5. **Create `Pair<K, V>` class** with getters and `toString()`
6. **Demonstrate PECS** with producer (extends) and consumer (super) methods

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.intermediate;

import java.util.*;

public class Ex11_Generics {
    
    public static void main(String[] args) {
        // 1. Test Stack
        System.out.println("=== 1. Generic Stack ===");
        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }
        
        // 2. Test swap
        System.out.println("\n=== 2. Generic Swap ===");
        Integer[] nums = {1, 2, 3, 4, 5};
        System.out.println("Before: " + Arrays.toString(nums));
        swap(nums, 0, 4);
        System.out.println("After:  " + Arrays.toString(nums));
        
        // 3. Test findMax
        System.out.println("\n=== 3. Find Max ===");
        List<Integer> numbers = List.of(3, 1, 4, 1, 5, 9);
        System.out.println("Max: " + findMax(numbers));
        
        List<String> words = List.of("apple", "zebra", "mango");
        System.out.println("Max: " + findMax(words));
        
        // 4. Test wildcard method
        System.out.println("\n=== 4. Wildcard Print ===");
        printAny(List.of(1, 2, 3));
        printAny(List.of("a", "b", "c"));
        
        // 5. Test Pair
        System.out.println("\n=== 5. Pair ===");
        Pair<String, Integer> person = new Pair<>("Alice", 30);
        System.out.println(person);
        
        // 6. PECS demo
        System.out.println("\n=== 6. PECS Demo ===");
        List<Integer> ints = new ArrayList<>(List.of(1, 2, 3));
        List<Number> numbers2 = new ArrayList<>();
        
        // Producer extends (read from ints)
        readNumbers(ints);
        
        // Consumer super (write to numbers2)
        writeNumbers(numbers2);
        System.out.println("After writing: " + numbers2);
    }
    
    // 2. Generic swap
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // 3. Bounded type - find max
    public static <T extends Comparable<T>> T findMax(List<T> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Empty list");
        }
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
    
    // 4. Wildcard method
    public static void printAny(List<?> list) {
        System.out.print("Items: ");
        for (Object item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
    
    // 6. PECS - Producer extends
    public static void readNumbers(List<? extends Number> producer) {
        System.out.print("Reading: ");
        for (Number n : producer) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    
    // 6. PECS - Consumer super
    public static void writeNumbers(List<? super Integer> consumer) {
        consumer.add(10);
        consumer.add(20);
        consumer.add(30);
    }
}

// 1. Generic Stack
class Stack<T> {
    private List<T> items = new ArrayList<>();
    
    public void push(T item) {
        items.add(item);
    }
    
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.remove(items.size() - 1);
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return items.get(items.size() - 1);
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
}

// 5. Generic Pair
class Pair<K, V> {
    private final K key;
    private final V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() { return key; }
    public V getValue() { return value; }
    
    @Override
    public String toString() {
        return "Pair{" + key + " = " + value + "}";
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Generics provide type safety** at compile time
2. **`<T extends X>`** bounds what T can be
3. **`<?>` wildcard** = unknown type
4. **PECS**: extends for reading, super for writing
5. **Type erasure** = generics exist only at compile time
6. **No primitive types** — use Integer, not int

---

**Next:** [12_Streams.md](12_Streams.md) — Functional-style data processing
