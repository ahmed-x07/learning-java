# Adding a New Topic to the Framework

This guide explains exactly how to add a new learning topic — theory, live demos, exercises,
and a guide file — in 4 steps. No other files need to change.

---

## What You Need to Build

| File | Purpose |
|------|---------|
| `topics/[category]/YourTopic.java` | Theory sections + live demos + exercises wired to the terminal runner |
| `workspace/[category]/ExNN_YourTopic.java` | The TODO exercise file the learner edits |
| `CONTRIBUTING_TOPIC.md` (this file) | You're reading it |
| One line in `TopicRegistry.java` | Registers the topic so it appears in the menu |

Optionally:
| `guides/NN_YourTopic.md` | Workbook-style markdown guide (see existing guides/ for format) |

---

## Step 0: Choose Your Metadata

Decide these values before you start — you'll use them in multiple places.

| Field | Example | Rules |
|-------|---------|-------|
| `id` | `"intermediate_fileio"` | `category_topicname`, lowercase, no spaces |
| `getName()` | `"File I/O"` | Display name shown in the menu |
| `Category` | `Category.INTERMEDIATE` | One of: `BASICS` `OOP` `INTERMEDIATE` `ADVANCED` |
| `Difficulty` | `Difficulty.INTERMEDIATE` | One of: `BEGINNER` `INTERMEDIATE` `ADVANCED` |
| exercise number | `15` | Next number after the last existing exercise (currently 14) |

---

## Step 1: Copy and Edit the Topic Class

Copy `src/main/java/com/learnjava/topics/TopicTemplate.java` into the right category folder:

```
src/main/java/com/learnjava/topics/
    basics/          ← BEGINNER topics
    oop/             ← Classes, Inheritance, Interfaces, Polymorphism
    intermediate/    ← Collections, Exceptions, Generics, File I/O ...
    advanced/        ← Streams, Threading, Patterns ...
```

Rename the file and class to match your topic, e.g. `FileIOTopic.java`.

Then fill in every `// FILL:` comment inside the file:

1. **Package declaration** — match the folder you chose
2. **Metadata methods** — id, name, description, difficulty, category
3. **`getConceptSections()`** — add 3–6 sections, each with theory text + a live runnable demo
4. **`getExercises()`** — add 2–4 exercises (quiz + workspace + optional challenge)

---

## Step 2: Copy and Edit the Exercise File

Copy `src/main/java/com/learnjava/workspace/ExTemplate.java` into the matching folder:

```
src/main/java/com/learnjava/workspace/
    basics/
    oop/
    intermediate/
    advanced/
```

Rename to `ExNN_YourTopic.java` (e.g. `Ex15_FileIO.java`). Then:

1. Update the package declaration
2. Update the class name
3. Write 4–6 tasks inside `solve()` — each task has a `section()` header, some TODOs, and self-check assertions
4. The `main()` method is already there — learners can right-click → Run immediately

**Self-check assertion reference:**

```java
assertEquals("expected", actual, "message shown on fail");
assertEquals(42, count, "count should be 42");
assertEquals(3.14, result, 0.01, "result within delta");
assertTrue(condition, "condition should be true");
assertFalse(condition, "condition should be false");
assertNotNull(value, "value should not be null");
```

---

## Step 3: Register the Topic (One Line)

Open `src/main/java/com/learnjava/engine/TopicRegistry.java` and add your topic to `buildRegistry()`:

```java
private List<Topic> buildRegistry() {
    return List.of(
        // Basics
        new VariablesTopic(),
        // ...

        // Intermediate
        new CollectionsTopic(),
        new ExceptionsTopic(),
        new GenericsTopic(),
        new FileIOTopic(),    // ← add your topic here, in the right category block

        // Advanced
        new StreamsTopic(),
        // ...
    );
}
```

Also add the import at the top:
```java
import com.learnjava.topics.intermediate.FileIOTopic;
```

That's it. Run `mvn compile` to confirm everything compiles, then `mvn exec:java` to see your topic in the menu.

---

## Step 4: Write the Exercise IDs Consistently

Exercise IDs must be unique across the entire framework. Follow this pattern:

```
{category}_{topicname}_{two-digit-number}
```

Examples:
```
"intermediate_fileio_01"   ← quiz exercise
"intermediate_fileio_02"   ← workspace exercise
"intermediate_fileio_03"   ← challenge exercise
```

---

## Concept Section Recipes

**Theory only (no runnable demo):**
```java
ConceptSection.of(
    "Section Title",
    "Explanation text here.\nUse \\n for line breaks.\n  \\u2022 bullet point",
    "// example code shown to learner\nString s = \"hello\";"
)
```

**Theory + live demo (preferred):**
```java
ConceptSection.withDemo(
    "Section Title",
    "Explanation text here.",
    "// code shown to learner\nSystem.out.println(\"hello\");",
    () -> {
        // this actually RUNS when learner presses 'd' for demo
        System.out.println("  hello");
    }
)
```

> The code snippet and the demo lambda should match — one is displayed, the other runs.

---

## Exercise Recipes

**Quiz exercise** (interactive Q&A, no file editing):
```java
Exercise.builder()
    .id("category_topic_01")
    .title("Short descriptive title")
    .description("What this exercise tests.")
    .xp(20)
    .instruction("Instruction line shown to learner.")
    .hint("Hint 1 — shown on request.")
    .hint("Hint 2 — shown on second request.")
    .solution("The expected answer or explanation.")
    .quizValidator(sc -> {
        ConsoleUI ui = ConsoleUI.getInstance();
        ui.print("Question text here:");
        String answer = ui.prompt(sc, "Answer").trim();
        boolean correct = answer.equalsIgnoreCase("expected");
        if (correct) ui.success("Correct!");
        else         ui.error("Expected: expected");
        return correct;
    })
    .build()
```

**Workspace exercise** (learner edits a .java file):
```java
Exercise.builder()
    .id("category_topic_02")
    .title("Short descriptive title")
    .description("What the learner will implement.")
    .xp(40)
    .instruction("Open  ExNN_YourTopic.java  in the workspace.")
    .instruction("Fill in the TODOs and run the file.")
    .hint("Hint about the first TODO.")
    .solution("Complete solution code here.")
    .workspaceFile("workspace/[category]/ExNN_YourTopic.java")
    .workspaceSupplier(ExNN_YourTopic::new)
    .build()
```

**XP guide:** Quiz = 20 XP, Workspace = 40 XP, Challenge = 60 XP

---

## Checklist Before You're Done

- [ ] Topic class compiles with no errors
- [ ] Exercise file compiles, right-click → Run shows tasks with ✗ FAIL (TODOs not yet filled)
- [ ] After filling in all TODOs, right-click → Run shows all ✓ PASS
- [ ] Topic appears in the terminal menu (`mvn exec:java`)
- [ ] Exercise IDs are unique (grep the project for your id to confirm)
- [ ] XP is set on every exercise
