package com.learnjava.topics.advanced;

import com.learnjava.core.*;
import com.learnjava.workspace.advanced.Ex12_Streams;

import java.util.*;
import java.util.stream.*;

/**
 * Topic 12 — Streams API
 *
 * <p>Covers: Stream pipeline, lazy evaluation, filter/map/reduce,
 * flatMap, collect, groupingBy, partitioningBy, Optional, method references.
 */
public final class StreamsTopic extends AbstractTopic {

    @Override public String getId()          { return "advanced_streams"; }
    @Override public String getName()        { return "Streams API"; }
    @Override public String getDescription() { return "Stream pipelines, filter/map/reduce, collectors, flatMap"; }
    @Override public Difficulty getDifficulty() { return Difficulty.ADVANCED; }
    @Override public Category getCategory()  { return Category.ADVANCED; }

    @Override
    public List<ConceptSection> getConceptSections() {
        return List.of(

            ConceptSection.withDemo(
                "Stream Pipeline Anatomy",
                """
                A Stream is a PIPELINE — data flows through stages:
                  Source → Intermediate ops (lazy) → Terminal op (triggers execution)

                  Source:         collection.stream(), Arrays.stream(), Stream.of()
                  Intermediate:   filter, map, flatMap, sorted, distinct, limit, peek
                  Terminal:       collect, forEach, reduce, count, findFirst, anyMatch

                KEY: Streams do NOT modify the original collection.
                     Intermediate ops are LAZY — only run when terminal is called.""",
                """
                List<String> names = List.of("Alice", "Bob", "Charlie", "Anna");
                List<String> result = names.stream()
                    .filter(s -> s.startsWith("A"))      // Alice, Anna
                    .map(String::toUpperCase)             // ALICE, ANNA
                    .sorted()                             // ALICE, ANNA
                    .collect(Collectors.toList());
                System.out.println(result); // [ALICE, ANNA]""",
                () -> {
                    List<String> names = List.of("Alice", "Bob", "Charlie", "Anna", "Aaron");
                    List<String> res = names.stream()
                            .filter(s -> s.startsWith("A"))
                            .map(String::toUpperCase)
                            .sorted()
                            .collect(Collectors.toList());
                    System.out.println("  filter(A*) → upper → sorted: " + res);
                }
            ),

            ConceptSection.withDemo(
                "map vs flatMap",
                """
                map(f)     — transforms each element: Stream<T> → Stream<R>
                flatMap(f) — transforms AND flattens: Stream<Stream<T>> → Stream<T>

                Use flatMap when each element produces a collection you want merged.""",
                """
                // map: each word → uppercased word
                List<String> words = List.of("hello", "world");
                words.stream().map(String::toUpperCase).forEach(System.out::println);
                // HELLO, WORLD

                // flatMap: each sentence → individual words
                List<String> sentences = List.of("hello world", "foo bar");
                sentences.stream()
                    .flatMap(s -> Arrays.stream(s.split(" ")))
                    .forEach(System.out::println);
                // hello, world, foo, bar""",
                () -> {
                    List<String> sentences = List.of("the quick fox", "jumps over");
                    List<String> words = sentences.stream()
                            .flatMap(s -> Arrays.stream(s.split(" ")))
                            .collect(Collectors.toList());
                    System.out.println("  flatMap sentences → words: " + words);
                }
            ),

            ConceptSection.withDemo(
                "reduce & collect",
                """
                reduce  — fold elements into a single value
                collect — materialise stream into a collection / String / Map

                Common collectors:
                  Collectors.toList()
                  Collectors.toSet()
                  Collectors.joining(", ")
                  Collectors.groupingBy(classifier)
                  Collectors.counting()
                  Collectors.summingInt(mapper)""",
                """
                List<Integer> nums = List.of(1,2,3,4,5);

                int sum = nums.stream().reduce(0, Integer::sum);  // 15

                String csv = nums.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ")); // "1, 2, 3, 4, 5"

                Map<Boolean, List<Integer>> split = nums.stream()
                    .collect(Collectors.partitioningBy(n -> n % 2 == 0));""",
                () -> {
                    List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
                    int sum = nums.stream().reduce(0, Integer::sum);
                    String csv = nums.stream().map(String::valueOf).collect(Collectors.joining(", "));
                    Map<Boolean, List<Integer>> part = nums.stream()
                            .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                    System.out.println("  sum:    " + sum);
                    System.out.println("  csv:    " + csv);
                    System.out.println("  even:   " + part.get(true));
                    System.out.println("  odd:    " + part.get(false));
                }
            ),

            ConceptSection.withDemo(
                "groupingBy & Downstream Collectors",
                """
                groupingBy groups elements by a classifier into Map<K, List<V>>.
                Add a downstream collector to aggregate the groups.""",
                """
                record Product(String category, String name, double price) {}

                List<Product> products = List.of(
                    new Product("Books", "Java Guide", 29.99),
                    new Product("Books", "Clean Code", 35.00),
                    new Product("Tools", "IntelliJ", 299.0)
                );
                // Group by category, get average price
                Map<String, Double> avgByCategory = products.stream()
                    .collect(Collectors.groupingBy(
                        Product::category,
                        Collectors.averagingDouble(Product::price)
                    ));""",
                () -> {
                    record Emp(String dept, String name, double salary) {}
                    List<Emp> emps = List.of(
                            new Emp("Eng", "Alice", 90000),
                            new Emp("Eng", "Bob",   80000),
                            new Emp("HR",  "Carol", 70000)
                    );
                    Map<String, Double> avgSalary = emps.stream()
                            .collect(Collectors.groupingBy(Emp::dept,
                                    Collectors.averagingDouble(Emp::salary)));
                    System.out.println("  avg salary by dept: " + avgSalary);

                    Map<String, Long> count = emps.stream()
                            .collect(Collectors.groupingBy(Emp::dept, Collectors.counting()));
                    System.out.println("  count by dept:      " + count);
                }
            ),

            ConceptSection.withDemo(
                "Optional — Null-Safe Programming",
                """
                Optional<T> is a container that may or may not hold a value.
                Eliminates NullPointerException when a value might be absent.
                  • Optional.of(value)       → value must not be null
                  • Optional.ofNullable(x)   → wraps null-safe
                  • Optional.empty()         → no value
                  • isPresent(), get(), orElse(), orElseThrow(), map(), ifPresent()""",
                """
                Optional<String> opt = findUserById(42);
                String name = opt.orElse("Unknown");           // safe default
                int len  = opt.map(String::length).orElse(0);  // safe transform
                opt.ifPresent(n -> System.out.println("Hi, " + n));""",
                () -> {
                    Optional<String> present = Optional.of("Alice");
                    Optional<String> empty   = Optional.empty();
                    System.out.println("  present.orElse(\"?\")          = " + present.orElse("?"));
                    System.out.println("  empty.orElse(\"Unknown\")      = " + empty.orElse("Unknown"));
                    System.out.println("  present.map(String::length)  = " + present.map(String::length).orElse(0));
                }
            )
        );
    }

    @Override
    public List<Exercise> getExercises() {
        return List.of(

            Exercise.builder()
                .id("advanced_streams_01")
                .title("Stream Pipeline Quiz")
                .description("Predict stream output and choose correct operators.")
                .xp(40)
                .hint("filter keeps elements that return TRUE. map transforms each element.")
                .hint("collect(Collectors.toList()) creates an ArrayList from the stream.")
                .solution("""
                    Q1: [4, 16]  — filter even (2,4), map to square (4,16)
                    Q2: flatMap  — used when each element produces a collection to merge
                    Q3: groupingBy
                    """)
                .quizValidator(sc -> {
                    ConsoleUI ui = ConsoleUI.getInstance();
                    int ok = 0;

                    ui.print("\n  Q1: What does this produce?");
                    ui.codeBlock("""
                        List.of(1,2,3,4,5).stream()
                            .filter(n -> n % 2 == 0)
                            .map(n -> n * n)
                            .collect(Collectors.toList())""");
                    String a1 = ui.prompt(sc, "Result list").trim();
                    if (a1.contains("4") && a1.contains("16") && !a1.contains("1")) {
                        ui.success("Correct! Filter keeps 2,4 → square gives 4,16"); ok++;
                    } else ui.error("Expected [4, 16]");

                    ui.print("\n  Q2: To merge a List<List<String>> into a flat List<String>, use...");
                    ui.print("      a) map   b) flatMap   c) reduce");
                    String a2 = ui.prompt(sc, "a/b/c").trim().toLowerCase();
                    if (a2.equals("b")) { ui.success("Correct! flatMap flattens nested collections."); ok++; }
                    else ui.error("b) flatMap — it both transforms AND flattens.");

                    return ok >= 1;
                })
                .build(),

            Exercise.builder()
                .id("advanced_streams_02")
                .title("Employee Analytics with Streams")
                .description("Solve three real-world analytics tasks using Stream API.")
                .xp(100)
                .instruction("Open:  workspace/advanced/Ex12_Streams.java")
                .instruction("Implement: topEarners(n), averageSalaryByDept(), seniorEmployees(years).")
                .hint("topEarners: sorted by salary desc, limit n, collect to list")
                .hint("averageSalaryByDept: groupingBy + Collectors.averagingDouble")
                .hint("seniorEmployees: filter by yearsOfExperience >= years, collect to list")
                .solution("""
                    public List<Employee> topEarners(List<Employee> emps, int n) {
                        return emps.stream()
                            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                            .limit(n)
                            .collect(Collectors.toList());
                    }
                    public Map<String, Double> averageSalaryByDept(List<Employee> emps) {
                        return emps.stream()
                            .collect(Collectors.groupingBy(Employee::getDept,
                                     Collectors.averagingDouble(Employee::getSalary)));
                    }
                    public List<Employee> seniorEmployees(List<Employee> emps, int years) {
                        return emps.stream()
                            .filter(e -> e.getYearsExp() >= years)
                            .collect(Collectors.toList());
                    }
                    """)
                .workspaceFile("workspace/advanced/Ex12_Streams.java")
                .workspaceSupplier(Ex12_Streams::new)
                .build()
        );
    }
}
