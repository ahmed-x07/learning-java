package com.learnjava.core;

/**
 * High-level grouping for topic modules.
 */
public enum Category {
    BASICS("Basics", "Core syntax, data types, control flow"),
    OOP("Object-Oriented Programming", "Classes, inheritance, polymorphism, abstraction"),
    INTERMEDIATE("Intermediate Java", "Collections, exceptions, generics, file I/O"),
    ADVANCED("Advanced Java", "Streams, concurrency, design patterns");

    private final String label;
    private final String description;

    Category(String label, String description) {
        this.label = label;
        this.description = description;
    }

    public String getLabel()       { return label; }
    public String getDescription() { return description; }

    @Override
    public String toString() { return label; }
}
