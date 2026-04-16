package com.learnjava.core;

import java.util.List;
import java.util.Scanner;

import com.learnjava.progress.ProgressTracker;
import com.learnjava.util.ConsoleUI;

/**
 * Standard implementation of the {@link Topic} lifecycle.
 *
 * <p>Subclasses only need to provide concept sections and exercises —
 * all navigation, hint management, XP attribution, and solution reveal
 * are handled here uniformly.
 *
 * <p>Override {@link #run} only if a topic needs completely custom behaviour.
 */
public abstract class AbstractTopic implements Topic {

    protected final ConsoleUI ui;

    protected AbstractTopic() {
        this.ui = ConsoleUI.getInstance();
    }

    /**
     * Helper — joins lines with newline.
     * Provides a readable Java-11-compatible alternative to text blocks.
     * Usage: L("Line 1", "  Line 2", "  Line 3")
     */
    protected static String L(String... lines) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            sb.append(lines[i]);
            if (i < lines.length - 1) sb.append("\n");
        }
        return sb.toString();
    }

    // ─── Template lifecycle ────────────────────────────────────────────────

    @Override
    public void run(Scanner scanner, ProgressTracker tracker) {
        ui.topicHeader(getName(), getDifficulty(), getCategory());

        boolean inTopic = true;
        while (inTopic) {
            ui.sectionMenu(new String[]{
                "1. Learn Concepts  (theory + live demos)",
                "2. Exercises       (hands-on coding tasks)",
                "3. My Progress     (this topic)",
                "0. Back to Main Menu"
            });

            String choice = ui.prompt(scanner, "Choose");
            switch (choice.trim()) {
                case "1" -> runConceptSections(scanner);
                case "2" -> runExerciseMenu(scanner, tracker);
                case "3" -> showTopicProgress(tracker);
                case "0" -> inTopic = false;
                default  -> ui.warn("Unknown option — try again.");
            }
        }
    }

    // ─── Concept sections ─────────────────────────────────────────────────

    private void runConceptSections(Scanner scanner) {
        List<ConceptSection> sections = getConceptSections();
        if (sections.isEmpty()) {
            ui.info("No concept sections defined for this topic yet.");
            return;
        }

        ui.header("Concept Guide — " + getName());
        for (int i = 0; i < sections.size(); i++) {
            ConceptSection section = sections.get(i);

            ui.conceptTitle((i + 1) + ". " + section.title());
            ui.print(section.explanation());

            if (section.hasCodeSnippet()) {
                ui.codeBlock(section.codeSnippet());
            }

            if (section.hasDemo()) {
                ui.print("\n  Press [D] to run the live demo, or [ENTER] to continue.");
                String key = ui.prompt(scanner, "").trim().toUpperCase();
                if (key.equals("D")) {
                    ui.demoBox("Live Demo — " + section.title());
                    try {
                        section.liveDemo().run();
                    } catch (Exception e) {
                        ui.error("Demo error: " + e.getMessage());
                    }
                    ui.print("\n  (Press ENTER to continue)");
                    scanner.nextLine();
                }
            } else {
                ui.print("\n  (Press ENTER for next section)");
                scanner.nextLine();
            }
        }
        ui.success("Concept guide complete! Now try the exercises.");
    }

    // ─── Exercise menu ────────────────────────────────────────────────────

    private void runExerciseMenu(Scanner scanner, ProgressTracker tracker) {
        List<Exercise> exercises = getExercises();
        if (exercises.isEmpty()) {
            ui.info("No exercises defined for this topic yet.");
            return;
        }

        boolean inExercises = true;
        while (inExercises) {
            ui.header("Exercises — " + getName());
            for (int i = 0; i < exercises.size(); i++) {
                Exercise ex = exercises.get(i);
                boolean done = tracker.isCompleted(ex.getId());
                String status = done ? ui.green("✓") : ui.dim("○");
                ui.print(String.format("  %s  %d. %-38s  +%d XP  [%s]",
                        status, i + 1, ex.getTitle(), ex.getXpReward(), ex.getType()));
            }
            ui.print("\n  [0] Back");

            String input = ui.prompt(scanner, "Select exercise");
            if (input.trim().equals("0")) { inExercises = false; continue; }

            try {
                int idx = Integer.parseInt(input.trim()) - 1;
                if (idx < 0 || idx >= exercises.size()) { ui.warn("Invalid number."); continue; }
                runSingleExercise(exercises.get(idx), scanner, tracker);
            } catch (NumberFormatException e) {
                ui.warn("Enter a number.");
            }
        }
    }

    // ─── Single exercise runner ───────────────────────────────────────────

    private void runSingleExercise(Exercise ex, Scanner scanner, ProgressTracker tracker) {
        boolean alreadyDone = tracker.isCompleted(ex.getId());

        ui.exerciseHeader(ex.getTitle(), ex.getType(), ex.getXpReward(), alreadyDone);
        ui.print(ex.getDescription());
        ui.print("");

        // Print instructions
        List<String> instr = ex.getInstructions();
        if (!instr.isEmpty()) {
            ui.sectionLabel("Instructions");
            instr.forEach(line -> ui.print("  › " + line));
            ui.print("");
        }

        // For workspace exercises: show file path
        if (ex.getType() == Exercise.Type.WORKSPACE && !ex.getWorkspaceFile().isBlank()) {
            ui.sectionLabel("Workspace File");
            ui.print("  Open and edit:  src/main/java/com/learnjava/" + ex.getWorkspaceFile());
            ui.print("  Run it from your IDE, then come back here to validate.");
            ui.print("");
        }

        boolean inExercise = true;
        while (inExercise) {
            ui.sectionMenu(new String[]{
                "1. Run / Validate",
                "2. Hint",
                "3. Solution",
                "0. Back to exercise list"
            });

            String choice = ui.prompt(scanner, "Choose").trim();
            switch (choice) {
                case "1" -> {
                    boolean passed = attemptValidation(ex, scanner, tracker);
                    if (passed) inExercise = false;
                }
                case "2" -> showHints(ex, scanner);
                case "3" -> showSolution(ex, scanner);
                case "0" -> inExercise = false;
                default  -> ui.warn("Unknown option.");
            }
        }
    }

    // ─── Validation ───────────────────────────────────────────────────────

    private boolean attemptValidation(Exercise ex, Scanner scanner, ProgressTracker tracker) {
        if (ex.getType() == Exercise.Type.WORKSPACE) {
            return runWorkspaceValidation(ex, scanner, tracker);
        }
        // QUIZ / CHALLENGE — run the validator function
        boolean passed;
        try {
            passed = ex.getQuizValidator().apply(scanner);
        } catch (Exception e) {
            ui.error("Validator error: " + e.getMessage());
            return false;
        }

        if (passed) {
            awardXP(ex, tracker);
            return true;
        }
        ui.error("Not quite — review the concept and try again. You can ask for a hint.");
        return false;
    }

    private boolean runWorkspaceValidation(Exercise ex, Scanner scanner, ProgressTracker tracker) {
        // If a supplier is available, run the workspace exercise directly
        if (ex.getWorkspaceSupplier() != null) {
            ui.demoBox("Running your solution...");
            try {
                ex.getWorkspaceSupplier().get().solve();
            } catch (Exception e) {
                ui.error("Runtime error: " + e.getMessage());
                ui.print("  Check your implementation for bugs and try again.");
                return false;
            }
        }

        ui.print("\nDoes your output match what was expected? (y/n)");
        String ans = ui.prompt(scanner, "").trim().toLowerCase();
        if (ans.equals("y") || ans.equals("yes")) {
            awardXP(ex, tracker);
            return true;
        }
        ui.info("Review the instructions and adjust your implementation.");
        return false;
    }

    private void awardXP(Exercise ex, ProgressTracker tracker) {
        boolean alreadyDone = tracker.isCompleted(ex.getId());
        tracker.markCompleted(ex.getId());
        if (!alreadyDone) {
            int earned = tracker.addXP(ex.getXpReward());
            ui.xpBanner(ex.getXpReward(), earned);
        } else {
            ui.success("Exercise already completed — no duplicate XP.");
        }
    }

    // ─── Hints ────────────────────────────────────────────────────────────

    private void showHints(Exercise ex, Scanner scanner) {
        List<String> hints = ex.getHints();
        if (hints.isEmpty()) { ui.info("No hints available for this exercise."); return; }

        int revealed = 0;
        while (true) {
            if (revealed >= hints.size()) {
                ui.info("All hints revealed. Try the solution if you're still stuck.");
                return;
            }
            ui.print("\n" + ui.yellow("Hint " + (revealed + 1) + "/" + hints.size() + ":"));
            ui.print("  " + hints.get(revealed));
            revealed++;

            if (revealed < hints.size()) {
                ui.print("\n  Reveal next hint? (y/n)");
                String ans = ui.prompt(scanner, "").trim().toLowerCase();
                if (!ans.equals("y") && !ans.equals("yes")) return;
            }
        }
    }

    // ─── Solution reveal ──────────────────────────────────────────────────

    private void showSolution(Exercise ex, Scanner scanner) {
        if (ex.getSolution().isBlank()) { ui.info("No solution available."); return; }
        ui.print("\n" + ui.red("⚠  Revealing the solution will halve the XP reward."));
        ui.print("  Are you sure? (y/n)");
        String ans = ui.prompt(scanner, "").trim().toLowerCase();
        if (ans.equals("y") || ans.equals("yes")) {
            ui.sectionLabel("Solution");
            ui.codeBlock(ex.getSolution());
        }
    }

    // ─── Topic progress summary ───────────────────────────────────────────

    private void showTopicProgress(ProgressTracker tracker) {
        List<Exercise> exercises = getExercises();
        long done = exercises.stream().filter(e -> tracker.isCompleted(e.getId())).count();
        int totalXP = exercises.stream().filter(e -> tracker.isCompleted(e.getId()))
                .mapToInt(Exercise::getXpReward).sum();

        ui.header("Progress — " + getName());
        ui.print(String.format("  Completed : %d / %d exercises", done, exercises.size()));
        ui.print(String.format("  XP Earned : %d pts", totalXP));
        double pct = exercises.isEmpty() ? 0 : (done * 100.0 / exercises.size());
        ui.progressBar((int) pct, 100, 40);
        ui.print("");
    }
}
