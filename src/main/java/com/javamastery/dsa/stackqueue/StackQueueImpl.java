package com.javamastery.dsa.stackqueue;

import java.util.*;

/**
 * STACK & QUEUE IMPLEMENTATION
 * Implementasi dan aplikasi Stack dan Queue.
 */
public class StackQueueImpl {

    public static void main(String[] args) {
        System.out.println("=== STACK & QUEUE ===\n");

        stackDemo();
        queueDemo();
        stackApplications();
        queueApplications();
    }

    // STACK DEMO
    public static void stackDemo() {
        System.out.println("📚 STACK (LIFO - Last In First Out)");
        System.out.println("-".repeat(40));

        // Custom Stack implementation
        ArrayStack stack = new ArrayStack(5);

        // Push operations
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("After push 10, 20, 30:");
        stack.display();

        // Peek
        System.out.println("Peek (top element): " + stack.peek());

        // Pop
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop:");
        stack.display();

        // Using Java's Stack
        System.out.println("\nUsing Java Stack:");
        Stack<String> javaStack = new Stack<>();
        javaStack.push("A");
        javaStack.push("B");
        javaStack.push("C");
        System.out.println("Stack: " + javaStack);
        System.out.println("Pop: " + javaStack.pop());
        System.out.println("After: " + javaStack);

        // Using Deque as Stack (recommended)
        System.out.println("\nUsing Deque as Stack (recommended):");
        Deque<Integer> dequeStack = new ArrayDeque<>();
        dequeStack.push(1);
        dequeStack.push(2);
        dequeStack.push(3);
        System.out.println("Stack: " + dequeStack);
    }

    // QUEUE DEMO
    public static void queueDemo() {
        System.out.println("\n\n📥 QUEUE (FIFO - First In First Out)");
        System.out.println("-".repeat(40));

        // Custom Queue implementation
        ArrayQueue queue = new ArrayQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("After enqueue 10, 20, 30:");
        queue.display();

        System.out.println("Front: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        System.out.println("After dequeue:");
        queue.display();

        // Using Java's Queue
        System.out.println("\nUsing Java Queue (LinkedList):");
        Queue<String> javaQueue = new LinkedList<>();
        javaQueue.offer("First");
        javaQueue.offer("Second");
        javaQueue.offer("Third");
        System.out.println("Queue: " + javaQueue);
        System.out.println("Poll: " + javaQueue.poll());
        System.out.println("After: " + javaQueue);

        // Priority Queue
        System.out.println("\nPriority Queue (min-heap):");
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);
        System.out.print("Poll order: ");
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
        System.out.println();
    }

    // STACK APPLICATIONS
    public static void stackApplications() {
        System.out.println("\n\n🎯 STACK APPLICATIONS");
        System.out.println("-".repeat(40));

        // 1. Balanced Parentheses
        System.out.println("1. Balanced Parentheses:");
        String[] expressions = { "({[]})", "({[})", "((()))", "(]" };
        for (String expr : expressions) {
            System.out.println("   \"" + expr + "\" -> " + isBalanced(expr));
        }

        // 2. Reverse String
        System.out.println("\n2. Reverse String using Stack:");
        String original = "Hello";
        System.out.println("   \"" + original + "\" -> \"" + reverseString(original) + "\"");

        // 3. Evaluate Postfix
        System.out.println("\n3. Evaluate Postfix Expression:");
        String postfix = "2 3 + 4 *"; // (2+3)*4 = 20
        System.out.println("   \"" + postfix + "\" = " + evaluatePostfix(postfix));

        // 4. Next Greater Element
        System.out.println("\n4. Next Greater Element:");
        int[] arr = { 4, 5, 2, 25 };
        int[] nge = nextGreaterElement(arr);
        System.out.println("   Array: " + Arrays.toString(arr));
        System.out.println("   NGE: " + Arrays.toString(nge));
    }

    private static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty())
                    return false;
                char open = stack.pop();
                if ((c == ')' && open != '(') ||
                        (c == '}' && open != '{') ||
                        (c == ']' && open != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static String reverseString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray())
            stack.push(c);
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty())
            sb.append(stack.pop());
        return sb.toString();
    }

    private static int evaluatePostfix(String expr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : expr.split(" ")) {
            if (token.matches("-?\\d+")) {
                stack.push(Integer.parseInt(token));
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(a + b);
                        break;
                    case "-":
                        stack.push(a - b);
                        break;
                    case "*":
                        stack.push(a * b);
                        break;
                    case "/":
                        stack.push(a / b);
                        break;
                }
            }
        }
        return stack.pop();
    }

    private static int[] nextGreaterElement(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                result[stack.pop()] = arr[i];
            }
            stack.push(i);
        }
        return result;
    }

    // QUEUE APPLICATIONS
    public static void queueApplications() {
        System.out.println("\n\n🎯 QUEUE APPLICATIONS");
        System.out.println("-".repeat(40));

        // 1. Generate Binary Numbers
        System.out.println("1. Generate Binary Numbers 1 to n:");
        System.out.println("   " + Arrays.toString(generateBinary(5)));

        // 2. Implement Stack using 2 Queues
        System.out.println("\n2. Stack using 2 Queues:");
        StackUsingQueues stackQ = new StackUsingQueues();
        stackQ.push(1);
        stackQ.push(2);
        stackQ.push(3);
        System.out.println("   Pop: " + stackQ.pop()); // 3
        System.out.println("   Pop: " + stackQ.pop()); // 2
    }

    private static String[] generateBinary(int n) {
        String[] result = new String[n];
        Queue<String> queue = new LinkedList<>();
        queue.offer("1");

        for (int i = 0; i < n; i++) {
            String front = queue.poll();
            result[i] = front;
            queue.offer(front + "0");
            queue.offer(front + "1");
        }
        return result;
    }
}

// Custom Array Stack
class ArrayStack {
    private int[] arr;
    private int top;
    private int capacity;

    public ArrayStack(int capacity) {
        this.capacity = capacity;
        this.arr = new int[capacity];
        this.top = -1;
    }

    public void push(int data) {
        if (top == capacity - 1) {
            System.out.println("Stack Overflow!");
            return;
        }
        arr[++top] = data;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow!");
            return -1;
        }
        return arr[top--];
    }

    public int peek() {
        if (isEmpty())
            return -1;
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void display() {
        System.out.print("Stack: [");
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + (i < top ? ", " : ""));
        }
        System.out.println("] <- top");
    }
}

// Custom Array Queue (Circular)
class ArrayQueue {
    private int[] arr;
    private int front, rear, size, capacity;

    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.arr = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void enqueue(int data) {
        if (size == capacity) {
            System.out.println("Queue Full!");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Empty!");
            return -1;
        }
        int data = arr[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty())
            return -1;
        return arr[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void display() {
        System.out.print("Queue: front -> [");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;
            System.out.print(arr[idx] + (i < size - 1 ? ", " : ""));
        }
        System.out.println("] <- rear");
    }
}

// Stack using 2 Queues
class StackUsingQueues {
    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    public void push(int x) {
        q2.offer(x);
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
        // Swap q1 and q2
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    public int pop() {
        return q1.poll();
    }

    public int top() {
        return q1.peek();
    }
}
