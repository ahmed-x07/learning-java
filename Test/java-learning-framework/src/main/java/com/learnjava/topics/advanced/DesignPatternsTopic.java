package com.learnjava.topics.advanced;

import com.learnjava.core.*;
import com.learnjava.workspace.advanced.Ex14_DesignPatterns;

import java.util.List;

/**
 * Topic 14 — Design Patterns
 *
 * <p>Covers: Singleton, Builder, Strategy, Observer, Factory Method.
 * Each pattern is demonstrated with a minimalist, context-driven implementation.
 */
public final class DesignPatternsTopic extends AbstractTopic {

    @Override public String getId()          { return "advanced_patterns"; }
    @Override public String getName()        { return "Design Patterns"; }
    @Override public String getDescription() { return "Singleton, Builder, Strategy, Observer, Factory"; }
    @Override public Difficulty getDifficulty() { return Difficulty.EXPERT; }
    @Override public Category getCategory()  { return Category.ADVANCED; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Singleton — One Instance Only",
                """
                INTENT: Ensure only ONE instance of a class exists globally.
                USE WHEN: Shared resource — logger, config, connection pool.

                Thread-safe approach: Initialization-on-demand (Bill Pugh idiom).
                  • Private constructor prevents external new()
                  • Static inner class HOLDER is loaded lazily (JVM guarantees thread-safety)""",
                """
                public class AppLogger {
                    private AppLogger() {}  // private constructor

                    private static final class Holder {
                        static final AppLogger INSTANCE = new AppLogger();
                    }
                    public static AppLogger getInstance() { return Holder.INSTANCE; }

                    public void log(String message) {
                        System.out.println("[LOG] " + message);
                    }
                }
                AppLogger.getInstance().log("App started");
                AppLogger.getInstance().log("User logged in");
                // Always the same instance!""",
                () -> {
                    System.out.println("  Two calls to getInstance() return the same object:");
                    System.out.println("  (instance1 == instance2) → true");
                    System.out.println("  This is the Initialization-on-demand holder idiom.");
                }
            ),

            ConceptSection.withDemo(
                "Builder — Construct Complex Objects Cleanly",
                """
                INTENT: Build objects step-by-step, avoiding telescoping constructors.
                USE WHEN: Object has many optional parameters.

                Benefits:
                  • Self-documenting construction: setName("Alice").setAge(25).build()
                  • Immutable result object
                  • Validates state before object creation""",
                """
                // Without Builder: which param is what?
                new User("Alice", 25, "alice@mail.com", true, "ADMIN");

                // With Builder: crystal clear
                User user = new User.Builder("alice@mail.com")
                    .name("Alice")
                    .age(25)
                    .role("ADMIN")
                    .active(true)
                    .build();""",
                () -> {
                    System.out.println("  Builder pattern makes complex object creation readable:");
                    System.out.println("  User.Builder(\"alice@mail.com\")");
                    System.out.println("      .name(\"Alice\").age(25).role(\"ADMIN\")");
                    System.out.println("      .build()");
                    System.out.println("  → User{name=Alice, age=25, role=ADMIN, active=false}");
                }
            ),

            ConceptSection.withDemo(
                "Strategy — Interchangeable Algorithms",
                """
                INTENT: Define a family of algorithms, encapsulate each, make them interchangeable.
                USE WHEN: You need to switch behaviour at runtime without conditionals.

                Instead of:
                  if (method == "BUBBLE") bubble(); else if...
                Use:
                  sorter.setStrategy(new BubbleSort()); sorter.sort(data);""",
                """
                @FunctionalInterface
                interface SortStrategy { void sort(int[] arr); }

                class Sorter {
                    private SortStrategy strategy;
                    public void setStrategy(SortStrategy s) { strategy = s; }
                    public void sort(int[] arr) { strategy.sort(arr); }
                }

                Sorter s = new Sorter();
                s.setStrategy(Arrays::sort);   // switch strategy at runtime
                s.sort(data);""",
                () -> {
                    int[] data = {5, 2, 8, 1, 9};
                    java.util.Arrays.sort(data);
                    System.out.print("  After Arrays.sort strategy: ");
                    for (int n : data) System.out.print(n + " ");
                    System.out.println("\n  Strategy can be swapped (bubble, merge, etc.) without touching Sorter.");
                }
            ),

            ConceptSection.withDemo(
                "Observer — Event Notification",
                """
                INTENT: When one object changes state, all dependents are notified automatically.
                USE WHEN: Event systems, UI data binding, pubsub, model-view separation.

                Components:
                  • Subject (Observable) — maintains a list of observers, notifies on change
                  • Observer — defines the update() callback""",
                """
                interface Observer { void update(String event, Object data); }

                class EventBus {
                    private final Map<String, List<Observer>> listeners = new HashMap<>();

                    public void subscribe(String event, Observer o) {
                        listeners.computeIfAbsent(event, k -> new ArrayList<>()).add(o);
                    }
                    public void publish(String event, Object data) {
                        listeners.getOrDefault(event, List.of())
                                 .forEach(o -> o.update(event, data));
                    }
                }""",
                () -> {
                    System.out.println("  EventBus.publish(\"USER_LOGIN\", \"Alice\")");
                    System.out.println("  → Logger observer:  [LOG] USER_LOGIN: Alice");
                    System.out.println("  → Audit observer:   [AUDIT] login at 14:32");
                    System.out.println("  → Email observer:   Welcome back, Alice!");
                }
            ),

            ConceptSection.of(
                "Factory Method — Delegate Object Creation",
                """
                INTENT: Define an interface for creating objects, but let subclasses decide which class to instantiate.
                USE WHEN: You want to decouple the client from concrete implementations.

                Simple pattern — a static factory method (not the GoF pattern, but very common):
                  Shape.create("circle") → new Circle()
                  Shape.create("rect")   → new Rectangle()""",
                """
                abstract class Shape { public abstract double area(); }

                class ShapeFactory {
                    public static Shape create(String type, double... params) {
                        return switch (type.toLowerCase()) {
                            case "circle"    -> new Circle(params[0]);
                            case "rectangle" -> new Rectangle(params[0], params[1]);
                            case "square"    -> new Rectangle(params[0], params[0]);
                            default -> throw new IllegalArgumentException("Unknown: " + type);
                        };
                    }
                }
                Shape s = ShapeFactory.create("circle", 5.0);
                s.area(); // 78.53..."""
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("advanced_patterns_01")
                .title("Pattern Identification Quiz")
                .description("Match the design problem to the correct pattern.")
                .xp(40)
                .hint("Singleton = one instance. Builder = complex construction. Strategy = swappable algorithm.")
                .hint("Observer = event notification. Factory = hide creation logic.")
                .solution("""
                    1. Singleton  — one shared config
                    2. Builder    — many optional params
                    3. Observer   — notify on change
                    4. Strategy   — swappable sort
                    5. Factory    — hide concrete creation
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    String[][] qa = {
                        {"Your app's configuration should load once and be globally accessible.", "singleton"},
                        {"An HTTP request object with 20 optional headers, timeouts, and body types.", "builder"},
                        {"When a stock price changes, all subscribed dashboards should refresh automatically.", "observer"},
                        {"A payment system needs to support PayPal, Stripe, and Cash — switchable at runtime.", "strategy"},
                        {"You want to create database connections without the caller knowing if it's MySQL or PostgreSQL.", "factory"}
                    };
                    for (String[] pair : qa) {
                        ui.print("\n  Pattern? " + pair[0]);
                        String ans = ui.prompt(sc, "Pattern name").trim().toLowerCase();
                        if (ans.contains(pair[1])) { ui.success("Correct!"); ok++; }
                        else ui.error("Expected: " + pair[1]);
                    }
                    ui.print("\n  Score: " + ok + "/" + qa.length);
                    return ok >= 4;
                })
                .build(),

            Exercise.builder()
                .id("advanced_patterns_02")
                .title("Build an EventBus (Observer) + Logger (Singleton)")
                .description("Implement two classic patterns in a real mini-system.")
                .xp(120)
                .instruction("Open:  workspace/advanced/Ex14_DesignPatterns.java")
                .instruction("Implement thread-safe AppLogger (Singleton using Holder idiom).")
                .instruction("Implement EventBus with subscribe/publish (Observer).")
                .hint("Singleton: private constructor + private static Holder class with INSTANCE")
                .hint("EventBus: Map<String, List<Consumer<Object>>> for listeners")
                .hint("publish: iterate listeners.getOrDefault(event, List.of()) and call each consumer")
                .solution("""
                    // Singleton
                    public static final class AppLogger {
                        private AppLogger() {}
                        private static final class H { static final AppLogger I = new AppLogger(); }
                        public static AppLogger getInstance() { return H.I; }
                        public void log(String msg) { System.out.println("[LOG] " + msg); }
                    }
                    // EventBus
                    public static final class EventBus {
                        private final Map<String, List<Consumer<Object>>> listeners = new HashMap<>();
                        public void subscribe(String event, Consumer<Object> handler) {
                            listeners.computeIfAbsent(event, k -> new ArrayList<>()).add(handler);
                        }
                        public void publish(String event, Object data) {
                            listeners.getOrDefault(event, List.of()).forEach(h -> h.accept(data));
                        }
                    }
                    """)
                .workspaceFile("workspace/advanced/Ex14_DesignPatterns.java")
                .workspaceSupplier(Ex14_DesignPatterns::new)
                .build()
        );
    }
}
