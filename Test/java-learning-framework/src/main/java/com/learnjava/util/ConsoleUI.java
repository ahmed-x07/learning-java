package com.learnjava.util;

import java.util.Scanner;

/**
 * Centralised terminal UI layer.
 *
 * <p>All output and input goes through this class so visual style is consistent
 * across every topic and exercise. Uses ANSI escape codes which are supported by
 * IntelliJ, VS Code, and Windows Terminal out of the box.
 */
public final class ConsoleUI {

    // ─── ANSI constants ───────────────────────────────────────────────────
    public static final String RESET    = "\u001B[0m";
    public static final String BOLD     = "\u001B[1m";
    public static final String DIM      = "\u001B[2m";
    public static final String ITALIC   = "\u001B[3m";
    public static final String UNDER    = "\u001B[4m";

    public static final String BLACK    = "\u001B[30m";
    public static final String RED      = "\u001B[31m";
    public static final String GREEN    = "\u001B[32m";
    public static final String YELLOW   = "\u001B[33m";
    public static final String BLUE     = "\u001B[34m";
    public static final String MAGENTA  = "\u001B[35m";
    public static final String CYAN     = "\u001B[36m";
    public static final String WHITE    = "\u001B[37m";

    public static final String BG_BLUE    = "\u001B[44m";
    public static final String BG_GREEN   = "\u001B[42m";
    public static final String BG_MAGENTA = "\u001B[45m";
    public static final String BG_CYAN    = "\u001B[46m";

    private static final ConsoleUI INSTANCE = new ConsoleUI();
    private ConsoleUI() {}
    public static ConsoleUI getInstance() { return INSTANCE; }

    // ─── High-level layout ────────────────────────────────────────────────

    /** Full-width welcome banner. */
    public void welcomeBanner(String title, String subtitle) {
        int w = 60;
        String border = "═".repeat(w);
        System.out.println("\n" + CYAN + BOLD + "╔" + border + "╗");
        System.out.println("║" + centre(title,    w) + "║");
        System.out.println("║" + centre(subtitle, w) + "║");
        System.out.println("╚" + border + "╝" + RESET + "\n");
    }

    /** Full-width header box for a topic. */
    public void topicHeader(String name, com.learnjava.core.Difficulty diff,
                             com.learnjava.core.Category cat) {
        int w = 60;
        String top    = "┌" + "─".repeat(w) + "┐";
        String bottom = "└" + "─".repeat(w) + "┘";
        System.out.println("\n" + MAGENTA + BOLD + top);
        System.out.println("│" + centre("TOPIC: " + name.toUpperCase(), w) + "│");
        System.out.println("│" + centre(cat + "  │  " + diff, w) + "│");
        System.out.println(bottom + RESET + "\n");
    }

    /** Thin section header. */
    public void header(String title) {
        System.out.println("\n" + CYAN + BOLD + "── " + title + " " + "─".repeat(Math.max(0, 50 - title.length())) + RESET);
    }

    /** Concept section title. */
    public void conceptTitle(String title) {
        System.out.println("\n" + YELLOW + BOLD + "▸ " + title + RESET);
    }

    /** Section label (bold, no line). */
    public void sectionLabel(String label) {
        System.out.println(BOLD + "  " + label + ":" + RESET);
    }

    /** Menu block with options. */
    public void sectionMenu(String[] options) {
        System.out.println("\n" + DIM + "  ┌─────────────────────────────────┐" + RESET);
        for (String opt : options) {
            System.out.println(DIM + "  │ " + RESET + opt);
        }
        System.out.println(DIM + "  └─────────────────────────────────┘" + RESET);
    }

    /** Exercise header with XP info. */
    public void exerciseHeader(String title, com.learnjava.core.Exercise.Type type,
                                int xp, boolean done) {
        String doneTag = done ? green(" [COMPLETED]") : "";
        System.out.println("\n" + BLUE + BOLD + "◆ EXERCISE: " + title + doneTag + RESET);
        System.out.printf("  Type: %-12s  Reward: %s+%d XP%s%n",
                type, YELLOW, xp, RESET);
        System.out.println("  " + "─".repeat(50));
    }

    /** Code block in a dim bordered box. */
    public void codeBlock(String code) {
        System.out.println(DIM + "\n  ┌──── Code ─────────────────────────────────────┐" + RESET);
        for (String line : code.split("\n")) {
            System.out.println(DIM + "  │ " + RESET + CYAN + line + RESET);
        }
        System.out.println(DIM + "  └───────────────────────────────────────────────┘" + RESET);
    }

    /** Demo box that wraps the output of a live demo. */
    public void demoBox(String title) {
        System.out.println("\n" + BG_CYAN + BLACK + BOLD + "  ▶ " + title + "  " + RESET);
        System.out.println(DIM + "  " + "─".repeat(52) + RESET);
    }

    /** XP award banner. */
    public void xpBanner(int earned, int total) {
        System.out.println("\n" + BG_GREEN + BLACK + BOLD
                + "   ✓ EXERCISE COMPLETE!  +" + earned + " XP  (Total: " + total + " XP)   "
                + RESET + "\n");
    }

    /** Progress bar. */
    public void progressBar(int current, int max, int width) {
        int filled = max == 0 ? 0 : (int) ((current * (double) width) / max);
        filled = Math.min(filled, width);
        String bar = GREEN + "█".repeat(filled) + DIM + "░".repeat(width - filled) + RESET;
        System.out.printf("  [%s]  %d%%\n", bar, max == 0 ? 0 : (current * 100 / max));
    }

    // ─── Colour helpers ───────────────────────────────────────────────────

    public String green(String s)   { return GREEN   + s + RESET; }
    public String red(String s)     { return RED     + s + RESET; }
    public String yellow(String s)  { return YELLOW  + s + RESET; }
    public String cyan(String s)    { return CYAN    + s + RESET; }
    public String magenta(String s) { return MAGENTA + s + RESET; }
    public String bold(String s)    { return BOLD    + s + RESET; }
    public String dim(String s)     { return DIM     + s + RESET; }

    // ─── Status messages ──────────────────────────────────────────────────

    public void success(String msg) { System.out.println(GREEN  + "  ✓ " + msg + RESET); }
    public void error(String msg)   { System.out.println(RED    + "  ✗ " + msg + RESET); }
    public void warn(String msg)    { System.out.println(YELLOW + "  ⚠ " + msg + RESET); }
    public void info(String msg)    { System.out.println(CYAN   + "  ℹ " + msg + RESET); }
    public void print(String msg)   { System.out.println(msg); }

    // ─── Input ────────────────────────────────────────────────────────────

    public String prompt(Scanner scanner, String label) {
        if (!label.isBlank()) {
            System.out.print(BOLD + "\n  " + label + " › " + RESET);
        } else {
            System.out.print(BOLD + "  › " + RESET);
        }
        return scanner.nextLine();
    }

    // ─── Utility ──────────────────────────────────────────────────────────

    private String centre(String text, int width) {
        // Strip ANSI codes for length measurement
        String plain = text.replaceAll("\u001B\\[[;\\d]*m", "");
        int pad = Math.max(0, width - plain.length());
        int left  = pad / 2;
        int right = pad - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }

    public void separator() {
        System.out.println(DIM + "  " + "─".repeat(52) + RESET);
    }

    public void blank() { System.out.println(); }
}
