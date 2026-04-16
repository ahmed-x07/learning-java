package com.learnjava.engine;

import com.learnjava.core.Category;
import com.learnjava.core.Topic;
import com.learnjava.topics.advanced.DesignPatternsTopic;
import com.learnjava.topics.advanced.StreamsTopic;
import com.learnjava.topics.advanced.ThreadingTopic;
import com.learnjava.topics.basics.ConditionalsTopic;
import com.learnjava.topics.basics.LoopsTopic;
import com.learnjava.topics.basics.MethodsTopic;
import com.learnjava.topics.basics.VariablesTopic;
import com.learnjava.topics.intermediate.CollectionsTopic;
import com.learnjava.topics.intermediate.ExceptionsTopic;
import com.learnjava.topics.intermediate.GenericsTopic;
import com.learnjava.topics.oop.ClassesTopic;
import com.learnjava.topics.oop.InheritanceTopic;
import com.learnjava.topics.oop.InterfacesTopic;
import com.learnjava.topics.oop.PolymorphismTopic;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Owns the master list of all registered topics.
 *
 * <p>To add a new topic: create a class that extends {@code AbstractTopic},
 * then add one line here in {@link #buildRegistry()}.  Nothing else changes.
 */
public final class TopicRegistry {

    private final List<Topic> topics;

    public TopicRegistry() {
        this.topics = buildRegistry();
    }

    // ─── Registration (single source of truth) ────────────────────────────

    private List<Topic> buildRegistry() {
        return List.of(
            // ── Basics ───────────────────────────────────────────────────
            new VariablesTopic(),
            new LoopsTopic(),
            new ConditionalsTopic(),
            new MethodsTopic(),

            // ── OOP ───────────────────────────────────────────────────────
            new ClassesTopic(),
            new InheritanceTopic(),
            new InterfacesTopic(),
            new PolymorphismTopic(),

            // ── Intermediate ─────────────────────────────────────────────
            new CollectionsTopic(),
            new ExceptionsTopic(),
            new GenericsTopic(),

            // ── Advanced ─────────────────────────────────────────────────
            new StreamsTopic(),
            new ThreadingTopic(),
            new DesignPatternsTopic()
        );
    }

    // ─── Queries ──────────────────────────────────────────────────────────

    public List<Topic> allTopics() {
        return topics;
    }

    public Map<Category, List<Topic>> byCategory() {
        return topics.stream().collect(
                Collectors.groupingBy(Topic::getCategory,
                        LinkedHashMap::new, Collectors.toList()));
    }

    public Optional<Topic> findById(String id) {
        return topics.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public int totalExerciseCount() {
        return topics.stream().mapToInt(t -> t.getExercises().size()).sum();
    }
}
