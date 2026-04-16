# 🌊 Topic 12: Streams

> **Difficulty:** Advanced  
> **Exercise File:** `workspace/advanced/Ex12_Streams.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Process collections with the Stream API
- Chain filter, map, and reduce operations
- Collect results into lists, maps, and groups
- Use parallel streams for performance
- Replace loops with declarative pipelines

---

## 📚 What are Streams?

Streams = **Declarative data processing pipelines**.

### Without streams (imperative):

```java
List<String> names = List.of("Alice", "Bob", "Charlie", "Diana");
List<String> result = new ArrayList<>();

for (String name : names) {
    if (name.length() > 4) {
        result.add(name.toUpperCase());
    }
}
```

### With streams (declarative):

```java
List<String> result = names.stream()
    .filter(name -> name.length() > 4)
    .map(String::toUpperCase)
    .collect(Collectors.toList());
// ["ALICE", "CHARLIE", "DIANA"]
```

---

## 🏗️ Stream Pipeline Structure

```
Source → Intermediate Operations → Terminal Operation
             (lazy, chainable)        (triggers execution)
```

```java
list.stream()           // Source
    .filter(...)        // Intermediate
    .map(...)           // Intermediate
    .sorted()           // Intermediate
    .collect(...);      // Terminal (executes everything)
```

---

## 🔄 Creating Streams

```java
// From collection
List<String> list = List.of("a", "b", "c");
Stream<String> s1 = list.stream();

// From array
String[] arr = {"x", "y", "z"};
Stream<String> s2 = Arrays.stream(arr);

// From values
Stream<Integer> s3 = Stream.of(1, 2, 3, 4, 5);

// Generate infinite stream
Stream<Double> randoms = Stream.generate(Math::random);
Stream<Integer> counting = Stream.iterate(0, n -> n + 1);

// Range of numbers
IntStream range = IntStream.range(1, 10);      // 1-9
IntStream rangeClosed = IntStream.rangeClosed(1, 10);  // 1-10
```

---

## 🔍 Intermediate Operations

### `filter()` — Keep matching elements:

```java
List<Integer> evens = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```

### `map()` — Transform each element:

```java
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList());
```

### `flatMap()` — Flatten nested streams:

```java
List<List<Integer>> nested = List.of(
    List.of(1, 2), 
    List.of(3, 4)
);

List<Integer> flat = nested.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.toList());
// [1, 2, 3, 4]
```

### `sorted()` — Sort elements:

```java
// Natural order
list.stream().sorted()

// Custom comparator
list.stream().sorted(Comparator.comparing(Person::getAge))

// Reversed
list.stream().sorted(Comparator.reverseOrder())
```

### `distinct()` — Remove duplicates:

```java
List<Integer> unique = Stream.of(1, 1, 2, 2, 3)
    .distinct()
    .collect(Collectors.toList());
// [1, 2, 3]
```

### `limit()` and `skip()`:

```java
Stream.of(1, 2, 3, 4, 5)
    .skip(2)      // Skip first 2
    .limit(2)     // Take next 2
    .forEach(System.out::println);
// Output: 3, 4
```

### `peek()` — Debug (don't modify):

```java
list.stream()
    .peek(x -> System.out.println("Processing: " + x))
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

---

## ⏹️ Terminal Operations

### `collect()` — Gather results:

```java
// To List
List<String> list = stream.collect(Collectors.toList());

// To Set
Set<String> set = stream.collect(Collectors.toSet());

// To Map
Map<String, Integer> map = people.stream()
    .collect(Collectors.toMap(
        Person::getName,    // Key
        Person::getAge      // Value
    ));

// Joining strings
String joined = words.stream()
    .collect(Collectors.joining(", "));
// "a, b, c"
```

### `forEach()` — Side effects:

```java
list.stream().forEach(System.out::println);
// Or simply:
list.forEach(System.out::println);
```

### `reduce()` — Combine elements:

```java
// Sum
int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);

// Or:
int sum = numbers.stream()
    .reduce(0, Integer::sum);

// Max
Optional<Integer> max = numbers.stream()
    .reduce(Integer::max);

// Concatenate
String combined = words.stream()
    .reduce("", (a, b) -> a + b);
```

### `count()`, `min()`, `max()`:

```java
long count = stream.count();
Optional<Integer> max = stream.max(Comparator.naturalOrder());
Optional<Integer> min = stream.min(Comparator.naturalOrder());
```

### `anyMatch()`, `allMatch()`, `noneMatch()`:

```java
boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
boolean allPositive = numbers.stream().allMatch(n -> n > 0);
boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
```

### `findFirst()`, `findAny()`:

```java
Optional<String> first = stream.findFirst();
Optional<String> any = stream.findAny();  // Faster for parallel
```

---

## 📊 Grouping and Partitioning

### `groupingBy()`:

```java
Map<String, List<Person>> byCity = people.stream()
    .collect(Collectors.groupingBy(Person::getCity));
// {"NYC": [Alice, Bob], "LA": [Charlie]}

// Group and count
Map<String, Long> countByCity = people.stream()
    .collect(Collectors.groupingBy(
        Person::getCity,
        Collectors.counting()
    ));
```

### `partitioningBy()`:

```java
Map<Boolean, List<Integer>> evenOdd = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
// {true: [2, 4], false: [1, 3, 5]}
```

---

## 🔢 Primitive Streams

Avoid boxing overhead:

```java
IntStream ints = IntStream.of(1, 2, 3);
LongStream longs = LongStream.range(1, 100);
DoubleStream doubles = DoubleStream.of(1.5, 2.5);

// Stats
IntSummaryStatistics stats = IntStream.of(1, 2, 3, 4, 5)
    .summaryStatistics();
    
System.out.println("Sum: " + stats.getSum());
System.out.println("Avg: " + stats.getAverage());
System.out.println("Max: " + stats.getMax());
```

---

## ⚡ Parallel Streams

Process elements in parallel:

```java
// Create parallel stream
list.parallelStream()
    .filter(...)
    .map(...)
    .collect(Collectors.toList());

// Or convert existing stream
list.stream()
    .parallel()
    .filter(...)
```

### When to use:
- ✅ Large data sets (10,000+ elements)
- ✅ Independent operations
- ✅ CPU-intensive processing
- ❌ Small collections (overhead not worth it)
- ❌ Order-dependent operations
- ❌ Shared mutable state

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Chain operations fluently
result = stream
    .filter(...)
    .map(...)
    .collect(...);

// Use method references when clear
.map(String::toUpperCase)
.filter(Objects::nonNull)

// Handle Optional properly
stream.findFirst()
    .ifPresent(System.out::println);

// Use specialized streams for primitives
IntStream.range(1, 100).sum();
```

### ❌ DON'T:

```java
// Don't reuse streams
Stream<String> s = list.stream();
s.forEach(System.out::println);
s.count();  // IllegalStateException!

// Don't modify source during stream
list.stream()
    .forEach(item -> list.remove(item));  // ConcurrentModificationException!

// Don't use parallel for everything
smallList.parallelStream()  // Overhead exceeds benefit

// Don't use streams for simple iterations
list.stream().forEach(System.out::println);  // Overkill
list.forEach(System.out::println);           // Better
```

---

## 🔄 Common Patterns

### Transform and collect:

```java
List<String> upperNames = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### Filter and find:

```java
Person adult = people.stream()
    .filter(p -> p.getAge() >= 18)
    .findFirst()
    .orElse(null);
```

### Group and aggregate:

```java
Map<String, Double> avgAgeByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingInt(Employee::getAge)
    ));
```

### Flatten nested data:

```java
List<Order> allOrders = customers.stream()
    .flatMap(c -> c.getOrders().stream())
    .collect(Collectors.toList());
```

---

## ✏️ Exercise Instructions

Open `workspace/advanced/Ex12_Streams.java` and complete the TODOs:

1. **Filter and map**: Get names of people over 18, uppercase
2. **Sum numbers**: Calculate sum using reduce
3. **Find max**: Find person with highest salary
4. **Group by**: Group people by city
5. **Count frequency**: Count occurrences of each word in a list
6. **Flatten**: Combine lists of numbers into one sorted list
7. **Statistics**: Get min, max, average of numbers

### Sample data:

```java
List<Person> people = List.of(
    new Person("Alice", 25, "NYC"),
    new Person("Bob", 17, "LA"),
    new Person("Charlie", 30, "NYC")
);
```

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.advanced;

import java.util.*;
import java.util.stream.*;

public class Ex12_Streams {
    
    public static void main(String[] args) {
        List<Person> people = List.of(
            new Person("Alice", 25, "NYC", 50000),
            new Person("Bob", 17, "LA", 0),
            new Person("Charlie", 30, "NYC", 75000),
            new Person("Diana", 35, "LA", 80000),
            new Person("Eve", 22, "NYC", 45000)
        );
        
        // 1. Filter and map: adults' names uppercase
        System.out.println("=== 1. Adults (Uppercase) ===");
        List<String> adultNames = people.stream()
            .filter(p -> p.age >= 18)
            .map(p -> p.name.toUpperCase())
            .collect(Collectors.toList());
        System.out.println(adultNames);
        
        // 2. Sum using reduce
        System.out.println("\n=== 2. Sum Salaries ===");
        int totalSalary = people.stream()
            .map(p -> p.salary)
            .reduce(0, Integer::sum);
        System.out.println("Total: $" + totalSalary);
        
        // 3. Find max salary
        System.out.println("\n=== 3. Highest Earner ===");
        people.stream()
            .max(Comparator.comparingInt(p -> p.salary))
            .ifPresent(p -> System.out.println(p.name + ": $" + p.salary));
        
        // 4. Group by city
        System.out.println("\n=== 4. Group by City ===");
        Map<String, List<Person>> byCity = people.stream()
            .collect(Collectors.groupingBy(p -> p.city));
        byCity.forEach((city, residents) -> {
            System.out.println(city + ": " + 
                residents.stream().map(p -> p.name).collect(Collectors.toList()));
        });
        
        // 5. Word frequency
        System.out.println("\n=== 5. Word Frequency ===");
        List<String> words = List.of("apple", "banana", "apple", "cherry", "banana", "apple");
        Map<String, Long> frequency = words.stream()
            .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
        frequency.forEach((word, count) -> 
            System.out.println(word + ": " + count));
        
        // 6. Flatten and sort
        System.out.println("\n=== 6. Flatten Lists ===");
        List<List<Integer>> nested = List.of(
            List.of(3, 1, 4),
            List.of(1, 5, 9),
            List.of(2, 6, 5)
        );
        List<Integer> flattened = nested.stream()
            .flatMap(List::stream)
            .sorted()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Flattened & sorted: " + flattened);
        
        // 7. Statistics
        System.out.println("\n=== 7. Statistics ===");
        IntSummaryStatistics stats = people.stream()
            .filter(p -> p.salary > 0)
            .mapToInt(p -> p.salary)
            .summaryStatistics();
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: $" + stats.getSum());
        System.out.println("Min: $" + stats.getMin());
        System.out.println("Max: $" + stats.getMax());
        System.out.println("Avg: $" + String.format("%.2f", stats.getAverage()));
    }
}

class Person {
    String name;
    int age;
    String city;
    int salary;
    
    Person(String name, int age, String city, int salary) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.salary = salary;
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Streams = declarative pipelines** — what, not how
2. **Intermediate ops are lazy** — nothing happens until terminal op
3. **Streams are single-use** — can't reuse after terminal op
4. **Use `collect()`** for most result gathering
5. **Parallel for large datasets** — not small ones
6. **Method references** when clearer than lambdas

---

**Next:** [13_Threading.md](13_Threading.md) — Run tasks concurrently
