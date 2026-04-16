package com.learnjava.progress;

/**
 * XP-to-level mapping and achievement thresholds.
 *
 * <p>Levels keep the learner motivated with visible milestones.
 */
public final class XPSystem {

    private XPSystem() {}

    public record LevelInfo(int level, String title, int xpRequired, String badge) {}

    private static final LevelInfo[] LEVELS = {
        new LevelInfo(1,  "Syntax Apprentice",  0,    "🌱"),
        new LevelInfo(2,  "Code Cadet",         100,  "📖"),
        new LevelInfo(3,  "Logic Builder",      250,  "🔨"),
        new LevelInfo(4,  "OOP Practitioner",   500,  "⚙️ "),
        new LevelInfo(5,  "Exception Handler",  800,  "🛡️ "),
        new LevelInfo(6,  "Collection Master",  1200, "🗃️ "),
        new LevelInfo(7,  "Stream Engineer",    1800, "🌊"),
        new LevelInfo(8,  "Concurrency Pilot",  2500, "🚀"),
        new LevelInfo(9,  "Pattern Architect",  3500, "🏛️ "),
        new LevelInfo(10, "Java Grandmaster",   5000, "👑"),
    };

    public static LevelInfo getLevel(int xp) {
        LevelInfo current = LEVELS[0];
        for (LevelInfo l : LEVELS) {
            if (xp >= l.xpRequired()) current = l;
        }
        return current;
    }

    public static LevelInfo getNextLevel(int xp) {
        for (LevelInfo l : LEVELS) {
            if (xp < l.xpRequired()) return l;
        }
        return LEVELS[LEVELS.length - 1]; // already max
    }

    public static int progressToNextLevel(int xp) {
        LevelInfo current = getLevel(xp);
        LevelInfo next    = getNextLevel(xp);
        if (current.level() == next.level()) return 100; // max level
        int range = next.xpRequired() - current.xpRequired();
        int done  = xp - current.xpRequired();
        return (int) ((done * 100.0) / range);
    }

    public static String getSummary(int xp) {
        LevelInfo cur  = getLevel(xp);
        LevelInfo next = getNextLevel(xp);
        int pct        = progressToNextLevel(xp);
        if (cur.level() == next.level()) {
            return cur.badge() + " Lv." + cur.level() + " " + cur.title() + " — MAX LEVEL";
        }
        return cur.badge() + " Lv." + cur.level() + " " + cur.title()
                + "  →  " + pct + "% to Lv." + next.level() + " (" + next.title() + ")";
    }
}
