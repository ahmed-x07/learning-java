package com.learnjava.topics; // FILL: change to the right sub-package, e.g. com.learnjava.topics.intermediate

// FILL: add an import for your workspace exercise class, e.g.:
// import com.learnjava.workspace.intermediate.Ex15_FileIO;

import com.learnjava.core.AbstractTopic;
import com.learnjava.core.Category;
import com.learnjava.core.ConceptSection;
import com.learnjava.core.Difficulty;
import com.learnjava.core.Exercise;
import com.learnjava.util.ConsoleUI;

import java.util.List;

/**
 * ╔══════════════════════════════════════════════════════════════════╗
 * ║  TOPIC TEMPLATE — copy this file to add a new topic             ║
 * ║                                                                  ║
 * ║  HOW TO USE:                                                     ║
 * ║  1. Copy this file into the right topics/ sub-package folder     ║
 * ║  2. Rename the file and class (e.g. FileIOTopic.java)           ║
 * ║  3. Fill in every comment marked "FILL:"                         ║
 * ║  4. Add one line to TopicRegistry.buildRegistry()                ║
 * ║  See CONTRIBUTING_TOPIC.md for the full step-by-step guide.      ║
 * ╚══════════════════════════════════════════════════════════════════╝
 */
public final class TopicTemplate extends AbstractTopic { // FILL: rename class

    // ─── Metadata ─────────────────────────────────────────────────────────

    @Override
    public String getId() {
        return "category_topicname"; // FILL: e.g. "intermediate_fileio" — lowercase, underscores, unique
    }

    @Override
    public String getName() {
        return "Your Topic Name"; // FILL: e.g. "File I/O" — shown in the menu
    }

    @Override
    public String getDescription() {
        return "One-line description of what this topic covers."; // FILL
    }

    @Override
    public Difficulty getDifficulty() {
        return Difficulty.BEGINNER; // FILL: BEGINNER | INTERMEDIATE | ADVANCED
    }

    @Override
    public Category getCategory() {
        return Category.BASICS; // FILL: BASICS | OOP | INTERMEDIATE | ADVANCED
    }

    // ─── Concept Sections ─────────────────────────────────────────────────
    //
    // Add 3–6 sections. Each section = one concept the learner reads about.
    // Use ConceptSection.withDemo() when you can show something running live.
    // Use ConceptSection.of() for pure theory with a code snippet.

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            // ── Section 1 ─────────────────────────────────────────────────
            ConceptSection.withDemo(
                "Section 1 Title", // FILL: e.g. "Reading a File"

                // FILL: explanation text — use \n for line breaks, \u2022 for bullet •
                "Explain the concept here.\n" +
                "  \u2022 Key point 1\n" +
                "  \u2022 Key point 2\n" +
                "  \u2022 Key point 3",

                // FILL: code snippet SHOWN to learner (display only, not executed)
                "// Example code\n" +
                "String example = \"shown to learner\";",

                // FILL: code that actually RUNS when learner presses 'd' for demo
                // Should produce the same output as the snippet above implies
                () -> {
                    System.out.println("  Demo output line 1");
                    System.out.println("  Demo output line 2");
                }
            ),

            // ── Section 2 ─────────────────────────────────────────────────
            ConceptSection.withDemo(
                "Section 2 Title", // FILL

                "Explain the second concept.\n" +
                "  \u2022 Key point 1\n" +
                "  \u2022 Key point 2",

                "// Example code for section 2\n" +
                "int x = 42;",

                () -> {
                    int x = 42;
                    System.out.println("  x = " + x);
                }
            ),

            // ── Section 3 ─────────────────────────────────────────────────
            // FILL: add more sections following the same pattern
            // Remove this section or duplicate it as needed
            ConceptSection.of(
                "Section 3 Title (theory only, no runnable demo)", // FILL

                "Explain concept 3 here.\n" +
                "  \u2022 Key point 1",

                "// Example code for section 3\n" +
                "// ..."
            )

            // FILL: add more ConceptSection entries as needed
        );
    }

    // ─── Exercises ────────────────────────────────────────────────────────
    //
    // Add 2–4 exercises per topic:
    //   Exercise 1: Quiz      — interactive Q&A, 20 XP
    //   Exercise 2: Workspace — learner edits ExNN file, 40 XP
    //   Exercise 3: Challenge — harder open-ended problem, 60 XP (optional)

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            // ── Exercise 1: Quiz ──────────────────────────────────────────
            Exercise.builder()
                .id("category_topicname_01") // FILL: must be globally unique
                .title("Quiz Title") // FILL: short descriptive name
                .description("What this quiz tests.") // FILL
                .xp(20)
                .instruction("Instruction shown to learner before they start.") // FILL
                .hint("Hint 1 — shown on first hint request.") // FILL
                .hint("Hint 2 — shown on second hint request.") // FILL
                .solution("The answer or explanation revealed when learner gives up.") // FILL
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();

                    // FILL: ask 1–5 questions, return true if learner passes (e.g. 80%+)
                    ui.print("\n  Q: Your question here?");
                    String answer = ui.prompt(sc, "Answer").trim();

                    boolean correct = answer.equalsIgnoreCase("expected answer"); // FILL
                    if (correct) ui.success("Correct!");
                    else         ui.error("Expected: expected answer"); // FILL
                    return correct;
                })
                .build(),

            // ── Exercise 2: Workspace ─────────────────────────────────────
            Exercise.builder()
                .id("category_topicname_02") // FILL
                .title("Workspace Exercise Title") // FILL
                .description("What the learner will implement in the workspace file.") // FILL
                .xp(40)
                .instruction("Open  ExNN_YourTopic.java  in the workspace.") // FILL: use real filename
                .instruction("Replace each TODO with your code and run the file.")
                .instruction("All \u2713 checks should pass before marking complete.")
                .hint("Hint about the first task in the exercise.") // FILL
                .hint("Hint about a trickier task.") // FILL
                .solution("Complete solution or key points.") // FILL
                .workspaceFile("workspace/[category]/ExNN_YourTopic.java") // FILL: real relative path
                // FILL: uncomment the line below once your exercise file exists:
                // .workspaceSupplier(ExNN_YourTopic::new)
                .build()

            // ── Exercise 3: Challenge (optional) ─────────────────────────
            // Uncomment and fill in if you want a harder bonus exercise
            /*
            ,Exercise.builder()
                .id("category_topicname_03") // FILL
                .title("Challenge Title") // FILL
                .description("A harder, open-ended problem.") // FILL
                .xp(60)
                .instruction("Challenge instructions here.") // FILL
                .hint("Minimal hint — challenges should be hard.") // FILL
                .solution("Full solution.") // FILL
                .build()
            */
        );
    }
}
