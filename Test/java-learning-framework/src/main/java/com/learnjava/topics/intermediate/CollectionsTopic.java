package com.learnjava.topics.intermediate;

import com.learnjava.core.*;
import com.learnjava.workspace.intermediate.Ex09_Collections;

import java.util.*;
import java.util.List;

/**
 * Topic 9 — Collections Framework
 *
 * <p>Covers: List (ArrayList, LinkedList), Set (HashSet, TreeSet), Map (HashMap, TreeMap),
 * Queue/Deque, Collections utility class, iteration patterns, choosing the right collection.
 */
public final class CollectionsTopic extends AbstractTopic {

    @Override public String getId()          { return "intermediate_collections"; }
    @Override public String getName()        { return "Collections Framework"; }
    @Override public String getDescription() { return "List, Set, Map, Queue — choose the right tool"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.INTERMEDIATE; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "List — Ordered, Allows Duplicates",
                """
                List maintains INSERTION ORDER and allows duplicates.
                  • ArrayList  → fast random access (index-based), backed by array
                  • LinkedList → fast insert/delete at ends, O(n) random access
                  • Rule of thumb: use ArrayList unless frequent insertions at middle/front""",
                """
                List<String> names = new ArrayList<>();
                names.add("Alice");
                names.add("Bob");
                names.add("Alice");  // duplicate OK
                names.get(0);        // "Alice" — O(1)
                names.remove("Bob");
                Collections.sort(names);""",
                () -> {
                    List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Alice", "Carol"));
                    System.out.println("  List: " + names);
                    System.out.println("  get(0): " + names.get(0));
                    System.out.println("  contains(\"Alice\"): " + names.contains("Alice"));
                    Collections.sort(names);
                    System.out.println("  After sort: " + names);
                    System.out.println("  size: " + names.size());
                }
            ),

            ConceptSection.withDemo(
                "Set — Unique Elements, No Index",
                """
                Set stores UNIQUE elements (no duplicates).
                  • HashSet  → O(1) add/remove/contains, NO guaranteed order
                  • TreeSet  → sorted order, O(log n) operations
                  • LinkedHashSet → insertion order preserved, O(1) operations
                Use Set when uniqueness matters more than order/position.""",
                """
                Set<String> tags = new HashSet<>();
                tags.add("java");
                tags.add("oop");
                tags.add("java");  // ignored — duplicate
                System.out.println(tags.size()); // 2

                // Remove duplicates from a List:
                List<Integer> nums = List.of(1,2,2,3,3,3,4);
                Set<Integer> unique = new LinkedHashSet<>(nums); // preserves order""",
                () -> {
                    Set<String> tags = new HashSet<>(Set.of("java", "oop", "java"));
                    System.out.println("  HashSet size (added 'java' twice): " + tags.size());
                    List<Integer> nums = java.util.Arrays.asList(1,2,2,3,3,3,4);
                    Set<Integer> unique = new LinkedHashSet<>(nums);
                    System.out.println("  Remove dedup from [1,2,2,3,3,3,4]: " + unique);
                }
            ),

            ConceptSection.withDemo(
                "Map — Key-Value Pairs",
                """
                Map stores key → value pairs. Keys are UNIQUE; values may repeat.
                  • HashMap    → O(1) get/put/remove, unordered
                  • TreeMap    → sorted by key, O(log n)
                  • LinkedHashMap → insertion order, O(1)
                Common patterns: frequency counting, caching, lookup tables.""",
                """
                Map<String, Integer> scores = new HashMap<>();
                scores.put("Alice", 92);
                scores.put("Bob",   85);
                scores.put("Alice", 95);  // overwrites 92

                scores.get("Alice");          // 95
                scores.getOrDefault("Dave", 0); // 0 (safe)
                scores.containsKey("Bob");    // true

                // Iterate entries
                for (Map.Entry<String,Integer> e : scores.entrySet()) {
                    System.out.println(e.getKey() + " → " + e.getValue());
                }""",
                () -> {
                    Map<String, Integer> scores = new LinkedHashMap<>();
                    scores.put("Alice", 92); scores.put("Bob", 85); scores.put("Carol", 98);
                    System.out.println("  Map: " + scores);
                    System.out.println("  get(\"Alice\"): " + scores.get("Alice"));
                    System.out.println("  getOrDefault(\"Dave\",0): " + scores.getOrDefault("Dave", 0));
                    String max = Collections.max(scores.entrySet(), Map.Entry.comparingByValue()).getKey();
                    System.out.println("  highest scorer: " + max);
                }
            ),

            ConceptSection.withDemo(
                "Choosing the Right Collection",
                """
                  Need to...                         Use
                  ─────────────────────────────────────────
                  Access by index, allow dupes    → ArrayList
                  Fast add/remove at both ends    → LinkedList / ArrayDeque
                  Guarantee uniqueness            → HashSet
                  Uniqueness + sorted order       → TreeSet
                  Key→value lookup                → HashMap
                  Key→value, sorted keys          → TreeMap
                  FIFO queue                      → ArrayDeque (or LinkedList)
                  LIFO stack                      → ArrayDeque.push/pop""",
                null,
                () -> {
                    System.out.println("  ArrayDeque as stack:");
                    java.util.ArrayDeque<String> stack = new java.util.ArrayDeque<>();
                    stack.push("first"); stack.push("second"); stack.push("third");
                    while (!stack.isEmpty()) System.out.println("    pop: " + stack.pop());
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("intermediate_collections_01")
                .title("Collection Selection Quiz")
                .description("Pick the best collection type for each scenario.")
                .xp(30)
                .hint("HashMap is the default Map. Use TreeMap when you need sorted keys.")
                .hint("ArrayDeque is the modern replacement for both Stack and LinkedList as queue.")
                .solution("""
                    1. HashMap (fast lookups, don't need sorted keys)
                    2. TreeSet (unique, sorted order)
                    3. ArrayDeque / LinkedList as queue (FIFO)
                    4. ArrayList (ordered, indexed, duplicates ok)
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    String[][] qa = {
                        {"Store user settings (key = setting name, value = setting value). Fast lookup needed.", "map|hashmap"},
                        {"Store a list of unique tags sorted alphabetically.", "treeset"},
                        {"Process print jobs in order they arrive (first in, first out).", "queue|deque|linkedlist|arraydeque"},
                        {"Store a student grade history — order matters, duplicates allowed.", "list|arraylist"}
                    };
                    for (String[] pair : qa) {
                        ui.print("\n  Scenario: " + pair[0]);
                        String ans = ui.prompt(sc, "Best collection").trim().toLowerCase();
                        if (ans.matches(".*(" + pair[1] + ").*")) {
                            ui.success("Good choice!"); ok++;
                        } else ui.warn("Acceptable answer includes: " + pair[1].replace("|", " or "));
                    }
                    return ok >= 3;
                })
                .build(),

            Exercise.builder()
                .id("intermediate_collections_02")
                .title("Word Frequency Counter + Grade Tracker")
                .description("Solve two real-world data problems using Collections.")
                .xp(80)
                .instruction("Open:  workspace/intermediate/Ex09_Collections.java")
                .instruction("Implement wordFrequency(text) and topStudents(grades, n).")
                .hint("wordFrequency: split on spaces, use Map<String,Integer>, getOrDefault trick")
                .hint("topStudents: sort the Map entries by value descending, take first n")
                .solution("""
                    // wordFrequency
                    Map<String, Integer> freq = new HashMap<>();
                    for (String word : text.split("\\\\s+")) {
                        freq.put(word, freq.getOrDefault(word, 0) + 1);
                    }
                    return freq;

                    // topStudents — sort Map by value desc, limit to n
                    return grades.entrySet().stream()
                        .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
                        .limit(n)
                        .collect(java.util.stream.Collectors.toMap(
                            Map.Entry::getKey, Map.Entry::getValue,
                            (a,b)->a, LinkedHashMap::new));
                    """)
                .workspaceFile("workspace/intermediate/Ex09_Collections.java")
                .workspaceSupplier(Ex09_Collections::new)
                .build()
        );
    }
}
