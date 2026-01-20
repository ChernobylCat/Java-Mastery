package com.javamastery.fundamentals.collections;

import java.util.*;

/**
 * COLLECTIONS FRAMEWORK DI JAVA
 * Framework untuk menyimpan dan memanipulasi grup objek.
 */
public class CollectionsDemo {

    public static void main(String[] args) {
        System.out.println("=== COLLECTIONS FRAMEWORK ===\n");

        listDemo();
        setDemo();
        mapDemo();
        queueDemo();
        iterationDemo();
        sortingDemo();
    }

    // LIST - Ordered, allows duplicates
    public static void listDemo() {
        System.out.println("📋 LIST (Ordered, Duplicates OK)");
        System.out.println("-".repeat(40));

        // ArrayList - fast random access
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apel");
        arrayList.add("Jeruk");
        arrayList.add("Mangga");
        arrayList.add("Apel"); // duplicate OK
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Get(1): " + arrayList.get(1));

        // LinkedList - fast insert/delete
        List<String> linkedList = new LinkedList<>();
        linkedList.add("Satu");
        linkedList.addFirst("Nol"); // khusus LinkedList
        linkedList.addLast("Dua");
        System.out.println("LinkedList: " + linkedList);

        // Common operations
        System.out.println("\nOperations:");
        System.out.println("Size: " + arrayList.size());
        System.out.println("Contains 'Jeruk': " + arrayList.contains("Jeruk"));
        System.out.println("IndexOf 'Mangga': " + arrayList.indexOf("Mangga"));

        arrayList.set(0, "Anggur"); // update
        arrayList.remove("Jeruk"); // remove by value
        System.out.println("After update: " + arrayList);
    }

    // SET - No duplicates
    public static void setDemo() {
        System.out.println("\n🎯 SET (No Duplicates)");
        System.out.println("-".repeat(40));

        // HashSet - unordered, fastest
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Java");
        hashSet.add("Python");
        hashSet.add("Java"); // duplicate - ignored
        hashSet.add("C++");
        System.out.println("HashSet: " + hashSet); // order tidak terjamin

        // LinkedHashSet - maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("First");
        linkedHashSet.add("Second");
        linkedHashSet.add("Third");
        System.out.println("LinkedHashSet: " + linkedHashSet);

        // TreeSet - sorted
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        System.out.println("TreeSet (sorted): " + treeSet);

        // Set operations
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("\nUnion: " + union);

        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
    }

    // MAP - Key-Value pairs
    public static void mapDemo() {
        System.out.println("\n🗺️ MAP (Key-Value)");
        System.out.println("-".repeat(40));

        // HashMap
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Andi", 85);
        scores.put("Budi", 90);
        scores.put("Citra", 78);
        System.out.println("HashMap: " + scores);

        // Access
        System.out.println("Budi's score: " + scores.get("Budi"));
        System.out.println("Contains 'Andi': " + scores.containsKey("Andi"));

        // getOrDefault
        int didiScore = scores.getOrDefault("Didi", 0);
        System.out.println("Didi's score (default 0): " + didiScore);

        // putIfAbsent
        scores.putIfAbsent("Andi", 100); // tidak update karena sudah ada
        scores.putIfAbsent("Eka", 88); // ditambahkan
        System.out.println("After putIfAbsent: " + scores);

        // Iterate keys and values
        System.out.println("\nIterasi:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }

        // TreeMap - sorted by key
        Map<String, String> treeMap = new TreeMap<>();
        treeMap.put("C", "Charlie");
        treeMap.put("A", "Alpha");
        treeMap.put("B", "Bravo");
        System.out.println("\nTreeMap (sorted): " + treeMap);
    }

    // QUEUE & DEQUE
    public static void queueDemo() {
        System.out.println("\n📥 QUEUE & DEQUE");
        System.out.println("-".repeat(40));

        // Queue - FIFO
        Queue<String> queue = new LinkedList<>();
        queue.offer("Pertama");
        queue.offer("Kedua");
        queue.offer("Ketiga");
        System.out.println("Queue: " + queue);
        System.out.println("Peek (lihat depan): " + queue.peek());
        System.out.println("Poll (ambil depan): " + queue.poll());
        System.out.println("After poll: " + queue);

        // PriorityQueue - elemen terkecil di depan
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        System.out.println("\nPriorityQueue poll order:");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();

        // Deque - double-ended
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Awal");
        deque.addLast("Akhir");
        deque.addFirst("Paling Awal");
        System.out.println("\nDeque: " + deque);
    }

    // ITERATION METHODS
    public static void iterationDemo() {
        System.out.println("\n🔄 ITERATION METHODS");
        System.out.println("-".repeat(40));

        List<String> list = Arrays.asList("A", "B", "C", "D");

        // 1. For-each loop
        System.out.print("For-each: ");
        for (String s : list) {
            System.out.print(s + " ");
        }
        System.out.println();

        // 2. Iterator
        System.out.print("Iterator: ");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 3. forEach method (Java 8+)
        System.out.print("forEach: ");
        list.forEach(s -> System.out.print(s + " "));
        System.out.println();

        // 4. Stream
        System.out.print("Stream: ");
        list.stream().forEach(s -> System.out.print(s + " "));
        System.out.println();
    }

    // SORTING
    public static void sortingDemo() {
        System.out.println("\n📊 SORTING");
        System.out.println("-".repeat(40));

        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));

        // Natural order
        Collections.sort(numbers);
        System.out.println("Ascending: " + numbers);

        // Reverse order
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending: " + numbers);

        // Custom Comparator
        List<String> names = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));

        // Sort by length
        names.sort((a, b) -> a.length() - b.length());
        System.out.println("By length: " + names);

        // Sort alphabetically using method reference
        names.sort(String::compareTo);
        System.out.println("Alphabetical: " + names);
    }
}
