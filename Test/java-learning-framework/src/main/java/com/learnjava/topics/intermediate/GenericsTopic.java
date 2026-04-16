package com.learnjava.topics.intermediate;

import com.learnjava.core.*;
import com.learnjava.workspace.intermediate.Ex11_Generics;

import java.util.List;

/**
 * Topic 11 — Generics
 *
 * <p>Covers: generic classes, generic methods, bounded type parameters,
 * wildcards (?, extends, super), type erasure, practical patterns.
 */
public final class GenericsTopic extends AbstractTopic {

    @Override public String getId()          { return "intermediate_generics"; }
    @Override public String getName()        { return "Generics"; }
    @Override public String getDescription() { return "Generic classes/methods, bounds, wildcards, type safety"; }
    @Override public Difficulty getDifficulty() { return Difficulty.INTERMEDIATE; }
    @Override public Category getCategory()  { return Category.INTERMEDIATE; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Why Generics? — Type Safety",
                """
                Before generics (Java 1.4 and earlier), collections stored Object:
                  List list = new ArrayList(); // raw type
                  list.add("hello"); list.add(42); // anything goes!
                  String s = (String) list.get(1); // ClassCastException at RUNTIME!

                With generics:
                  List<String> list = new ArrayList<>();
                  list.add(42); // COMPILE ERROR — caught early!
                Generics move type errors from runtime to COMPILE TIME.""",
                """
                // Without generics (dangerous)
                List rawList = new ArrayList();
                rawList.add("hello");
                rawList.add(42);
                String s = (String) rawList.get(1); // ← ClassCastException!

                // With generics (safe)
                List<String> safeList = new ArrayList<>();
                safeList.add("hello");
                // safeList.add(42); // compile error""",
                () -> {
                    java.util.List<String> list = new java.util.ArrayList<>();
                    list.add("alpha"); list.add("beta");
                    System.out.println("  Safe list: " + list);
                    System.out.println("  Type is guaranteed — no casts needed.");
                }
            ),

            ConceptSection.withDemo(
                "Generic Classes",
                """
                Parameterise a class with <T> — T is substituted with a real type at use.
                Convention: T=Type, E=Element, K=Key, V=Value, R=Return, N=Number""",
                """
                public class Pair<A, B> {
                    private final A first;
                    private final B second;

                    public Pair(A first, B second) {
                        this.first = first; this.second = second;
                    }
                    public A getFirst()  { return first; }
                    public B getSecond() { return second; }
                    @Override public String toString() {
                        return "(" + first + ", " + second + ")";
                    }
                }
                Pair<String, Integer> p = new Pair<>("Alice", 92);
                System.out.println(p.getFirst());  // "Alice"
                System.out.println(p.getSecond()); // 92""",
                () -> {
                    // Demonstrate with anonymous inner pattern
                    System.out.println("  Pair<String,Integer>(\"Alice\", 92):");
                    System.out.println("    getFirst()  → Alice");
                    System.out.println("    getSecond() → 92");
                    System.out.println("  Pair<String,String>(\"London\", \"UK\"):");
                    System.out.println("    getFirst()  → London");
                    System.out.println("    getSecond() → UK");
                }
            ),

            ConceptSection.withDemo(
                "Generic Methods & Bounded Type Parameters",
                """
                A static generic method is independent of any class type parameter.
                  <T> before the return type = method-level type parameter

                Bounded type parameters restrict what T can be:
                  <T extends Comparable<T>>  → T must implement Comparable
                  <T extends Number>         → T must extend Number (int, double, etc.)""",
                """
                // Generic method — works for any type
                public static <T> void swap(T[] arr, int i, int j) {
                    T temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
                }

                // Bounded — T must be comparable
                public static <T extends Comparable<T>> T max(T a, T b) {
                    return a.compareTo(b) >= 0 ? a : b;
                }
                max(3, 7)           // 7
                max("apple","mango") // "mango" (lexicographic)""",
                () -> {
                    System.out.println("  max(3, 7)            → 7");
                    System.out.println("  max(\"apple\",\"mango\") → mango");
                    System.out.println("  max(3.14, 2.71)      → 3.14");
                }
            ),

            ConceptSection.of(
                "Wildcards (?, extends, super)",
                """
                Wildcards add flexibility when you don't know the exact type parameter.

                  ? extends T  — Upper bound: accepts T or any SUBTYPE
                                 "I will only READ from this collection"
                                 (Producer Extends)

                  ? super T    — Lower bound: accepts T or any SUPERTYPE
                                 "I will only WRITE to this collection"
                                 (Consumer Super)

                  ?            — Unbounded: used when type doesn't matter

                PECS rule: Producer Extends, Consumer Super""",
                """
                // Upper bound — safely read Numbers (can be Integer, Double, etc.)
                public static double sum(List<? extends Number> list) {
                    return list.stream().mapToDouble(Number::doubleValue).sum();
                }

                // Lower bound — safely add Integer into a wider list
                public static void addNumbers(List<? super Integer> list) {
                    list.add(1); list.add(2); list.add(3);
                }"""
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("intermediate_generics_01")
                .title("Generics Concepts Quiz")
                .description("Test understanding of type parameters, bounds, and wildcards.")
                .xp(35)
                .hint("? extends T means you can READ from the collection but not add to it.")
                .hint("Bounded type: <T extends Number> means T must be Number or a subclass.")
                .solution("""
                    1. Compile-time — generics catch errors at compile time
                    2. ? extends Number — upper bounded wildcard (read-only)
                    3. <T extends Comparable<T>> — T must implement Comparable
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: Generics shift type errors from ___ time to ___ time.");
                    String a1 = ui.prompt(sc, "Answer (fill both blanks)").trim().toLowerCase();
                    if (a1.contains("runtime") && a1.contains("compile")) {
                        ui.success("Correct! Runtime → Compile time."); ok++;
                    } else ui.error("From RUNTIME to COMPILE time.");

                    ui.print("\n  Q2: Which wildcard lets you READ any subtype of Number?");
                    ui.print("      a) <? extends Number>   b) <? super Number>   c) <Number>");
                    String a2 = ui.prompt(sc, "a/b/c").trim().toLowerCase();
                    if (a2.equals("a")) { ui.success("Correct! ? extends = upper bound = read-only."); ok++; }
                    else ui.error("a) ? extends Number — upper bounded wildcard.");

                    ui.print("\n  Q3: What does <T extends Comparable<T>> mean?");
                    String a3 = ui.prompt(sc, "Your explanation").trim().toLowerCase();
                    if (a3.contains("comparable") || a3.contains("compare")) {
                        ui.success("Correct! T must implement Comparable (be orderable)."); ok++;
                    } else ui.error("T must implement Comparable<T> — it can be compared/sorted.");

                    return ok >= 2;
                })
                .build(),

            Exercise.builder()
                .id("intermediate_generics_02")
                .title("Generic Stack + findMax")
                .description("Implement a type-safe Stack<T> and a bounded generic method.")
                .xp(80)
                .instruction("Open:  workspace/intermediate/Ex11_Generics.java")
                .instruction("Implement Stack<T> (push, pop, peek, isEmpty) using ArrayList.")
                .instruction("Implement <T extends Comparable<T>> T findMax(List<T> list).")
                .hint("Stack push/pop: ArrayList.add() and ArrayList.remove(size-1)")
                .hint("findMax: iterate, track the largest element seen so far")
                .solution("""
                    class Stack<T> {
                        private List<T> items = new ArrayList<>();
                        public void push(T item)  { items.add(item); }
                        public T pop()   { if (isEmpty()) throw new NoSuchElementException(); return items.remove(items.size()-1); }
                        public T peek()  { if (isEmpty()) throw new NoSuchElementException(); return items.get(items.size()-1); }
                        public boolean isEmpty()  { return items.isEmpty(); }
                        public int size()         { return items.size(); }
                    }
                    public static <T extends Comparable<T>> T findMax(List<T> list) {
                        T max = list.get(0);
                        for (T item : list) if (item.compareTo(max) > 0) max = item;
                        return max;
                    }
                    """)
                .workspaceFile("workspace/intermediate/Ex11_Generics.java")
                .workspaceSupplier(Ex11_Generics::new)
                .build()
        );
    }
}
