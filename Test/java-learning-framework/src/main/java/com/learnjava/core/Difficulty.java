package com.learnjava.core;

/**
 * Difficulty levels for topics and exercises.
 * Controls XP rewards and unlock requirements.
 */
public enum Difficulty {
    BEGINNER("Beginner", "★☆☆☆", 1),
    INTERMEDIATE("Intermediate", "★★☆☆", 2),
    ADVANCED("Advanced", "★★★☆", 3),
    EXPERT("Expert", "★★★★", 4);

    private final String label;
    private final String stars;
    private final int level;

    Difficulty(String label, String stars, int level) {
        this.label = label;
        this.stars = stars;
        this.level = level;
    }

    public String getLabel()  { return label; }
    public String getStars()  { return stars; }
    public int    getLevel()  { return level; }

    @Override
    public String toString() { return label + " " + stars; }
}
