package com.learnjava.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Represents a single exercise within a topic.
 *
 * <p>Exercises come in three types:
 * <ul>
 *   <li>QUIZ — interactive Q&amp;A that validates the learner's understanding via the console</li>
 *   <li>WORKSPACE — learner fills in a pre-created Java file; the framework can run it on demand</li>
 *   <li>CHALLENGE — harder open-ended problem with minimal guidance</li>
 * </ul>
 *
 * <p>Use the fluent builder to create exercises:
 * <pre>
 *   Exercise e = Exercise.builder()
 *       .id("basics_loops_01")
 *       .title("FizzBuzz")
 *       .xp(50)
 *       .instructions(List.of(...))
 *       .hint("Hint 1 ...")
 *       .solution("for (int i = 1; ...")
 *       .quizValidator(scanner -> { ... return true/false; })
 *       .build();
 * </pre>
 */
public final class Exercise {

    public enum Type { QUIZ, WORKSPACE, CHALLENGE }

    private final String id;
    private final String title;
    private final String description;
    private final Type   type;
    private final int    xpReward;
    private final List<String> instructions;
    private final List<String> hints;
    private final String solution;
    private final String workspaceFile;  // relative path hint shown to learner
    private final Supplier<AbstractWorkspaceExercise> workspaceSupplier;
    private final Function<Scanner, Boolean> quizValidator;

    private Exercise(Builder b) {
        this.id                = b.id;
        this.title             = b.title;
        this.description       = b.description;
        this.type              = b.type;
        this.xpReward          = b.xpReward;
        this.instructions      = Collections.unmodifiableList(b.instructions);
        this.hints             = Collections.unmodifiableList(b.hints);
        this.solution          = b.solution;
        this.workspaceFile     = b.workspaceFile;
        this.workspaceSupplier = b.workspaceSupplier;
        this.quizValidator     = b.quizValidator;
    }

    public String                            getId()                { return id; }
    public String                            getTitle()             { return title; }
    public String                            getDescription()       { return description; }
    public Type                              getType()              { return type; }
    public int                               getXpReward()          { return xpReward; }
    public List<String>                      getInstructions()      { return instructions; }
    public List<String>                      getHints()             { return hints; }
    public String                            getSolution()          { return solution; }
    public String                            getWorkspaceFile()     { return workspaceFile; }
    public Supplier<AbstractWorkspaceExercise> getWorkspaceSupplier() { return workspaceSupplier; }
    public Function<Scanner, Boolean>        getQuizValidator()     { return quizValidator; }

    public static Builder builder() { return new Builder(); }

    // ─────────────────────────────────────────────
    public static final class Builder {
        private String id          = "";
        private String title       = "Untitled";
        private String description = "";
        private Type   type        = Type.QUIZ;
        private int    xpReward    = 25;
        private final List<String> instructions = new ArrayList<>();
        private final List<String> hints        = new ArrayList<>();
        private String solution    = "";
        private String workspaceFile = "";
        private Supplier<AbstractWorkspaceExercise> workspaceSupplier = null;
        private Function<Scanner, Boolean> quizValidator = sc -> true;

        public Builder id(String id)                   { this.id = id; return this; }
        public Builder title(String t)                 { this.title = t; return this; }
        public Builder description(String d)           { this.description = d; return this; }
        public Builder type(Type t)                    { this.type = t; return this; }
        public Builder xp(int xp)                      { this.xpReward = xp; return this; }
        public Builder instruction(String s)           { instructions.add(s); return this; }
        public Builder instructions(List<String> list) { instructions.addAll(list); return this; }
        public Builder hint(String h)                  { hints.add(h); return this; }
        public Builder hints(List<String> list)        { hints.addAll(list); return this; }
        public Builder solution(String s)              { this.solution = s; return this; }
        public Builder workspaceFile(String path)      { this.workspaceFile = path; this.type = Type.WORKSPACE; return this; }
        public Builder workspaceSupplier(Supplier<AbstractWorkspaceExercise> s) {
            this.workspaceSupplier = s;
            this.type = Type.WORKSPACE;
            return this;
        }
        public Builder quizValidator(Function<Scanner, Boolean> v) {
            this.quizValidator = v;
            this.type = Type.QUIZ;
            return this;
        }
        public Builder challengeValidator(Function<Scanner, Boolean> v) {
            this.quizValidator = v;
            this.type = Type.CHALLENGE;
            return this;
        }

        public Exercise build() { return new Exercise(this); }
    }
}
