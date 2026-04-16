# 📦 Topic 9: Collections

> **Difficulty:** Intermediate  
> **Exercise File:** `workspace/intermediate/Ex09_Collections.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Choose the right collection for your needs
- Use List, Set, and Map effectively
- Iterate over collections in multiple ways
- Understand when to use ArrayList vs LinkedList
- Sort and search collections

---

## 📚 Why Collections?

Arrays are limited:
- Fixed size
- No built-in methods for add/remove
- Manual resizing

Collections solve this:
- Dynamic size
- Rich API (add, remove, search, sort)
- Type-safe with generics

---

## 🗂️ Collection Hierarchy

```
Iterable
    └── Collection
            ├── List (ordered, duplicates allowed)
            │       ├── ArrayList
            │       └── LinkedList
            │
            ├── Set (no duplicates)
            │       ├── HashSet
            │       ├── LinkedHashSet
            │       └── TreeSet
            │
            └── Queue
                    └── PriorityQueue

Map (key-value pairs, separate hierarchy)
    ├── HashMap
    ├── LinkedHashMap
    └── TreeMap
```

---

## 📋 List — Ordered Collection

**Characteristics:** Ordered, allows duplicates, index access.

### ArrayList (most common):

```java
List<String> fruits = new ArrayList<>();

// Add elements
fruits.add("Apple");
fruits.add("Banana");
fruits.add("Apple");  // Duplicates OK

// Access by index
String first = fruits.get(0);  // "Apple"

// Modify
fruits.set(1, "Blueberry");

// Remove
fruits.remove("Apple");     // Removes first occurrence
fruits.remove(0);           // Removes by index

// Size
int count = fruits.size();

// Check existence
boolean hasApple = fruits.contains("Apple");
```

### Common List operations:

```java
List<Integer> numbers = new ArrayList<>(List.of(3, 1, 4, 1, 5));

// Sort
Collections.sort(numbers);  // [1, 1, 3, 4, 5]

// Reverse
Collections.reverse(numbers);

// Shuffle
Collections.shuffle(numbers);

// Find min/max
int min = Collections.min(numbers);
int max = Collections.max(numbers);

// Clear all
numbers.clear();
```

---

## 🔵 Set — No Duplicates

**Characteristics:** No duplicates, fast lookup.

### HashSet (fast, unordered):

```java
Set<String> tags = new HashSet<>();

tags.add("java");
tags.add("programming");
tags.add("java");  // Ignored! Already exists

System.out.println(tags.size());  // 2

// Fast lookup
if (tags.contains("java")) {
    System.out.println("Found!");
}
```

### LinkedHashSet (maintains insertion order):

```java
Set<String> orderedTags = new LinkedHashSet<>();
orderedTags.add("first");
orderedTags.add("second");
orderedTags.add("third");

// Iteration follows insertion order:
// first, second, third
```

### TreeSet (sorted):

```java
Set<Integer> sorted = new TreeSet<>();
sorted.add(5);
sorted.add(2);
sorted.add(8);
sorted.add(1);

// Automatically sorted: [1, 2, 5, 8]
```

---

## 🗺️ Map — Key-Value Pairs

**Characteristics:** Keys map to values, keys are unique.

### HashMap (most common):

```java
Map<String, Integer> scores = new HashMap<>();

// Add/update
scores.put("Alice", 95);
scores.put("Bob", 87);
scores.put("Alice", 98);  // Updates Alice's score

// Get value
int aliceScore = scores.get("Alice");  // 98

// Get with default
int charlieScore = scores.getOrDefault("Charlie", 0);  // 0

// Check key/value exists
boolean hasAlice = scores.containsKey("Alice");
boolean has100 = scores.containsValue(100);

// Remove
scores.remove("Bob");

// Size
int count = scores.size();
```

### Iterating Maps:

```java
// Iterate keys
for (String key : scores.keySet()) {
    System.out.println(key);
}

// Iterate values
for (Integer value : scores.values()) {
    System.out.println(value);
}

// Iterate entries (most common)
for (Map.Entry<String, Integer> entry : scores.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}

// Java 8+ forEach
scores.forEach((key, value) -> {
    System.out.println(key + ": " + value);
});
```

---

## 🔄 Iteration Methods

### For-each loop (recommended):

```java
for (String item : list) {
    System.out.println(item);
}
```

### Iterator (for safe removal):

```java
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    String item = it.next();
    if (item.startsWith("A")) {
        it.remove();  // Safe removal during iteration
    }
}
```

### Index-based (when you need index):

```java
for (int i = 0; i < list.size(); i++) {
    System.out.println(i + ": " + list.get(i));
}
```

### Stream forEach:

```java
list.forEach(System.out::println);
```

---

## ⚖️ Choosing the Right Collection

| Need | Use |
|------|-----|
| Ordered list with index access | `ArrayList` |
| Frequent insertions/deletions in middle | `LinkedList` |
| No duplicates, fast lookup | `HashSet` |
| No duplicates, sorted | `TreeSet` |
| No duplicates, insertion order | `LinkedHashSet` |
| Key-value pairs | `HashMap` |
| Key-value, sorted by key | `TreeMap` |
| Key-value, insertion order | `LinkedHashMap` |

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use interface types for flexibility
List<String> items = new ArrayList<>();  // Can swap implementation

// Initialize with capacity if known
List<Integer> bigList = new ArrayList<>(10000);

// Use isEmpty() instead of size() == 0
if (list.isEmpty()) { }

// Use getOrDefault for maps
int count = map.getOrDefault(key, 0);

// Use Set for membership tests
Set<String> validCodes = Set.of("A", "B", "C");
if (validCodes.contains(input)) { }
```

### ❌ DON'T:

```java
// Don't modify collection while iterating (use Iterator.remove())
for (String s : list) {
    if (s.isEmpty()) {
        list.remove(s);  // ConcurrentModificationException!
    }
}

// Don't use raw types
List items = new ArrayList();  // Bad: no type safety

// Don't ignore null keys in HashMap
map.put(null, "value");  // Allowed but confusing

// Don't use LinkedList unless you really need it
// ArrayList is faster for almost everything

// Don't call get() on ArrayList in a loop without caching size
for (int i = 0; i < list.size(); i++) {  // size() called each time
    // ...
}
// Better:
for (int i = 0, n = list.size(); i < n; i++) {
    // ...
}
```

---

## 🛠️ Utility Methods

### Collections class:

```java
// Create immutable lists
List<String> fixed = List.of("A", "B", "C");

// Create mutable copy
List<String> mutable = new ArrayList<>(List.of("A", "B"));

// Sort with comparator
Collections.sort(people, Comparator.comparing(Person::getName));

// Binary search (list must be sorted)
int index = Collections.binarySearch(sortedList, "search");

// Fill
Collections.fill(list, "default");

// Copy
Collections.copy(dest, source);

// Swap
Collections.swap(list, 0, 1);
```

---

## ✏️ Exercise Instructions

Open `workspace/intermediate/Ex09_Collections.java` and complete the TODOs:

1. **Create a List** of student names, add 5 names, print them
2. **Remove duplicates** by converting to Set and back
3. **Create a Map** of student names → grades, add 5 entries
4. **Find the student** with the highest grade
5. **Count word frequency** in a sentence using Map
6. **Sort a list** of integers in descending order

### Sample data:

```
Sentence: "the quick brown fox jumps over the lazy dog the fox"
Expected word count: {the=3, fox=2, quick=1, brown=1, ...}
```

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.intermediate;

import java.util.*;

public class Ex09_Collections {
    
    public static void main(String[] args) {
        // 1. Create list of students
        System.out.println("=== 1. Student List ===");
        List<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Alice");  // Duplicate
        students.add("Diana");
        System.out.println("Students: " + students);
        
        // 2. Remove duplicates
        System.out.println("\n=== 2. Remove Duplicates ===");
        Set<String> uniqueSet = new LinkedHashSet<>(students);
        List<String> uniqueList = new ArrayList<>(uniqueSet);
        System.out.println("Unique: " + uniqueList);
        
        // 3. Student grades map
        System.out.println("\n=== 3. Grades Map ===");
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Alice", 95);
        grades.put("Bob", 87);
        grades.put("Charlie", 92);
        grades.put("Diana", 78);
        grades.put("Eve", 99);
        
        grades.forEach((name, grade) -> 
            System.out.println(name + ": " + grade));
        
        // 4. Find highest grade
        System.out.println("\n=== 4. Highest Grade ===");
        String topStudent = null;
        int maxGrade = Integer.MIN_VALUE;
        
        for (Map.Entry<String, Integer> e : grades.entrySet()) {
            if (e.getValue() > maxGrade) {
                maxGrade = e.getValue();
                topStudent = e.getKey();
            }
        }
        System.out.println("Top student: " + topStudent + " with " + maxGrade);
        
        // 5. Word frequency
        System.out.println("\n=== 5. Word Frequency ===");
        String sentence = "the quick brown fox jumps over the lazy dog the fox";
        Map<String, Integer> wordCount = new HashMap<>();
        
        for (String word : sentence.split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        
        wordCount.forEach((word, count) -> 
            System.out.println(word + ": " + count));
        
        // 6. Sort descending
        System.out.println("\n=== 6. Sort Descending ===");
        List<Integer> numbers = new ArrayList<>(List.of(5, 2, 8, 1, 9, 3));
        System.out.println("Before: " + numbers);
        
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("After:  " + numbers);
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **ArrayList** = default choice for lists
2. **HashSet** = fast duplicate removal and lookup
3. **HashMap** = key-value storage
4. **Use interface types** (`List`, `Set`, `Map`) for flexibility
5. **Use Iterator** for safe removal during iteration
6. **Know your complexity** — ArrayList O(1) access, LinkedList O(n)

---

**Next:** [10_Exceptions.md](10_Exceptions.md) — Handle errors gracefully
