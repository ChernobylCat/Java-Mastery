package com.javamastery.dsa.arrays;

import java.util.*;

/**
 * ARRAY OPERATIONS & TECHNIQUES
 * Teknik-teknik penting untuk menangani array.
 */
public class ArrayOperations {

    public static void main(String[] args) {
        System.out.println("=== ARRAY OPERATIONS ===\n");

        basicOperations();
        twoPointersTechnique();
        slidingWindow();
        prefixSum();
        kadaneAlgorithm();
    }

    // BASIC OPERATIONS
    public static void basicOperations() {
        System.out.println("📦 BASIC ARRAY OPERATIONS");
        System.out.println("-".repeat(40));

        // Declaration & Initialization
        int[] arr1 = new int[5]; // Default values: 0
        int[] arr2 = { 1, 2, 3, 4, 5 }; // Direct init
        int[] arr3 = new int[] { 10, 20, 30 }; // Anonymous array

        System.out.println("arr2: " + Arrays.toString(arr2));

        // Access & Modify
        arr2[0] = 100;
        System.out.println("After arr2[0] = 100: " + Arrays.toString(arr2));

        // Common operations
        int[] nums = { 5, 2, 8, 1, 9, 3 };
        System.out.println("\nOriginal: " + Arrays.toString(nums));

        // Sort
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        System.out.println("Sorted: " + Arrays.toString(sorted));

        // Binary Search (on sorted array)
        int index = Arrays.binarySearch(sorted, 5);
        System.out.println("Index of 5: " + index);

        // Fill
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Filled with 7: " + Arrays.toString(filled));

        // Copy
        int[] copy = Arrays.copyOf(nums, nums.length);
        int[] partial = Arrays.copyOfRange(nums, 1, 4);
        System.out.println("Partial copy [1-4): " + Arrays.toString(partial));

        // Find min/max
        int max = Arrays.stream(nums).max().orElse(0);
        int min = Arrays.stream(nums).min().orElse(0);
        System.out.println("Min: " + min + ", Max: " + max);

        // Reverse
        int[] reversed = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            reversed[i] = nums[nums.length - 1 - i];
        }
        System.out.println("Reversed: " + Arrays.toString(reversed));
    }

    // TWO POINTERS TECHNIQUE
    public static void twoPointersTechnique() {
        System.out.println("\n\n👆👆 TWO POINTERS TECHNIQUE");
        System.out.println("-".repeat(40));

        // Problem 1: Find pair with target sum (sorted array)
        int[] sorted = { 1, 2, 3, 4, 6, 8, 9 };
        int target = 10;

        System.out.println("Array: " + Arrays.toString(sorted));
        System.out.println("Find pair with sum = " + target);

        int left = 0, right = sorted.length - 1;
        while (left < right) {
            int sum = sorted[left] + sorted[right];
            if (sum == target) {
                System.out.println("Found: " + sorted[left] + " + " + sorted[right]);
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        // Problem 2: Remove duplicates from sorted array
        int[] withDups = { 1, 1, 2, 2, 2, 3, 4, 4, 5 };
        System.out.println("\nRemove duplicates from: " + Arrays.toString(withDups));

        int unique = removeDuplicates(withDups.clone());
        System.out.println("Unique elements count: " + unique);

        // Problem 3: Reverse array in-place
        int[] toReverse = { 1, 2, 3, 4, 5 };
        System.out.println("\nReverse in-place: " + Arrays.toString(toReverse));
        reverseArray(toReverse);
        System.out.println("Result: " + Arrays.toString(toReverse));
    }

    private static int removeDuplicates(int[] nums) {
        if (nums.length == 0)
            return 0;
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1;
    }

    private static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // SLIDING WINDOW
    public static void slidingWindow() {
        System.out.println("\n\n🪟 SLIDING WINDOW");
        System.out.println("-".repeat(40));

        // Problem: Maximum sum subarray of size k
        int[] nums = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Find max sum of subarray with size k = " + k);

        // Calculate sum of first window
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {
            windowSum = windowSum - nums[i - k] + nums[i]; // slide: remove left, add right
            maxSum = Math.max(maxSum, windowSum);
        }

        System.out.println("Maximum sum: " + maxSum);

        // Problem 2: Longest substring without repeating chars
        String s = "abcabcbb";
        System.out.println("\nLongest substring without repeating in \"" + s + "\"");
        int longest = lengthOfLongestSubstring(s);
        System.out.println("Length: " + longest);
    }

    private static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // PREFIX SUM
    public static void prefixSum() {
        System.out.println("\n\n📊 PREFIX SUM");
        System.out.println("-".repeat(40));

        int[] nums = { 1, 2, 3, 4, 5 };
        System.out.println("Array: " + Arrays.toString(nums));

        // Build prefix sum array
        int[] prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        System.out.println("Prefix sum: " + Arrays.toString(prefix));

        // Range sum query [1, 3] (inclusive, 0-indexed)
        int left = 1, right = 3;
        int rangeSum = prefix[right + 1] - prefix[left];
        System.out.println("Sum from index " + left + " to " + right + ": " + rangeSum);

        // Sum from index 0 to 4
        int totalSum = prefix[5] - prefix[0];
        System.out.println("Sum from 0 to 4: " + totalSum);
    }

    // KADANE'S ALGORITHM - Maximum Subarray Sum
    public static void kadaneAlgorithm() {
        System.out.println("\n\n🏆 KADANE'S ALGORITHM");
        System.out.println("-".repeat(40));

        int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Find maximum subarray sum");

        int maxSoFar = nums[0];
        int maxEndingHere = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maxEndingHere + nums[i]) {
                maxEndingHere = nums[i];
                tempStart = i;
            } else {
                maxEndingHere = maxEndingHere + nums[i];
            }

            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("Maximum sum: " + maxSoFar);
        System.out.println("Subarray: " + Arrays.toString(
                Arrays.copyOfRange(nums, start, end + 1)));
    }
}
