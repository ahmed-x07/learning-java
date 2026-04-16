package com.learnjava.topics.advanced;

import com.learnjava.core.*;
import com.learnjava.workspace.advanced.Ex13_Threading;

import java.util.List;

/**
 * Topic 13 — Multithreading &amp; Concurrency
 *
 * <p>Covers: Thread creation, Runnable, ExecutorService, synchronized,
 * volatile, atomic variables, CompletableFuture, common pitfalls.
 */
public final class ThreadingTopic extends AbstractTopic {

    @Override public String getId()          { return "advanced_threading"; }
    @Override public String getName()        { return "Multithreading & Concurrency"; }
    @Override public String getDescription() { return "Threads, ExecutorService, synchronized, CompletableFuture"; }
    @Override public Difficulty getDifficulty() { return Difficulty.ADVANCED; }
    @Override public Category getCategory()  { return Category.ADVANCED; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Creating Threads — Three Ways",
                """
                1. Extend Thread — override run()
                2. Implement Runnable — pass to Thread (preferred, more flexible)
                3. Lambda (Runnable is a functional interface) — cleanest syntax

                NEVER call run() directly — that executes on the CURRENT thread!
                Always call start() to create a new thread.""",
                """
                // 1. Extend Thread
                class MyThread extends Thread {
                    @Override public void run() { System.out.println("Thread: " + getName()); }
                }
                new MyThread().start();

                // 2. Runnable
                Thread t = new Thread(() -> System.out.println("Lambda thread!"));
                t.start();""",
                () -> {
                    Thread t = new Thread(() ->
                            System.out.println("  [Thread " + Thread.currentThread().getName() + "] Hello from new thread!"));
                    t.start();
                    try { t.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                    System.out.println("  [Main] Thread finished.");
                }
            ),

            ConceptSection.withDemo(
                "ExecutorService — Managed Thread Pools",
                """
                Creating raw Threads is expensive and uncontrolled.
                ExecutorService manages a POOL of reusable threads.

                  newFixedThreadPool(n)       → exactly n threads
                  newCachedThreadPool()       → grows/shrinks dynamically
                  newSingleThreadExecutor()  → one thread, FIFO queue
                  newScheduledThreadPool(n)  → for scheduled/periodic tasks

                Always shutdown() the executor when done!""",
                """
                ExecutorService exec = Executors.newFixedThreadPool(3);
                for (int i = 1; i <= 5; i++) {
                    final int taskId = i;
                    exec.submit(() -> {
                        System.out.println("Task " + taskId + " on " + Thread.currentThread().getName());
                    });
                }
                exec.shutdown();
                exec.awaitTermination(5, TimeUnit.SECONDS);""",
                () -> {
                    java.util.concurrent.ExecutorService exec =
                            java.util.concurrent.Executors.newFixedThreadPool(2);
                    for (int i = 1; i <= 4; i++) {
                        final int id = i;
                        exec.submit(() -> System.out.println("  Task " + id + " on " + Thread.currentThread().getName()));
                    }
                    exec.shutdown();
                    try { exec.awaitTermination(3, java.util.concurrent.TimeUnit.SECONDS); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                }
            ),

            ConceptSection.withDemo(
                "Race Conditions & synchronized",
                """
                Race condition: two threads read-modify-write the same variable
                concurrently → unpredictable results.

                Fix options:
                  1. synchronized method/block — only one thread at a time
                  2. AtomicInteger/AtomicLong — lock-free atomic operations (faster)
                  3. volatile — ensures visibility across threads (but NOT atomicity)""",
                """
                // Unsafe counter
                class Counter { int count = 0; void inc() { count++; } }

                // Safe with AtomicInteger
                AtomicInteger safe = new AtomicInteger(0);
                // 1000 threads can call safe.incrementAndGet() safely""",
                () -> {
                    java.util.concurrent.atomic.AtomicInteger counter =
                            new java.util.concurrent.atomic.AtomicInteger(0);
                    java.util.concurrent.ExecutorService exec =
                            java.util.concurrent.Executors.newFixedThreadPool(5);
                    for (int i = 0; i < 100; i++) exec.submit(counter::incrementAndGet);
                    exec.shutdown();
                    try { exec.awaitTermination(3, java.util.concurrent.TimeUnit.SECONDS); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                    System.out.println("  Final counter (should be 100): " + counter.get());
                }
            ),

            ConceptSection.withDemo(
                "CompletableFuture — Async Programming",
                """
                CompletableFuture allows async computation with chaining.
                Think of it as a 'promise' — computation runs in background, 
                you chain handlers for when it completes.

                  supplyAsync(supplier)  → run async, produces a value
                  thenApply(fn)          → transform the result
                  thenAccept(consumer)   → consume the result (void)
                  thenCombine(other,fn)  → combine two futures
                  exceptionally(fn)      → handle errors""",
                """
                CompletableFuture<String> future = CompletableFuture
                    .supplyAsync(() -> fetchUser(42))            // runs in ForkJoinPool
                    .thenApply(user -> "Hello, " + user.name)   // transform
                    .thenApply(String::toUpperCase);             // chain

                System.out.println(future.get()); // blocks until done""",
                () -> {
                    java.util.concurrent.CompletableFuture<String> cf =
                            java.util.concurrent.CompletableFuture
                                    .supplyAsync(() -> {
                                        try { Thread.sleep(100); } catch (Exception e) {}
                                        return "Alice";
                                    })
                                    .thenApply(name -> "Hello, " + name)
                                    .thenApply(String::toUpperCase);
                    try {
                        System.out.println("  CompletableFuture result: " + cf.get());
                    } catch (Exception e) {
                        System.out.println("  Error: " + e.getMessage());
                    }
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("advanced_threading_01")
                .title("Concurrency Concepts Quiz")
                .description("Validate your understanding of threads and concurrency pitfalls.")
                .xp(40)
                .hint("Race condition = two threads modifying shared state concurrently without synchronization.")
                .hint("synchronized ensures only ONE thread executes the block at a time.")
                .solution("""
                    1. start() — creates a new thread; run() executes on the current thread
                    2. Race condition
                    3. AtomicInteger or synchronized
                    4. CompletableFuture
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: To actually create a new OS thread, call ___() not run().");
                    String a1 = ui.prompt(sc, "Method name").trim().toLowerCase();
                    if (a1.equals("start")) { ui.success("Correct!"); ok++; }
                    else ui.error("start() — run() executes on the calling thread.");

                    ui.print("\n  Q2: Two threads both do count++ on the same variable without synchronization.");
                    ui.print("      What problem is this called?");
                    String a2 = ui.prompt(sc, "Problem name").trim().toLowerCase();
                    if (a2.contains("race")) { ui.success("Correct! Race condition."); ok++; }
                    else ui.error("Race condition — unpredictable outcome from unsynchronized shared access.");

                    ui.print("\n  Q3: For a simple thread-safe counter, which is better: synchronized or AtomicInteger?");
                    String a3 = ui.prompt(sc, "Answer + brief reason").trim().toLowerCase();
                    if (a3.contains("atomic")) {
                        ui.success("AtomicInteger — lock-free, faster for simple increment operations."); ok++;
                    } else if (a3.contains("synchronized")) {
                        ui.info("Both work! But AtomicInteger is faster for single-variable counters."); ok++;
                    } else ui.error("AtomicInteger is preferred for simple counters (lock-free, faster).");

                    return ok >= 2;
                })
                .build(),

            Exercise.builder()
                .id("advanced_threading_02")
                .title("Thread-Safe Counter + CompletableFuture Chain")
                .description("Implement a safe counter and an async computation pipeline.")
                .xp(100)
                .instruction("Open:  workspace/advanced/Ex13_Threading.java")
                .instruction("Implement ThreadSafeCounter using AtomicInteger.")
                .instruction("Implement fetchAndProcess using CompletableFuture chaining.")
                .hint("AtomicInteger.incrementAndGet() is the atomic equivalent of ++count")
                .hint("CompletableFuture.supplyAsync → thenApply → thenApply chain")
                .solution("""
                    class ThreadSafeCounter {
                        private final AtomicInteger count = new AtomicInteger(0);
                        public void increment()  { count.incrementAndGet(); }
                        public void decrement()  { count.decrementAndGet(); }
                        public int  getCount()   { return count.get(); }
                        public void reset()      { count.set(0); }
                    }
                    public CompletableFuture<String> fetchAndProcess(int userId) {
                        return CompletableFuture
                            .supplyAsync(() -> "User#" + userId)
                            .thenApply(name -> "Processed: " + name)
                            .thenApply(String::toUpperCase);
                    }
                    """)
                .workspaceFile("workspace/advanced/Ex13_Threading.java")
                .workspaceSupplier(Ex13_Threading::new)
                .build()
        );
    }
}
