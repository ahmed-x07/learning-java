package com.learnjava.topics.basics;

import com.learnjava.core.*;
import com.learnjava.workspace.basics.Ex03_Conditionals;

import java.util.List;

/**
 * Topic 3 — Conditionals
 *
 * <p>Covers: if/else if/else, switch statement, switch expression (Java 14+),
 * ternary operator, short-circuit evaluation.
 */
public final class ConditionalsTopic extends AbstractTopic {

    @Override public String getId()          { return "basics_conditionals"; }
    @Override public String getName()        { return "Conditionals"; }
    @Override public String getDescription() { return "if/else, switch, ternary, logical operators"; }
    @Override public Difficulty getDifficulty() { return Difficulty.BEGINNER; }
    @Override public Category getCategory()  { return Category.BASICS; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "if / else if / else",
                """
                The foundation of decision-making. Java evaluates top-to-bottom
                and executes ONLY the first true branch.""",
                """
                int score = 82;
                if      (score >= 90) System.out.println("A");
                else if (score >= 80) System.out.println("B");
                else if (score >= 70) System.out.println("C");
                else                  System.out.println("F");""",
                () -> {
                    int[] scores = {95, 83, 71, 55};
                    for (int score : scores) {
                        String grade;
                        if (score >= 90) grade = "A";
                        else if (score >= 80) grade = "B";
                        else if (score >= 70) grade = "C";
                        else grade = "F";
                        System.out.println("  score=" + score + " → " + grade);
                    }
                }
            ),

            ConceptSection.withDemo(
                "switch Statement (Classic)",
                """
                Better than a long if-else chain when testing ONE variable against
                multiple CONSTANT values. Don't forget 'break'!""",
                """
                int day = 3;
                switch (day) {
                    case 1: System.out.println("Monday");    break;
                    case 2: System.out.println("Tuesday");   break;
                    case 3: System.out.println("Wednesday"); break;
                    default: System.out.println("Other");
                }""",
                () -> {
                    for (int day = 1; day <= 4; day++) {
                        String name;
                        switch (day) {
                            case 1: name = "Monday";    break;
                            case 2: name = "Tuesday";   break;
                            case 3: name = "Wednesday"; break;
                            default: name = "Other";
                        }
                        System.out.println("  day " + day + " → " + name);
                    }
                }
            ),

            ConceptSection.withDemo(
                "switch Expression (Java 14+)",
                """
                Modern switch: no 'break' needed, returns a value directly.
                Arrow syntax (→) is clearer and less error-prone.""",
                """
                int day = 5;
                String name = switch (day) {
                    case 1 -> "Monday";
                    case 2 -> "Tuesday";
                    case 3 -> "Wednesday";
                    case 4 -> "Thursday";
                    case 5 -> "Friday";
                    default -> "Weekend";
                };
                System.out.println(name); // Friday""",
                () -> {
                    for (int day = 3; day <= 7; day++) {
                        String name = switch (day) {
                            case 1 -> "Monday"; case 2 -> "Tuesday";
                            case 3 -> "Wednesday"; case 4 -> "Thursday";
                            case 5 -> "Friday";
                            default -> "Weekend";
                        };
                        System.out.println("  day " + day + " → " + name);
                    }
                }
            ),

            ConceptSection.withDemo(
                "Ternary Operator",
                """
                Compact if-else for simple expressions.
                Syntax:  condition ? valueIfTrue : valueIfFalse
                Use it for simple assignments — avoid nesting ternaries.""",
                """
                int age = 20;
                String status = (age >= 18) ? "Adult" : "Minor";
                System.out.println(status); // Adult""",
                () -> {
                    int[] ages = {12, 17, 18, 25};
                    for (int age : ages) {
                        String s = (age >= 18) ? "Adult" : "Minor";
                        System.out.println("  age=" + age + " → " + s);
                    }
                }
            ),

            ConceptSection.withDemo(
                "Logical Operators & Short-Circuit",
                """
                &&  → AND  (both must be true); short-circuits on first false
                ||  → OR   (at least one must be true); short-circuits on first true
                !   → NOT  (inverts)
                Short-circuit: if &&'s left is false, right is NEVER evaluated.""",
                """
                int x = 5;
                // Short-circuit prevents NullPointerException:
                String s = null;
                if (s != null && s.length() > 0) { /* safe */ }

                // || short-circuit
                boolean valid = (x > 0) || (1/0 > 0); // right never runs!""",
                () -> {
                    System.out.println("  true && false = " + (true && false));
                    System.out.println("  true || false = " + (true || false));
                    System.out.println("  !true         = " + (!true));
                    String s = null;
                    boolean safe = (s != null && s.length() > 3);
                    System.out.println("  null check safe? " + safe + "  (no NPE thanks to &&)");
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("basics_conditionals_01")
                .title("Grade Calculator Quiz")
                .description("Design the logic for a grade calculator before coding it.")
                .xp(25)
                .instruction("Answer the logic questions, then implement in the workspace.")
                .hint("Think: what range does each grade cover?")
                .solution("""
                    90-100 → A,  80-89 → B,  70-79 → C,  60-69 → D,  <60 → F
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;
                    ui.print("\n  Q1: Score = 75. What grade? (A/B/C/D/F)");
                    if (ui.prompt(sc, "Answer").trim().equalsIgnoreCase("C")) {
                        ui.success("Correct! 75 falls in 70-79 → C"); ok++;
                    } else ui.error("Expected C (range 70-79)");

                    ui.print("\n  Q2: Score = 90. What condition is TRUE?");
                    ui.print("      a) score > 90   b) score >= 90   c) score == 90");
                    String a2 = ui.prompt(sc, "a/b/c").trim().toLowerCase();
                    if (a2.equals("b")) { ui.success("Correct! >= includes 90 itself."); ok++; }
                    else ui.error("Answer: b) score >= 90");

                    ui.print("\n  Q3: Which should you check FIRST in an if-else chain?");
                    ui.print("      a) lowest range (0-59)   b) highest range (90-100)");
                    String a3 = ui.prompt(sc, "a/b").trim().toLowerCase();
                    if (a3.equals("b")) { ui.success("Correct! Check highest first to avoid overlapping."); ok++; }
                    else ui.error("Answer: b — check the highest threshold first.");

                    return ok >= 2;
                })
                .build(),

            Exercise.builder()
                .id("basics_conditionals_02")
                .title("Grade Calculator + Month Days")
                .description("Implement a grade calculator and month-length calculator.")
                .xp(60)
                .instruction("Open:  workspace/basics/Ex03_Conditionals.java")
                .instruction("Implement getGrade(score) and daysInMonth(month, year).")
                .hint("Use switch expression for daysInMonth — it's cleaner than if-else.")
                .hint("Leap year rule: divisible by 4, EXCEPT centuries, UNLESS divisible by 400.")
                .solution("""
                    public String getGrade(int score) {
                        if      (score >= 90) return "A";
                        else if (score >= 80) return "B";
                        else if (score >= 70) return "C";
                        else if (score >= 60) return "D";
                        else                  return "F";
                    }
                    public int daysInMonth(int month, int year) {
                        return switch (month) {
                            case 1,3,5,7,8,10,12 -> 31;
                            case 4,6,9,11         -> 30;
                            case 2 -> isLeapYear(year) ? 29 : 28;
                            default -> throw new IllegalArgumentException("Invalid month");
                        };
                    }
                    """)
                .workspaceFile("workspace/basics/Ex03_Conditionals.java")
                .workspaceSupplier(Ex03_Conditionals::new)
                .build()
        );
    }
}
