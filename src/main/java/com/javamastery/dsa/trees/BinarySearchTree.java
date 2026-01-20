package com.javamastery.dsa.trees;

import java.util.*;

/**
 * BINARY SEARCH TREE IMPLEMENTATION
 * BST dengan operasi insert, delete, search, dan traversals.
 */
public class BinarySearchTree {

    public static void main(String[] args) {
        System.out.println("=== BINARY SEARCH TREE ===\n");

        BST bst = new BST();

        // Insert
        int[] values = { 50, 30, 70, 20, 40, 60, 80 };
        for (int val : values) {
            bst.insert(val);
        }

        System.out.println("BST created with: " + Arrays.toString(values));
        System.out.println("       50       ");
        System.out.println("      /  \\     ");
        System.out.println("    30    70    ");
        System.out.println("   / \\   / \\  ");
        System.out.println("  20 40 60 80   ");

        // Traversals
        System.out.println("\nTRAVERSALS:");
        System.out.print("Inorder (sorted): ");
        bst.inorder();

        System.out.print("Preorder: ");
        bst.preorder();

        System.out.print("Postorder: ");
        bst.postorder();

        System.out.print("Level order (BFS): ");
        bst.levelOrder();

        // Search
        System.out.println("\nSEARCH:");
        System.out.println("Search 40: " + bst.search(40));
        System.out.println("Search 100: " + bst.search(100));

        // Min/Max
        System.out.println("\nMIN/MAX:");
        System.out.println("Min: " + bst.findMin());
        System.out.println("Max: " + bst.findMax());

        // Height
        System.out.println("\nPROPERTIES:");
        System.out.println("Height: " + bst.height());
        System.out.println("Node count: " + bst.count());

        // Delete
        System.out.println("\nDELETE:");
        System.out.println("Deleting 20 (leaf)...");
        bst.delete(20);
        System.out.print("Inorder: ");
        bst.inorder();

        System.out.println("Deleting 30 (one child)...");
        bst.delete(30);
        System.out.print("Inorder: ");
        bst.inorder();

        System.out.println("Deleting 50 (two children - root)...");
        bst.delete(50);
        System.out.print("Inorder: ");
        bst.inorder();

        // LCA, Validation
        bstProblems();
    }

    public static void bstProblems() {
        System.out.println("\n\n🧩 BST PROBLEMS");
        System.out.println("-".repeat(40));

        BST bst = new BST();
        for (int val : new int[] { 20, 10, 30, 5, 15, 25, 35 }) {
            bst.insert(val);
        }

        // Validate BST
        System.out.println("Is valid BST: " + bst.isValidBST());

        // LCA
        System.out.println("LCA of 5 and 15: " + bst.lca(5, 15));
        System.out.println("LCA of 5 and 35: " + bst.lca(5, 35));

        // Kth smallest
        System.out.println("3rd smallest: " + bst.kthSmallest(3));
    }
}

class BST {
    private TreeNode root;

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // INSERT
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private TreeNode insertRec(TreeNode node, int val) {
        if (node == null)
            return new TreeNode(val);
        if (val < node.val)
            node.left = insertRec(node.left, val);
        else if (val > node.val)
            node.right = insertRec(node.right, val);
        return node;
    }

    // DELETE
    public void delete(int val) {
        root = deleteRec(root, val);
    }

    private TreeNode deleteRec(TreeNode node, int val) {
        if (node == null)
            return null;

        if (val < node.val) {
            node.left = deleteRec(node.left, val);
        } else if (val > node.val) {
            node.right = deleteRec(node.right, val);
        } else {
            // Found node to delete
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;

            // Two children: get inorder successor
            node.val = findMinVal(node.right);
            node.right = deleteRec(node.right, node.val);
        }
        return node;
    }

    // SEARCH
    public boolean search(int val) {
        return searchRec(root, val);
    }

    private boolean searchRec(TreeNode node, int val) {
        if (node == null)
            return false;
        if (val == node.val)
            return true;
        return val < node.val ? searchRec(node.left, val) : searchRec(node.right, val);
    }

    // TRAVERSALS
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode node) {
        if (node == null)
            return;
        inorderRec(node.left);
        System.out.print(node.val + " ");
        inorderRec(node.right);
    }

    public void preorder() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(TreeNode node) {
        if (node == null)
            return;
        System.out.print(node.val + " ");
        preorderRec(node.left);
        preorderRec(node.right);
    }

    public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(TreeNode node) {
        if (node == null)
            return;
        postorderRec(node.left);
        postorderRec(node.right);
        System.out.print(node.val + " ");
    }

    public void levelOrder() {
        if (root == null)
            return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if (node.left != null)
                queue.offer(node.left);
            if (node.right != null)
                queue.offer(node.right);
        }
        System.out.println();
    }

    // MIN/MAX
    public int findMin() {
        return findMinVal(root);
    }

    private int findMinVal(TreeNode node) {
        while (node.left != null)
            node = node.left;
        return node.val;
    }

    public int findMax() {
        TreeNode node = root;
        while (node.right != null)
            node = node.right;
        return node.val;
    }

    // HEIGHT
    public int height() {
        return heightRec(root);
    }

    private int heightRec(TreeNode node) {
        if (node == null)
            return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    // COUNT
    public int count() {
        return countRec(root);
    }

    private int countRec(TreeNode node) {
        if (node == null)
            return 0;
        return 1 + countRec(node.left) + countRec(node.right);
    }

    // VALIDATE BST
    public boolean isValidBST() {
        return isValidRec(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValidRec(TreeNode node, long min, long max) {
        if (node == null)
            return true;
        if (node.val <= min || node.val >= max)
            return false;
        return isValidRec(node.left, min, node.val) &&
                isValidRec(node.right, node.val, max);
    }

    // LCA (Lowest Common Ancestor)
    public int lca(int p, int q) {
        return lcaRec(root, p, q).val;
    }

    private TreeNode lcaRec(TreeNode node, int p, int q) {
        if (node == null)
            return null;
        if (p < node.val && q < node.val)
            return lcaRec(node.left, p, q);
        if (p > node.val && q > node.val)
            return lcaRec(node.right, p, q);
        return node;
    }

    // KTH SMALLEST
    public int kthSmallest(int k) {
        int[] count = { 0 };
        int[] result = { 0 };
        kthSmallestRec(root, k, count, result);
        return result[0];
    }

    private void kthSmallestRec(TreeNode node, int k, int[] count, int[] result) {
        if (node == null)
            return;
        kthSmallestRec(node.left, k, count, result);
        count[0]++;
        if (count[0] == k) {
            result[0] = node.val;
            return;
        }
        kthSmallestRec(node.right, k, count, result);
    }
}
