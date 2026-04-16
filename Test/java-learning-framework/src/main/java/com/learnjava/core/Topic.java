package com.learnjava.core;

import java.util.List;
import java.util.Scanner;

import com.learnjava.progress.ProgressTracker;

/**
 * Contract every topic module must satisfy.
 *
 * <p>Implement this interface (or extend {@link AbstractTopic}) to create a new topic.
 * Register the topic in {@code TopicRegistry} — that's it.
 */
public interface Topic {

    /** Unique ID, e.g. "basics_variables". */
    String getId();

    /** Human-readable name, e.g. "Variables &amp; Data Types". */
    String getName();

    /** One-sentence description shown in the topic menu. */
    String getDescription();

    Difficulty getDifficulty();

    Category getCategory();

    /** Ordered list of exercises for this topic. */
    List<Exercise> getExercises();

    /** Ordered list of concept sections (theory + demos). */
    List<ConceptSection> getConceptSections();

    /**
     * Entry point called by the engine when the learner selects this topic.
     * {@link AbstractTopic} provides a standard implementation.
     */
    void run(Scanner scanner, ProgressTracker tracker);
}
