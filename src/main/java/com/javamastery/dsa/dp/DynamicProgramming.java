package com.javamastery.dsa.dp;

import java.util.*;

/**
 * DYNAMIC PROGRAMMING
 * Teknik optimasi dengan memoization dan tabulation.
 */
public class DynamicProgramming {

    public static void main(String[] args) {
        System.out.println("=== DYNAMIC PROGRAMMING ===\n");

        fibonacciDemo();
        climbingStairsDemo();
        knapsackDemo();
        lcsDemo();
        editDistanceDemo();
        coinChangeDemo();
        lisDemo();
    }

    // FIBONACCI
    public static void fibonacciDemo() {
        System.out.println("🔢 FIBONACCI");
        System.out.println("-".repeat(40));

        int n = 10;

        // Recursive (exponential - O(2^n))
        System.out.println("Recursive fib(" + n + ") = " + fibRecursive(n));

        // Memoization (top-down)
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println("Memoized fib(" + n + ") = " + fibMemo(n, memo));

        // Tabulation (bottom-up)
        System.out.println("Tabulation fib(" + n + ") = " + fibTab(n));

        // Space optimized
        System.out.println("Optimized fib(" + n + ") = " + fibOptimized(n));
    }

    private static int fibRecursive(int n) {
        if (n <= 1)
            return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    private static int fibMemo(int n, int[] memo) {
        if (n <= 1)
            return n;
        if (memo[n] != -1)
            return memo[n];
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    private static int fibTab(int n) {
        if (n <= 1)
            return n;
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    private static int fibOptimized(int n) {
        if (n <= 1)
            return n;
        int prev2 = 0, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // CLIMBING STAIRS
    public static void climbingStairsDemo() {
        System.out.println("\n\n🪜 CLIMBING STAIRS");
        System.out.println("-".repeat(40));
        System.out.println("How many ways to climb n stairs (1 or 2 steps at a time)?");

        for (int n = 1; n <= 5; n++) {
            System.out.println("  stairs(" + n + ") = " + climbStairs(n) + " ways");
        }
    }

    private static int climbStairs(int n) {
        if (n <= 2)
            return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // 0/1 KNAPSACK
    public static void knapsackDemo() {
        System.out.println("\n\n🎒 0/1 KNAPSACK");
        System.out.println("-".repeat(40));

        int[] values = { 60, 100, 120 };
        int[] weights = { 10, 20, 30 };
        int capacity = 50;

        System.out.println("Items: values=" + Arrays.toString(values));
        System.out.println("       weights=" + Arrays.toString(weights));
        System.out.println("Capacity: " + capacity);

        int maxValue = knapsack(values, weights, capacity);
        System.out.println("Maximum value: " + maxValue);
    }

    private static int knapsack(int[] values, int[] weights, int W) {
        int n = values.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                            values[i - 1] + dp[i - 1][w - weights[i - 1]],
                            dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][W];
    }

    // LONGEST COMMON SUBSEQUENCE
    public static void lcsDemo() {
        System.out.println("\n\n📏 LONGEST COMMON SUBSEQUENCE");
        System.out.println("-".repeat(40));

        String s1 = "ABCDGH";
        String s2 = "AEDFHR";

        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);
        System.out.println("LCS length: " + lcs(s1, s2));
        System.out.println("LCS: " + getLCS(s1, s2));
    }

    private static int lcs(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    private static String getLCS(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Backtrack to find LCS
        StringBuilder sb = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                sb.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        return sb.reverse().toString();
    }

    // EDIT DISTANCE
    public static void editDistanceDemo() {
        System.out.println("\n\n✏️ EDIT DISTANCE (Levenshtein)");
        System.out.println("-".repeat(40));

        String s1 = "sunday";
        String s2 = "saturday";

        System.out.println("Transform \"" + s1 + "\" to \"" + s2 + "\"");
        System.out.println("Minimum operations: " + editDistance(s1, s2));
    }

    private static int editDistance(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++)
            dp[i][0] = i;
        for (int j = 0; j <= n; j++)
            dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], // replace
                            Math.min(dp[i - 1][j], // delete
                                    dp[i][j - 1])); // insert
                }
            }
        }
        return dp[m][n];
    }

    // COIN CHANGE
    public static void coinChangeDemo() {
        System.out.println("\n\n💰 COIN CHANGE");
        System.out.println("-".repeat(40));

        int[] coins = { 1, 2, 5 };
        int amount = 11;

        System.out.println("Coins: " + Arrays.toString(coins));
        System.out.println("Amount: " + amount);
        System.out.println("Minimum coins: " + coinChange(coins, amount));
        System.out.println("Number of ways: " + coinChangeWays(coins, amount));
    }

    private static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    private static int coinChangeWays(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }

    // LONGEST INCREASING SUBSEQUENCE
    public static void lisDemo() {
        System.out.println("\n\n📈 LONGEST INCREASING SUBSEQUENCE");
        System.out.println("-".repeat(40));

        int[] nums = { 10, 9, 2, 5, 3, 7, 101, 18 };

        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("LIS O(n²): " + lisN2(nums));
        System.out.println("LIS O(n log n): " + lisNLogN(nums));
    }

    private static int lisN2(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        return Arrays.stream(dp).max().orElse(1);
    }

    private static int lisNLogN(int[] nums) {
        List<Integer> sub = new ArrayList<>();
        for (int num : nums) {
            int pos = Collections.binarySearch(sub, num);
            if (pos < 0)
                pos = -(pos + 1);
            if (pos == sub.size()) {
                sub.add(num);
            } else {
                sub.set(pos, num);
            }
        }
        return sub.size();
    }
}
