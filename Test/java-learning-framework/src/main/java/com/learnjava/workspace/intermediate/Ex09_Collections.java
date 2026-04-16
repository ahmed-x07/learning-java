package com.learnjava.workspace.intermediate;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.*;
import java.util.stream.*;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Collections Framework             ║
 * ║  Topic: Intermediate  |  Difficulty: Intermediate       ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex09_Collections extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex09_Collections().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // EXERCISE 1 — Word Frequency Counter
    //
    // Given a text string, return a Map<String, Integer> counting
    // how many times each word appears (case-insensitive, split on whitespace).
    //
    // Example: "hello world hello java" → {hello=2, world=1, java=1}
    //
    // HINT: Split on "\\s+" (one or more whitespace).
    //       Use map.getOrDefault(word, 0) + 1 pattern.
    //       Lowercase each word to count case-insensitively.
    // ═══════════════════════════════════════════════════════════════
    public Map<String, Integer> wordFrequency(String text) {
        // TODO: implement
        return new HashMap<>();
    }

    // ═══════════════════════════════════════════════════════════════
    // EXERCISE 2 — Top N Students
    //
    // Given grades Map<String, Integer> (name → score), return
    // a Map<String, Integer> of the top n students sorted by score DESC.
    // If n >= map size, return all (still sorted).
    //
    // HINT: Sort the entrySet by value descending, limit to n, collect to LinkedHashMap
    // ═══════════════════════════════════════════════════════════════
    public Map<String, Integer> topStudents(Map<String, Integer> grades, int n) {
        // TODO: implement using streams
        return new LinkedHashMap<>();
    }

    // ═══════════════════════════════════════════════════════════════
    // EXERCISE 3 — Remove Duplicates Preserving Order
    //
    // Given a List<String>, return a new list with duplicates removed,
    // preserving the order of first occurrence.
    //
    // HINT: LinkedHashSet preserves insertion order AND removes duplicates.
    // ═══════════════════════════════════════════════════════════════
    public List<String> removeDuplicates(List<String> list) {
        // TODO: implement  (one line with LinkedHashSet)
        return new ArrayList<>();
    }

    // ═══════════════════════════════════════════════════════════════
    // EXERCISE 4 — Group by Category
    //
    // Given a List<String> of "name:category" strings,
    // return Map<String, List<String>> grouping names by category.
    //
    // Example: ["Alice:Eng", "Bob:HR", "Carol:Eng"] →
    //   {"Eng": ["Alice","Carol"], "HR": ["Bob"]}
    // ═══════════════════════════════════════════════════════════════
    public Map<String, List<String>> groupByCategory(List<String> entries) {
        // TODO: split each entry on ":", group in Map
        return new HashMap<>();
    }

    @Override
    public void solve() {

        section("Exercise 1: Word Frequency");
        Map<String, Integer> freq = wordFrequency("the quick brown fox jumps over the lazy dog the");
        assertEquals(3, freq.get("the"),   "the → 3");
        assertEquals(1, freq.get("fox"),   "fox → 1");
        assertEquals(1, freq.get("lazy"),  "lazy → 1");
        assertEquals(9, freq.size(),       "9 unique words");

        Map<String, Integer> caseTest = wordFrequency("Java java JAVA");
        assertEquals(3, caseTest.get("java"), "case-insensitive count: java = 3");

        section("Exercise 2: Top Students");
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Alice",  92);
        grades.put("Bob",    88);
        grades.put("Carol",  95);
        grades.put("Dave",   79);
        grades.put("Eve",    85);

        Map<String, Integer> top3 = topStudents(grades, 3);
        assertEquals(3, top3.size(), "top 3 has 3 entries");
        // Carol (95) should be first
        assertEquals("Carol", top3.keySet().iterator().next(), "Carol is first (95)");
        assertTrue(new ArrayList<>(top3.keySet()).get(0).equals("Carol"), "Carol tops the list");

        section("Exercise 3: Remove Duplicates (preserve order)");
        List<String> withDups = List.of("banana", "apple", "banana", "cherry", "apple", "date");
        List<String> unique = removeDuplicates(withDups);
        assertEquals(4, unique.size(),    "4 unique items");
        assertEquals("banana", unique.get(0), "first item is banana (first occurrence)");
        assertEquals("date",   unique.get(3), "last item is date");

        section("Exercise 4: Group by Category");
        List<String> entries = List.of("Alice:Eng", "Bob:HR", "Carol:Eng", "Dave:HR", "Eve:Eng");
        Map<String, List<String>> grouped = groupByCategory(entries);
        assertEquals(2, grouped.size(), "2 categories: Eng and HR");
        assertEquals(3, grouped.get("Eng").size(), "3 engineers: Alice, Carol, Eve");
        assertEquals(2, grouped.get("HR").size(),  "2 HR: Bob, Dave");
        assertTrue(grouped.get("Eng").contains("Alice"), "Eng group contains Alice");
    }
}
