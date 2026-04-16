# 🧵 Topic 13: Threading & Concurrency

> **Difficulty:** Advanced  
> **Exercise File:** `workspace/advanced/Ex13_Threading.java`

---

## 🎯 Learning Goals

By the end of this topic, you will be able to:
- Create and manage threads
- Synchronize shared resources
- Use thread-safe collections
- Work with ExecutorService for thread pools
- Understand common concurrency patterns

---

## 📚 What is Concurrency?

**Concurrency** = Multiple tasks making progress at the same time.  
**Parallelism** = Multiple tasks actually running simultaneously.

```
Single Thread:    [Task A]→[Task B]→[Task C]
Concurrent:       [Task A]→[Task B]→[Task A]→[Task C]→[Task B]→...
Parallel:         [Task A]    [Task B]    [Task C]
                  (CPU 1)     (CPU 2)     (CPU 3)
```

---

## 🏃 Creating Threads

### Method 1: Extend Thread class

```java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread running: " + getName());
    }
}

MyThread t = new MyThread();
t.start();  // NOT run()!
```

### Method 2: Implement Runnable (preferred)

```java
class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Task running");
    }
}

Thread t = new Thread(new MyTask());
t.start();
```

### Method 3: Lambda (most concise)

```java
Thread t = new Thread(() -> {
    System.out.println("Lambda thread running");
});
t.start();
```

---

## 🔧 Thread Lifecycle

```
NEW → RUNNABLE → RUNNING → (BLOCKED/WAITING) → TERMINATED
      start()    scheduled   wait/sync          run() ends
```

### Basic thread control:

```java
Thread t = new Thread(() -> {
    for (int i = 0; i < 5; i++) {
        System.out.println(i);
        try {
            Thread.sleep(1000);  // Pause 1 second
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
});

t.start();               // Start thread
t.join();                // Wait for thread to finish
t.interrupt();           // Request interruption
boolean alive = t.isAlive();  // Check if running
```

---

## ⚠️ The Problem: Race Conditions

When multiple threads access shared data unsafely:

```java
class Counter {
    private int count = 0;
    
    public void increment() {
        count++;  // NOT atomic! Read → Increment → Write
    }
    
    public int getCount() {
        return count;
    }
}

Counter c = new Counter();
// Run 1000 increments in 10 threads
// Expected: 10000
// Actual: Something less! (race condition)
```

---

## 🔒 Synchronization

### Method 1: `synchronized` keyword

```java
class SafeCounter {
    private int count = 0;
    
    public synchronized void increment() {  // Only one thread at a time
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
}
```

### Method 2: Synchronized block (finer control)

```java
class BankAccount {
    private double balance;
    private final Object lock = new Object();
    
    public void transfer(double amount) {
        synchronized (lock) {
            balance += amount;
        }
    }
}
```

### Method 3: Atomic classes (best for counters)

```java
import java.util.concurrent.atomic.AtomicInteger;

class AtomicCounter {
    private AtomicInteger count = new AtomicInteger(0);
    
    public void increment() {
        count.incrementAndGet();  // Thread-safe!
    }
    
    public int getCount() {
        return count.get();
    }
}
```

---

## 🏊 Thread Pools (ExecutorService)

**Don't create threads manually** — use a pool:

```java
// Create thread pool
ExecutorService executor = Executors.newFixedThreadPool(4);

// Submit tasks
for (int i = 0; i < 10; i++) {
    final int taskId = i;
    executor.submit(() -> {
        System.out.println("Task " + taskId + " on " + Thread.currentThread().getName());
    });
}

// Shutdown when done
executor.shutdown();
executor.awaitTermination(1, TimeUnit.MINUTES);
```

### Pool types:

| Pool | Description |
|------|-------------|
| `newFixedThreadPool(n)` | Fixed number of threads |
| `newCachedThreadPool()` | Grows/shrinks automatically |
| `newSingleThreadExecutor()` | One thread, queued tasks |
| `newScheduledThreadPool(n)` | For delayed/periodic tasks |

---

## 🔮 Future & Callable

Get results from async tasks:

```java
ExecutorService executor = Executors.newFixedThreadPool(4);

// Submit Callable (returns result)
Future<Integer> future = executor.submit(() -> {
    Thread.sleep(1000);
    return 42;
});

// Do other work...

// Get result (blocks until ready)
Integer result = future.get();  // 42

// Or with timeout:
Integer result = future.get(2, TimeUnit.SECONDS);
```

### Check status:

```java
future.isDone();      // Completed?
future.isCancelled(); // Cancelled?
future.cancel(true);  // Try to cancel
```

---

## 📦 Thread-Safe Collections

### Use concurrent collections:

```java
// Instead of HashMap
ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

// Instead of ArrayList
CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

// Instead of HashSet
ConcurrentHashMap.newKeySet();

// Thread-safe queue
BlockingQueue<String> queue = new LinkedBlockingQueue<>();
```

### Making existing collections thread-safe:

```java
List<String> syncList = Collections.synchronizedList(new ArrayList<>());
Map<String, Integer> syncMap = Collections.synchronizedMap(new HashMap<>());
```

---

## 🔄 CompletableFuture (Modern Async)

Java 8+ way to compose async operations:

```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> fetchData())           // Run async
    .thenApply(data -> process(data))         // Transform
    .thenApply(result -> format(result))      // Transform again
    .exceptionally(ex -> "Error: " + ex);     // Handle errors

// Chain multiple async operations
CompletableFuture<Void> all = CompletableFuture.allOf(
    fetchUser(),
    fetchOrders(),
    fetchReviews()
);
```

---

## ⚠️ Common Pitfalls

### 1. Deadlock:

```java
// Thread 1
synchronized (lockA) {
    synchronized (lockB) { }  // Waits for B
}

// Thread 2
synchronized (lockB) {
    synchronized (lockA) { }  // Waits for A — DEADLOCK!
}
```

**Fix:** Always acquire locks in the same order.

### 2. Race condition:

```java
if (map.containsKey(key)) {
    map.get(key).process();  // Another thread might remove key!
}

// Fix: Use atomic operations
map.computeIfPresent(key, (k, v) -> { v.process(); return v; });
```

### 3. Forgetting volatile:

```java
// Without volatile, threads may cache this
private volatile boolean running = true;

while (running) {
    // work
}
```

---

## ✅ Do's and Don'ts

### ✅ DO:

```java
// Use ExecutorService, not raw threads
ExecutorService executor = Executors.newFixedThreadPool(4);

// Always shutdown executors
try {
    executor.shutdown();
    executor.awaitTermination(10, TimeUnit.SECONDS);
} finally {
    executor.shutdownNow();
}

// Use concurrent collections
ConcurrentHashMap<K, V> map = new ConcurrentHashMap<>();

// Handle InterruptedException properly
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();  // Restore flag
    return;
}
```

### ❌ DON'T:

```java
// Don't call run() directly
new Thread(task).run();   // Runs on current thread!
new Thread(task).start(); // Correct

// Don't ignore thread safety
list.add(item);  // Not safe if shared between threads

// Don't hold locks while doing I/O
synchronized (lock) {
    sendNetworkRequest();  // Bad! Long blocking operation
}

// Don't use Thread.stop() — it's deprecated
thread.stop();  // Dangerous!
// Use interruption instead
thread.interrupt();
```

---

## 🧪 Producer-Consumer Pattern

Classic concurrent pattern:

```java
BlockingQueue<String> queue = new LinkedBlockingQueue<>(10);

// Producer
Runnable producer = () -> {
    try {
        while (true) {
            String item = produce();
            queue.put(item);  // Blocks if full
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
};

// Consumer
Runnable consumer = () -> {
    try {
        while (true) {
            String item = queue.take();  // Blocks if empty
            consume(item);
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
};
```

---

## ✏️ Exercise Instructions

Open `workspace/advanced/Ex13_Threading.java` and complete the TODOs:

1. **Create two threads** that print numbers alternatively (1, 2, 3... with coordination)
2. **Implement thread-safe counter** with 10 threads incrementing 1000 times each
3. **Use ExecutorService** to run 5 tasks and collect results with Future
4. **Producer-Consumer** using BlockingQueue
5. **CompletableFuture** chain: fetch → process → display

### Expected output:

```
Counter: 10000 (must be exactly 10000)
Future results: [Result 0, Result 1, Result 2...]
Consumer received: item-1, item-2, ...
```

---

## 💡 Solution

<details>
<summary>Click to reveal solution</summary>

```java
package com.learnjava.workspace.advanced;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.*;

public class Ex13_Threading {
    
    public static void main(String[] args) throws Exception {
        // 1. Two threads printing alternatively
        System.out.println("=== 1. Alternating Threads ===");
        alternatingThreads();
        
        // 2. Thread-safe counter
        System.out.println("\n=== 2. Thread-Safe Counter ===");
        threadSafeCounter();
        
        // 3. ExecutorService with Future
        System.out.println("\n=== 3. Executor + Future ===");
        executorWithFuture();
        
        // 4. Producer-Consumer
        System.out.println("\n=== 4. Producer-Consumer ===");
        producerConsumer();
        
        // 5. CompletableFuture
        System.out.println("\n=== 5. CompletableFuture ===");
        completableFutureDemo();
    }
    
    // 1. Alternating threads
    static void alternatingThreads() throws InterruptedException {
        Object lock = new Object();
        AtomicInteger counter = new AtomicInteger(1);
        int max = 10;
        
        Thread odd = new Thread(() -> {
            while (counter.get() <= max) {
                synchronized (lock) {
                    if (counter.get() % 2 == 1 && counter.get() <= max) {
                        System.out.println("Odd: " + counter.getAndIncrement());
                        lock.notify();
                    }
                    try { lock.wait(100); } catch (InterruptedException e) { return; }
                }
            }
        });
        
        Thread even = new Thread(() -> {
            while (counter.get() <= max) {
                synchronized (lock) {
                    if (counter.get() % 2 == 0 && counter.get() <= max) {
                        System.out.println("Even: " + counter.getAndIncrement());
                        lock.notify();
                    }
                    try { lock.wait(100); } catch (InterruptedException e) { return; }
                }
            }
        });
        
        odd.start();
        even.start();
        odd.join();
        even.join();
    }
    
    // 2. Thread-safe counter
    static void threadSafeCounter() throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        int threads = 10;
        int incrementsPerThread = 1000;
        
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        
        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                for (int j = 0; j < incrementsPerThread; j++) {
                    counter.incrementAndGet();
                }
            });
        }
        
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        
        System.out.println("Counter: " + counter.get());
        System.out.println("Expected: " + (threads * incrementsPerThread));
    }
    
    // 3. Executor with Future
    static void executorWithFuture() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<String>> futures = new ArrayList<>();
        
        for (int i = 0; i < 5; i++) {
            final int taskId = i;
            Future<String> future = executor.submit(() -> {
                Thread.sleep(100);  // Simulate work
                return "Result " + taskId;
            });
            futures.add(future);
        }
        
        System.out.print("Results: ");
        for (Future<String> f : futures) {
            System.out.print(f.get() + " ");
        }
        System.out.println();
        
        executor.shutdown();
    }
    
    // 4. Producer-Consumer
    static void producerConsumer() throws InterruptedException {
        BlockingQueue<String> queue = new LinkedBlockingQueue<>(5);
        
        // Producer
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String item = "item-" + i;
                    queue.put(item);
                    System.out.println("Produced: " + item);
                    Thread.sleep(50);
                }
                queue.put("DONE");  // Poison pill
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        // Consumer
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String item = queue.take();
                    if ("DONE".equals(item)) break;
                    System.out.println("Consumed: " + item);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
    
    // 5. CompletableFuture
    static void completableFutureDemo() {
        CompletableFuture
            .supplyAsync(() -> {
                System.out.println("Fetching data...");
                return "raw-data";
            })
            .thenApply(data -> {
                System.out.println("Processing: " + data);
                return data.toUpperCase();
            })
            .thenApply(processed -> {
                System.out.println("Formatting: " + processed);
                return "*** " + processed + " ***";
            })
            .thenAccept(result -> {
                System.out.println("Final: " + result);
            })
            .exceptionally(ex -> {
                System.out.println("Error: " + ex);
                return null;
            })
            .join();  // Wait for completion
    }
}
```

</details>

---

## 🎯 Key Takeaways

1. **Use ExecutorService** — don't create threads manually
2. **`synchronized` or Atomic classes** for shared mutable state
3. **`volatile`** for flags read by multiple threads
4. **Use concurrent collections** (`ConcurrentHashMap`)
5. **CompletableFuture** for modern async composition
6. **Always shutdown executors** and handle interruptions

---

**Next:** [14_DesignPatterns.md](14_DesignPatterns.md) — Proven solutions to common problems
