package com.learnjava.core;

/**
 * A concept section within a topic.
 * Each section contains an explanation, an optional code snippet, and
 * an optional live-demo runnable that is executed inside the framework JVM.
 */
public record ConceptSection(
        String title,
        String explanation,
        String codeSnippet,
        Runnable liveDemo
) {
    /** Convenience factory — no live demo. */
    public static ConceptSection of(String title, String explanation, String codeSnippet) {
        return new ConceptSection(title, explanation, codeSnippet, null);
    }

    /** Convenience factory — with live demo. */
    public static ConceptSection withDemo(String title, String explanation, String codeSnippet, Runnable demo) {
        return new ConceptSection(title, explanation, codeSnippet, demo);
    }

    public boolean hasDemo()        { return liveDemo != null; }
    public boolean hasCodeSnippet() { return codeSnippet != null && !codeSnippet.isBlank(); }
}
