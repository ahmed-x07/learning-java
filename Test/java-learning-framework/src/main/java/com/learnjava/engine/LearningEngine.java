package com.learnjava.engine;

import com.learnjava.core.Category;
import com.learnjava.core.Topic;
import com.learnjava.progress.ProgressTracker;
import com.learnjava.progress.XPSystem;
import com.learnjava.util.ConsoleUI;

import java.util.*;

/**
 * Central orchestrator for the learning session.
 *
 * <p>Responsibilities:
 * <ul>
 *   <li>Display the welcome screen and overall progress dashboard</li>
 *   <li>Present the tiered topic menu (grouped by category)</li>
 *   <li>Route the learner into selected topics</li>
 *   <li>Persist progress and show XP/level status</li>
 * </ul>
 */
public final class LearningEngine {

    private final ConsoleUI      ui       = ConsoleUI.getInstance();
    private final TopicRegistry  registry = new TopicRegistry();
    private final ProgressTracker tracker = new ProgressTracker();
    private final Scanner        scanner  = new Scanner(System.in);

    public void start() {
        printWelcome();
        mainLoop();
        printFarewell();
    }

    // ─── Welcome ──────────────────────────────────────────────────────────

    private void printWelcome() {
        ui.welcomeBanner(
            "☕  Java Learning Framework  ☕",
            "Beginner → Advanced  |  Hands-On, Interactive"
        );
        printDashboard();
    }

    private void printDashboard() {
        int xp        = tracker.getTotalXP();
        int completed = tracker.getCompletedCount();
        int total     = registry.totalExerciseCount();

        ui.header("Your Progress");
        ui.print("  " + XPSystem.getSummary(xp));
        ui.print(String.format("  Exercises : %d / %d completed", completed, total));
        ui.progressBar(completed, total, 40);
        ui.blank();
    }

    // ─── Main loop ────────────────────────────────────────────────────────

    private void mainLoop() {
        boolean running = true;
        while (running) {
            printMainMenu();
            String input = ui.prompt(scanner, "Choose").trim();

            switch (input.toLowerCase()) {
                case "0" -> running = false;
                case "p" -> printDashboard();
                case "r" -> resetConfirm();
                default  -> handleTopicSelection(input);
            }
        }
    }

    // ─── Main menu ────────────────────────────────────────────────────────

    private void printMainMenu() {
        Map<Category, List<Topic>> grouped = registry.byCategory();

        ui.header("Topic Menu");
        int index = 1;
        for (Map.Entry<Category, List<Topic>> entry : grouped.entrySet()) {
            Category cat    = entry.getKey();
            List<Topic> cat_topics = entry.getValue();

            ui.print("\n" + ui.bold("  ── " + cat.getLabel() + " ──"));
            for (Topic t : cat_topics) {
                int done  = (int) t.getExercises().stream()
                        .filter(e -> tracker.isCompleted(e.getId())).count();
                int ttl   = t.getExercises().size();
                String completionTag = done == ttl && ttl > 0
                        ? ui.green(" ✓")
                        : ui.dim(String.format(" %d/%d", done, ttl));

                System.out.printf("  %2d. %-38s  %s  %s%n",
                        index, t.getName(), t.getDifficulty().getStars(), completionTag);
                index++;
            }
        }

        ui.print("\n" + ui.dim(
                "  [P] Progress Dashboard   [R] Reset Progress   [0] Exit"
        ));
    }

    // ─── Topic routing ────────────────────────────────────────────────────

    private void handleTopicSelection(String input) {
        List<Topic> all = registry.allTopics();
        try {
            int idx = Integer.parseInt(input) - 1;
            if (idx < 0 || idx >= all.size()) {
                ui.warn("Out of range — enter a number from 1 to " + all.size());
                return;
            }
            Topic selected = all.get(idx);
            selected.run(scanner, tracker);
        } catch (NumberFormatException e) {
            ui.warn("Enter a topic number, [P] for progress, or [0] to exit.");
        }
    }

    // ─── Reset ────────────────────────────────────────────────────────────

    private void resetConfirm() {
        ui.warn("This will ERASE all progress. Type 'RESET' to confirm:");
        String confirm = ui.prompt(scanner, "").trim();
        if ("RESET".equals(confirm)) {
            registry.allTopics().forEach(t ->
                    t.getExercises().forEach(e -> tracker.resetTopic(e.getId())));
            ui.success("Progress reset. Fresh start!");
        } else {
            ui.info("Reset cancelled.");
        }
    }

    // ─── Farewell ─────────────────────────────────────────────────────────

    private void printFarewell() {
        ui.blank();
        ui.print(ui.cyan("  Keep coding. Keep growing. See you next time! ☕"));
        ui.print(ui.dim("  " + XPSystem.getSummary(tracker.getTotalXP())));
        ui.blank();
    }
}
