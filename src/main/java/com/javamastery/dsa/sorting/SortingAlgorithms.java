package com.javamastery.dsa.sorting;

import java.util.*;

/**
 * SORTING ALGORITHMS
 * Implementasi berbagai algoritma sorting dengan analisis kompleksitas.
 */
public class SortingAlgorithms {

    public static void main(String[] args) {
        System.out.println("=== SORTING ALGORITHMS ===\n");

        int[] original = { 64, 34, 25, 12, 22, 11, 90 };

        demonstrateSort("Bubble Sort", original.clone(), SortingAlgorithms::bubbleSort);
        demonstrateSort("Selection Sort", original.clone(), SortingAlgorithms::selectionSort);
        demonstrateSort("Insertion Sort", original.clone(), SortingAlgorithms::insertionSort);
        demonstrateSort("Merge Sort", original.clone(), SortingAlgorithms::mergeSort);
        demonstrateSort("Quick Sort", original.clone(), SortingAlgorithms::quickSort);
        demonstrateSort("Heap Sort", original.clone(), SortingAlgorithms::heapSort);

        countingSortDemo();
        radixSortDemo();

        complexityComparison();
    }

    private static void demonstrateSort(String name, int[] arr, java.util.function.Consumer<int[]> sortFn) {
        System.out.println("📊 " + name.toUpperCase());
        System.out.println("-".repeat(40));
        System.out.println("Before: " + Arrays.toString(arr));
        sortFn.accept(arr);
        System.out.println("After:  " + Arrays.toString(arr));
        System.out.println();
    }

    // BUBBLE SORT - O(n²)
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break; // Already sorted
        }
    }

    // SELECTION SORT - O(n²)
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap minimum with first unsorted
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // INSERTION SORT - O(n²)
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // MERGE SORT - O(n log n)
    public static void mergeSort(int[] arr) {
        if (arr.length < 2)
            return;
        mergeSortHelper(arr, 0, arr.length - 1);
    }

    private static void mergeSortHelper(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortHelper(arr, left, mid);
            mergeSortHelper(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int[] leftArr = Arrays.copyOfRange(arr, left, mid + 1);
        int[] rightArr = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;
        while (i < leftArr.length && j < rightArr.length) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }
        while (i < leftArr.length)
            arr[k++] = leftArr[i++];
        while (j < rightArr.length)
            arr[k++] = rightArr[j++];
    }

    // QUICK SORT - O(n log n) average
    public static void quickSort(int[] arr) {
        quickSortHelper(arr, 0, arr.length - 1);
    }

    private static void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // HEAP SORT - O(n log n)
    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Extract elements from heap
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;
        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    // COUNTING SORT - O(n + k)
    public static void countingSortDemo() {
        System.out.println("📊 COUNTING SORT");
        System.out.println("-".repeat(40));

        int[] arr = { 4, 2, 2, 8, 3, 3, 1 };
        System.out.println("Before: " + Arrays.toString(arr));

        int max = Arrays.stream(arr).max().orElse(0);
        int[] count = new int[max + 1];

        for (int num : arr)
            count[num]++;

        int idx = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) {
                arr[idx++] = i;
            }
        }

        System.out.println("After:  " + Arrays.toString(arr));
        System.out.println("(Best for small range of integers)\n");
    }

    // RADIX SORT - O(d * (n + k))
    public static void radixSortDemo() {
        System.out.println("📊 RADIX SORT");
        System.out.println("-".repeat(40));

        int[] arr = { 170, 45, 75, 90, 802, 24, 2, 66 };
        System.out.println("Before: " + Arrays.toString(arr));

        int max = Arrays.stream(arr).max().orElse(0);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }

        System.out.println("After:  " + Arrays.toString(arr));
        System.out.println("(Sorts digit by digit from LSD to MSD)\n");
    }

    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int num : arr)
            count[(num / exp) % 10]++;
        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // COMPLEXITY COMPARISON
    public static void complexityComparison() {
        System.out.println("📈 COMPLEXITY COMPARISON");
        System.out.println("-".repeat(60));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Algorithm", "Best", "Average", "Worst", "Space"));
        System.out.println("-".repeat(60));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Bubble", "O(n)", "O(n²)", "O(n²)", "O(1)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Selection", "O(n²)", "O(n²)", "O(n²)", "O(1)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Insertion", "O(n)", "O(n²)", "O(n²)", "O(1)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Merge", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Quick", "O(n log n)", "O(n log n)", "O(n²)", "O(log n)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Heap", "O(n log n)", "O(n log n)", "O(n log n)", "O(1)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Counting", "O(n+k)", "O(n+k)", "O(n+k)", "O(k)"));
        System.out.println(String.format("%-15s %-12s %-12s %-12s %-8s",
                "Radix", "O(d(n+k))", "O(d(n+k))", "O(d(n+k))", "O(n+k)"));
    }
}
