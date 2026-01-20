package com.javamastery.fundamentals.lambdas;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * LAMBDA EXPRESSIONS & STREAM API
 * Functional programming di Java 8+.
 */
public class LambdaStreams {

    public static void main(String[] args) {
        System.out.println("=== LAMBDA & STREAMS ===\n");

        lambdaBasics();
        functionalInterfaces();
        streamOperations();
        streamCollectors();
        optionalDemo();
    }

    // LAMBDA BASICS
    public static void lambdaBasics() {
        System.out.println("λ LAMBDA BASICS");
        System.out.println("-".repeat(40));

        // Sebelum Lambda (anonymous class)
        Runnable runnable1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class");
            }
        };

        // Dengan Lambda
        Runnable runnable2 = () -> System.out.println("Hello from lambda!");

        runnable1.run();
        runnable2.run();

        // Lambda dengan parameter
        List<String> names = Arrays.asList("Andi", "Budi", "Citra");

        // Single parameter - tanpa parentheses
        names.forEach(name -> System.out.println("Hello, " + name));

        // Method reference
        System.out.println("\nMethod Reference:");
        names.forEach(System.out::println);

        // Comparator dengan lambda
        List<String> sorted = new ArrayList<>(names);
        sorted.sort((a, b) -> b.compareTo(a)); // descending
        System.out.println("Sorted desc: " + sorted);
    }

    // FUNCTIONAL INTERFACES
    public static void functionalInterfaces() {
        System.out.println("\n📦 FUNCTIONAL INTERFACES");
        System.out.println("-".repeat(40));

        // Predicate - test condition (T -> boolean)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));
        System.out.println("Is 7 even? " + isEven.test(7));

        // Function - transform (T -> R)
        Function<String, Integer> strLength = s -> s.length();
        System.out.println("Length of 'Hello': " + strLength.apply("Hello"));

        // Consumer - perform action (T -> void)
        Consumer<String> printer = s -> System.out.println(">> " + s);
        printer.accept("This is a message");

        // Supplier - provide value (() -> T)
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println("Random: " + randomNum.get());

        // BiFunction - transform with 2 inputs ((T, U) -> R)
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("5 + 3 = " + add.apply(5, 3));

        // UnaryOperator - same type transform (T -> T)
        UnaryOperator<Integer> square = n -> n * n;
        System.out.println("Square of 5: " + square.apply(5));

        // Combining predicates
        Predicate<Integer> greaterThan10 = n -> n > 10;
        Predicate<Integer> lessThan20 = n -> n < 20;
        Predicate<Integer> between = greaterThan10.and(lessThan20);
        System.out.println("15 between 10-20? " + between.test(15));
    }

    // STREAM OPERATIONS
    public static void streamOperations() {
        System.out.println("\n🌊 STREAM OPERATIONS");
        System.out.println("-".repeat(40));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // filter - filter elemen
        System.out.print("Even numbers: ");
        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // map - transform elemen
        System.out.print("Squared: ");
        numbers.stream()
                .map(n -> n * n)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // reduce - combine elemen
        int sum = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);

        // sorted
        List<Integer> unsorted = Arrays.asList(5, 2, 8, 1, 9);
        List<Integer> sorted = unsorted.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);

        // limit & skip
        System.out.print("Skip 3, take 4: ");
        numbers.stream().skip(3).limit(4).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // distinct
        List<Integer> withDups = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        List<Integer> unique = withDups.stream().distinct().collect(Collectors.toList());
        System.out.println("Distinct: " + unique);

        // findFirst, findAny
        Optional<Integer> first = numbers.stream().filter(n -> n > 5).findFirst();
        System.out.println("First > 5: " + first.orElse(-1));

        // anyMatch, allMatch, noneMatch
        boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        System.out.println("Any even? " + anyEven + ", All positive? " + allPositive);

        // count, min, max
        long count = numbers.stream().filter(n -> n > 5).count();
        int max = numbers.stream().max(Integer::compare).orElse(0);
        System.out.println("Count > 5: " + count + ", Max: " + max);
    }

    // STREAM COLLECTORS
    public static void streamCollectors() {
        System.out.println("\n📊 COLLECTORS");
        System.out.println("-".repeat(40));

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Ana", "Brian");

        // toList
        List<String> filtered = names.stream()
                .filter(s -> s.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println("Start with A: " + filtered);

        // toSet
        Set<Integer> lengths = names.stream()
                .map(String::length)
                .collect(Collectors.toSet());
        System.out.println("Unique lengths: " + lengths);

        // joining
        String joined = names.stream().collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);

        // groupingBy
        Map<Integer, List<String>> byLength = names.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("By length: " + byLength);

        // partitioningBy
        Map<Boolean, List<String>> partitioned = names.stream()
                .collect(Collectors.partitioningBy(s -> s.length() > 3));
        System.out.println("Length > 3: " + partitioned);

        // summarizing
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        IntSummaryStatistics stats = nums.stream()
                .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("Stats: sum=" + stats.getSum() +
                ", avg=" + stats.getAverage() +
                ", min=" + stats.getMin() +
                ", max=" + stats.getMax());
    }

    // OPTIONAL
    public static void optionalDemo() {
        System.out.println("\n❓ OPTIONAL");
        System.out.println("-".repeat(40));

        // Creating Optional
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);

        // Check and get
        System.out.println("present.isPresent(): " + present.isPresent());
        System.out.println("empty.isPresent(): " + empty.isPresent());

        // orElse - default value
        System.out.println("empty.orElse(\"default\"): " + empty.orElse("default"));

        // orElseGet - lazy default
        String value = empty.orElseGet(() -> "computed default");
        System.out.println("orElseGet: " + value);

        // ifPresent - conditional action
        present.ifPresent(v -> System.out.println("Value is: " + v));

        // map - transform if present
        Optional<Integer> length = present.map(String::length);
        System.out.println("Length: " + length.orElse(0));

        // filter
        Optional<String> longString = present.filter(s -> s.length() > 3);
        System.out.println("Filtered: " + longString.orElse("too short"));
    }
}
