package com.learnjava.workspace.advanced;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Multithreading                    ║
 * ║  Topic: Advanced  |  Difficulty: Advanced               ║
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Ex13_Threading extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex13_Threading().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Thread-Safe Counter using AtomicInteger
    //
    //   increment() → counter + 1
    //   decrement() → counter - 1
    //   getCount()  → current value
    //   reset()     → set to 0
    //
    // HINT: AtomicInteger methods: incrementAndGet(), decrementAndGet(), get(), set(0)
    // ═══════════════════════════════════════════════════════════════
    static class ThreadSafeCounter {
        private final AtomicInteger count = new AtomicInteger(0);

        public void increment() {
            // TODO
        }

        public void decrement() {
            // TODO
        }

        public int getCount() {
            return count.get(); // provided — just use it in increment/decrement
        }

        public void reset() {
            // TODO
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Concurrent counter stress test
    //
    // Use an ExecutorService with 10 threads.
    // Each thread calls counter.increment() 100 times.
    // After all threads finish: counter should be exactly 1000.
    // ═══════════════════════════════════════════════════════════════
    public int runConcurrentIncrement(ThreadSafeCounter counter, int threads, int incrementsPerThread)
            throws InterruptedException {
        // TODO: create ExecutorService, submit tasks, shutdown and await
        return counter.getCount();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: CompletableFuture chain
    //
    // fetchAndProcess(userId):
    //   1. Simulate async user fetch: "User#" + userId    (supplyAsync)
    //   2. Prepend "Processed: "                          (thenApply)
    //   3. Convert to UPPERCASE                            (thenApply)
    //   Result: "PROCESSED: USER#42"
    // ═══════════════════════════════════════════════════════════════
    public CompletableFuture<String> fetchAndProcess(int userId) {
        // TODO: implement chain
        return CompletableFuture.completedFuture("not implemented");
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 4: Async parallel fetch
    //
    // Given two user IDs, fetch both in parallel using CompletableFuture,
    // then combine the results into "user1 + user2".
    // HINT: CompletableFuture.thenCombine(other, (u1, u2) -> ...)
    // ═══════════════════════════════════════════════════════════════
    public CompletableFuture<String> fetchBoth(int userId1, int userId2) {
        // TODO: run both supplyAsync in parallel, combine results
        return CompletableFuture.completedFuture("not implemented");
    }

    @Override
    public void solve() {

        section("Thread-Safe Counter — basic operations");
        ThreadSafeCounter counter = new ThreadSafeCounter();
        assertEquals(0, counter.getCount(), "initial count = 0");
        counter.increment();
        counter.increment();
        counter.increment();
        assertEquals(3, counter.getCount(), "after 3 increments = 3");
        counter.decrement();
        assertEquals(2, counter.getCount(), "after 1 decrement = 2");
        counter.reset();
        assertEquals(0, counter.getCount(), "after reset = 0");

        section("Concurrent stress test — 10 threads × 100 increments = 1000");
        ThreadSafeCounter stressCounter = new ThreadSafeCounter();
        try {
            int result = runConcurrentIncrement(stressCounter, 10, 100);
            assertEquals(1000, result, "concurrent result should be exactly 1000");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            print("Test interrupted");
        }

        section("CompletableFuture chain");
        try {
            String result = fetchAndProcess(42).get(5, TimeUnit.SECONDS);
            assertEquals("PROCESSED: USER#42", result, "chain result should be PROCESSED: USER#42");

            section("Parallel fetch with thenCombine");
            String combined = fetchBoth(1, 2).get(5, TimeUnit.SECONDS);
            assertContains(combined, "User#1", "combined result contains User#1");
            assertContains(combined, "User#2", "combined result contains User#2");

        } catch (Exception e) {
            print("FAIL: " + e.getMessage());
        }
    }
}
