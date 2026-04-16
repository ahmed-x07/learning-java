package com.learnjava;

import com.learnjava.engine.LearningEngine;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║          ☕  Java Learning Framework — Version 1.0                   ║
 * ║                                                                      ║
 * ║   Beginner → Advanced  |  Hands-On  |  Interactive  |  Progressive  ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * <p>This is the SINGLE entry point for the entire learning system.
 * Run it, pick a topic, learn, code, earn XP.
 *
 * <p>How to run:
 * <pre>
 *   Maven:   mvn exec:java -Dexec.mainClass=com.learnjava.MainRunner
 *   IntelliJ: Click the green ▶ button next to this class
 *   VS Code:  Run → Start Debugging (or click "Run" above main)
 *   Terminal: mvn package  then  java -jar target/java-learning-framework.jar
 * </pre>
 */
public final class MainRunner {

    public static void main(String[] args) {
        new LearningEngine().start();
    }
}
