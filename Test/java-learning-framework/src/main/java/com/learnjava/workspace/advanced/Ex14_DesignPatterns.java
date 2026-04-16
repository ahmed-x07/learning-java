package com.learnjava.workspace.advanced;

import com.learnjava.core.AbstractWorkspaceExercise;

import java.util.*;
import java.util.function.Consumer;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Design Patterns                   ║
 * ║  Topic: Advanced  |  Difficulty: Expert                 ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Implement Singleton (AppLogger) + Observer (EventBus)
 */
public class Ex14_DesignPatterns extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex14_DesignPatterns().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Singleton — AppLogger
    //
    // Requirements:
    //   - Private constructor (no one else can create it)
    //   - Thread-safe lazy initialisation using Initialization-on-demand (Holder idiom)
    //   - static getInstance() returns the SAME instance every call
    //   - void log(String message) → System.out.println("[LOG] " + message)
    //   - void warn(String message) → System.out.println("[WARN] " + message)
    //   - List<String> getHistory() → returns unmodifiable list of all logged messages
    //
    // HINT:
    //   private static final class Holder {
    //       static final AppLogger INSTANCE = new AppLogger();
    //   }
    //   public static AppLogger getInstance() { return Holder.INSTANCE; }
    // ═══════════════════════════════════════════════════════════════
    static final class AppLogger {
        // TODO: private constructor

        // TODO: Holder inner class

        // TODO: getInstance()

        // TODO: log(), warn(), getHistory()
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Observer — EventBus
    //
    // Requirements:
    //   - subscribe(String event, Consumer<Object> handler)
    //     → register handler for event; multiple handlers per event are OK
    //   - publish(String event, Object data)
    //     → invoke all handlers registered for event, passing data
    //   - unsubscribeAll(String event)
    //     → remove all handlers for event
    //
    // HINT: private Map<String, List<Consumer<Object>>> listeners = new HashMap<>();
    //       computeIfAbsent for subscribe
    // ═══════════════════════════════════════════════════════════════
    static final class EventBus {
        // TODO: listeners map

        public void subscribe(String event, Consumer<Object> handler) {
            // TODO
        }

        public void publish(String event, Object data) {
            // TODO
        }

        public void unsubscribeAll(String event) {
            // TODO
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: Strategy Pattern — TextFormatter
    //
    // Interface: TextTransformer with  String transform(String text)
    //
    // Implementations (as lambdas or inner classes):
    //   UPPERCASE  → text.toUpperCase()
    //   LOWERCASE  → text.toLowerCase()
    //   TITLE_CASE → capitalise first letter of each word
    //
    // Formatter class: holds a TextTransformer, has format(String) method
    // ═══════════════════════════════════════════════════════════════
    @FunctionalInterface
    interface TextTransformer {
        String transform(String text);
    }

    static class Formatter {
        private TextTransformer transformer;

        public Formatter(TextTransformer t)       { this.transformer = t; }
        public void setTransformer(TextTransformer t) { this.transformer = t; }
        public String format(String text) {
            // TODO: delegate to transformer
            return text;
        }
    }

    // Helper for title case
    static String toTitleCase(String text) {
        // TODO: split on " ", capitalise first char of each word, rejoin
        return text;
    }

    @Override
    public void solve() {

        section("Singleton — AppLogger (same instance every call)");

        AppLogger l1 = AppLogger.getInstance();
        AppLogger l2 = AppLogger.getInstance();
        assertTrue(l1 == l2, "getInstance() must return the same object every call");

        l1.log("Application started");
        l1.warn("Low memory");
        l1.log("User logged in: Alice");

        List<String> history = l1.getHistory();
        assertEquals(3, history.size(), "3 messages logged");
        assertContains(history.get(0), "Application started", "first log message");
        assertContains(history.get(1), "Low memory",          "second is warn message");

        section("Observer — EventBus");
        EventBus bus = new EventBus();
        List<String> received = new ArrayList<>();

        bus.subscribe("USER_LOGIN", data -> received.add("Logger: " + data));
        bus.subscribe("USER_LOGIN", data -> received.add("Audit: " + data));

        bus.publish("USER_LOGIN", "Alice");
        assertEquals(2, received.size(), "2 handlers called for USER_LOGIN");
        assertTrue(received.contains("Logger: Alice"), "Logger received Alice");
        assertTrue(received.contains("Audit: Alice"),  "Audit received Alice");

        bus.publish("ORDER_PLACED", "Order#123"); // no handlers — should not error
        assertEquals(2, received.size(), "no new messages for ORDER_PLACED (no handlers)");

        bus.unsubscribeAll("USER_LOGIN");
        bus.publish("USER_LOGIN", "Bob");
        assertEquals(2, received.size(), "after unsubscribeAll, no new messages");

        section("Strategy — TextFormatter");
        Formatter fmt = new Formatter(String::toUpperCase);
        assertEquals("HELLO WORLD", fmt.format("hello world"), "uppercase strategy");

        fmt.setTransformer(String::toLowerCase);
        assertEquals("hello world", fmt.format("HELLO WORLD"), "lowercase strategy");

        fmt.setTransformer(text -> toTitleCase(text));
        assertEquals("Hello World", fmt.format("hello world"),  "title case strategy");
        assertEquals("Java Is Fun", fmt.format("java is fun"), "title case multi-word");
    }
}
