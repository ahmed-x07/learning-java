package com.learnjava.workspace.intermediate;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.*;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Generics                          ║
 * ║  Topic: Intermediate  |  Difficulty: Intermediate       ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex11_Generics extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex11_Generics().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Generic Stack<T>
    //
    // Implement a LIFO stack using an ArrayList<T> internally.
    //   void push(T item)     → add item on top
    //   T    pop()            → remove and return top; throw NoSuchElementException if empty
    //   T    peek()           → return top without removing; throw NoSuchElementException if empty
    //   boolean isEmpty()     → true if no items
    //   int  size()           → number of items
    //
    // HINT: "top" = the last element added = items.get(items.size()-1)
    // ═══════════════════════════════════════════════════════════════
    static class Stack<T> {
        private final List<T> items = new ArrayList<>();

        public void push(T item) {
            // TODO
        }

        public T pop() {
            // TODO: throw NoSuchElementException if empty
            throw new NoSuchElementException("Stack is empty");
        }

        public T peek() {
            // TODO: throw NoSuchElementException if empty
            throw new NoSuchElementException("Stack is empty");
        }

        public boolean isEmpty() {
            return items.isEmpty(); // correct, no change needed
        }

        public int size() {
            return items.size(); // correct, no change needed
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Generic Pair<A, B>
    //
    // Immutable container for two values of potentially different types.
    //   Constructor: Pair(A first, B second)
    //   A getFirst()
    //   B getSecond()
    //   @Override toString() → "(A, B)"
    //   static <X, Y> Pair<X,Y> of(X x, Y y) → factory method
    // ═══════════════════════════════════════════════════════════════
    static final class Pair<A, B> {
        // TODO: fields, constructor, getters, toString, factory
        private final A first;
        private final B second;

        private Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }
        public A getFirst()  { return first; }
        public B getSecond() { return second; }

        public static <X, Y> Pair<X, Y> of(X x, Y y) {
            // TODO: return new Pair
            return new Pair<>(x, y);
        }

        @Override
        public String toString() {
            return "(" + first + ", " + second + ")"; // TODO: implement
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: Bounded generic method — findMax
    //
    // Return the maximum element in a non-empty list.
    //   - T must be Comparable<T>
    //   - Throw IllegalArgumentException if list is null or empty
    //
    // HINT: <T extends Comparable<T>> T findMax(List<T> list)
    //       Iterate and track the running maximum.
    // ═══════════════════════════════════════════════════════════════
    public <T extends Comparable<T>> T findMax(List<T> list) {
        // TODO: implement
        throw new UnsupportedOperationException("findMax not implemented");
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: Wildcard — sum all Numbers
    //
    // Return the sum of all numbers in the list as a double.
    // The list can contain Integer, Double, Long (all subtypes of Number).
    //
    // HINT: List<? extends Number>  — upper bounded wildcard
    //       Use Number.doubleValue() to get the value from each element
    // ═══════════════════════════════════════════════════════════════
    public double sumNumbers(List<? extends Number> numbers) {
        // TODO: implement
        return 0.0;
    }

    @Override
    public void solve() {

        section("Generic Stack<T>");
        Stack<String> strStack = new Stack<>();
        assertTrue(strStack.isEmpty(), "new stack should be empty");
        strStack.push("a");
        strStack.push("b");
        strStack.push("c");
        assertEquals(3,   strStack.size(), "size after 3 pushes = 3");
        assertEquals("c", strStack.peek(), "peek returns 'c' without removing");
        assertEquals(3,   strStack.size(), "size unchanged after peek");
        assertEquals("c", strStack.pop(),  "pop returns 'c'");
        assertEquals(2,   strStack.size(), "size after pop = 2");
        assertEquals("b", strStack.pop(),  "pop returns 'b'");
        assertEquals("a", strStack.pop(),  "pop returns 'a'");
        assertTrue(strStack.isEmpty(),     "stack empty after all pops");

        // Test NoSuchElementException on empty pop
        try {
            strStack.pop();
            print("FAIL: Should throw NoSuchElementException on empty pop");
        } catch (NoSuchElementException e) {
            print("✓ PASS: NoSuchElementException thrown on empty pop");
        }

        // Test with Integer stack
        Stack<Integer> intStack = new Stack<>();
        intStack.push(1); intStack.push(2); intStack.push(3);
        assertEquals(3, intStack.pop(), "pop from int stack = 3");

        section("Generic Pair<A,B>");
        Pair<String, Integer> pair = Pair.of("Alice", 92);
        assertEquals("Alice", pair.getFirst(),  "first = Alice");
        assertEquals(92,      pair.getSecond(), "second = 92");
        assertContains(pair.toString(), "Alice", "toString contains Alice");
        assertContains(pair.toString(), "92",    "toString contains 92");

        Pair<Double, Boolean> pair2 = Pair.of(3.14, true);
        assertEquals(3.14, pair2.getFirst(),  0.001, "first = 3.14");
        assertTrue(pair2.getSecond(),                 "second = true");

        section("findMax — Bounded Generic Method");
        assertEquals("kiwi",  findMax(List.of("apple", "kiwi", "fig", "mango")), "max string (lexicographic)");
        assertEquals(99,      findMax(List.of(3, 99, 12, 7, 45)), "max integer = 99");
        assertEquals(3.14,    findMax(List.of(1.1, 3.14, 2.72)),  0.001, "max double = 3.14");

        section("sumNumbers — Upper Bounded Wildcard");
        assertEquals(15.0, sumNumbers(List.of(1, 2, 3, 4, 5)),         0.001, "sum ints = 15");
        assertEquals(6.3,  sumNumbers(List.of(1.1, 2.2, 3.0)),         0.001, "sum doubles = 6.3");
        assertEquals(10.5, sumNumbers(List.of(1, 2.5, 3L, 4.0)),       0.001, "mixed types sum = 10.5");
    }
}
