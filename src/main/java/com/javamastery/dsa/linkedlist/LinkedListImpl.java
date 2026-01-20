package com.javamastery.dsa.linkedlist;

/**
 * LINKED LIST IMPLEMENTATION
 * Singly dan Doubly Linked List dengan operasi lengkap.
 */
public class LinkedListImpl {

    public static void main(String[] args) {
        System.out.println("=== LINKED LIST ===\n");

        singlyLinkedListDemo();
        doublyLinkedListDemo();
        linkedListProblems();
    }

    public static void singlyLinkedListDemo() {
        System.out.println("📋 SINGLY LINKED LIST");
        System.out.println("-".repeat(40));

        SinglyLinkedList list = new SinglyLinkedList();

        // Insert operations
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBeginning(5);
        list.insertAt(2, 15);

        System.out.print("After insertions: ");
        list.display(); // 5 -> 10 -> 15 -> 20 -> 30

        // Delete operations
        list.deleteAtBeginning();
        System.out.print("After delete first: ");
        list.display();

        list.deleteAtEnd();
        System.out.print("After delete last: ");
        list.display();

        list.deleteValue(15);
        System.out.print("After delete 15: ");
        list.display();

        // Search
        System.out.println("Contains 20? " + list.contains(20));
        System.out.println("Contains 100? " + list.contains(100));
        System.out.println("Size: " + list.size());

        // Reverse
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        System.out.print("Before reverse: ");
        list.display();
        list.reverse();
        System.out.print("After reverse: ");
        list.display();
    }

    public static void doublyLinkedListDemo() {
        System.out.println("\n\n📋 DOUBLY LINKED LIST");
        System.out.println("-".repeat(40));

        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insertAtEnd(10);
        dll.insertAtEnd(20);
        dll.insertAtEnd(30);
        dll.insertAtBeginning(5);

        System.out.print("Forward: ");
        dll.displayForward();

        System.out.print("Backward: ");
        dll.displayBackward();

        dll.deleteValue(20);
        System.out.print("After delete 20: ");
        dll.displayForward();
    }

    public static void linkedListProblems() {
        System.out.println("\n\n🧩 LINKED LIST PROBLEMS");
        System.out.println("-".repeat(40));

        // Problem 1: Find middle element
        SinglyLinkedList list = new SinglyLinkedList();
        for (int i = 1; i <= 5; i++)
            list.insertAtEnd(i * 10);

        System.out.print("List: ");
        list.display();
        System.out.println("Middle element: " + list.findMiddle());

        // Problem 2: Detect cycle (Floyd's algorithm)
        System.out.println("Has cycle? " + list.hasCycle());

        // Problem 3: Find nth from end
        System.out.println("2nd from end: " + list.nthFromEnd(2));
    }
}

// =============================================================================
// SINGLY LINKED LIST
// =============================================================================

class SinglyLinkedList {
    private Node head;
    private int size;

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public void insertAt(int index, int data) {
        if (index < 0 || index > size)
            return;
        if (index == 0) {
            insertAtBeginning(data);
            return;
        }

        Node newNode = new Node(data);
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    public void deleteAtBeginning() {
        if (head == null)
            return;
        head = head.next;
        size--;
    }

    public void deleteAtEnd() {
        if (head == null)
            return;
        if (head.next == null) {
            head = null;
            size--;
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        size--;
    }

    public void deleteValue(int data) {
        if (head == null)
            return;
        if (head.data == data) {
            head = head.next;
            size--;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
            size--;
        }
    }

    public boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data)
                return true;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void reverse() {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    // Floyd's Cycle Detection
    public boolean hasCycle() {
        if (head == null)
            return false;
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }

    // Find middle using slow/fast pointers
    public int findMiddle() {
        if (head == null)
            return -1;
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    // Find nth node from end
    public int nthFromEnd(int n) {
        Node first = head, second = head;
        for (int i = 0; i < n; i++) {
            if (first == null)
                return -1;
            first = first.next;
        }
        while (first != null) {
            first = first.next;
            second = second.next;
        }
        return second.data;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null)
                System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}

// =============================================================================
// DOUBLY LINKED LIST
// =============================================================================

class DoublyLinkedList {
    private DNode head;
    private DNode tail;

    private static class DNode {
        int data;
        DNode prev;
        DNode next;

        DNode(int data) {
            this.data = data;
        }
    }

    public void insertAtBeginning(int data) {
        DNode newNode = new DNode(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void insertAtEnd(int data) {
        DNode newNode = new DNode(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void deleteValue(int data) {
        DNode current = head;
        while (current != null) {
            if (current.data == data) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;
                }
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;
                }
                return;
            }
            current = current.next;
        }
    }

    public void displayForward() {
        DNode current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null)
                System.out.print(" <-> ");
            current = current.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        DNode current = tail;
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null)
                System.out.print(" <-> ");
            current = current.prev;
        }
        System.out.println();
    }
}
