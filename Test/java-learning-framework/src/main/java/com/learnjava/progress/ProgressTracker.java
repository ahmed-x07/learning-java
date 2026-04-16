package com.learnjava.progress;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Persists the learner's progress (completed exercises and total XP)
 * to a {@code .properties} file in the project root {@code progress/} folder.
 *
 * <p>The file is human-readable and can be committed to version control
 * so learners can track their progress across machines.
 *
 * <p>Format:
 * <pre>
 *   completed.basics_variables_01=true
 *   completed.basics_loops_01=true
 *   xp.total=75
 * </pre>
 */
public final class ProgressTracker {

    private static final String PROGRESS_DIR  = "progress";
    private static final String PROGRESS_FILE = "progress/learner.properties";
    private static final String PREFIX        = "completed.";
    private static final String XP_KEY        = "xp.total";

    private final Properties props;
    private final Path       filePath;

    public ProgressTracker() {
        this.filePath = Paths.get(PROGRESS_FILE);
        this.props    = new Properties();
        ensureDirectoryExists();
        load();
    }

    // ─── Public API ───────────────────────────────────────────────────────

    public boolean isCompleted(String exerciseId) {
        return "true".equals(props.getProperty(PREFIX + exerciseId));
    }

    public void markCompleted(String exerciseId) {
        props.setProperty(PREFIX + exerciseId, "true");
        save();
    }

    /** Adds XP and returns new total. */
    public int addXP(int amount) {
        int current = getTotalXP();
        int next    = current + amount;
        props.setProperty(XP_KEY, String.valueOf(next));
        save();
        return next;
    }

    public int getTotalXP() {
        try { return Integer.parseInt(props.getProperty(XP_KEY, "0")); }
        catch (NumberFormatException e) { return 0; }
    }

    public int getCompletedCount() {
        return (int) props.stringPropertyNames().stream()
                .filter(k -> k.startsWith(PREFIX))
                .filter(k -> "true".equals(props.getProperty(k)))
                .count();
    }

    public Set<String> getCompletedIds() {
        Set<String> ids = new HashSet<>();
        props.stringPropertyNames().stream()
                .filter(k -> k.startsWith(PREFIX))
                .filter(k -> "true".equals(props.getProperty(k)))
                .map(k -> k.substring(PREFIX.length()))
                .forEach(ids::add);
        return Collections.unmodifiableSet(ids);
    }

    public void resetTopic(String topicPrefix) {
        props.stringPropertyNames().stream()
                .filter(k -> k.startsWith(PREFIX + topicPrefix))
                .forEach(k -> props.remove(k));
        save();
    }

    // ─── I/O ──────────────────────────────────────────────────────────────

    private void ensureDirectoryExists() {
        try { Files.createDirectories(Paths.get(PROGRESS_DIR)); }
        catch (IOException ignored) { /* non-fatal */ }
    }

    private void load() {
        if (!Files.exists(filePath)) return;
        try (InputStream in = Files.newInputStream(filePath)) {
            props.load(in);
        } catch (IOException e) {
            System.err.println("[ProgressTracker] Could not load progress: " + e.getMessage());
        }
    }

    private void save() {
        try (OutputStream out = Files.newOutputStream(filePath)) {
            props.store(out, "Java Learning Framework — Progress File");
        } catch (IOException e) {
            System.err.println("[ProgressTracker] Could not save progress: " + e.getMessage());
        }
    }
}
