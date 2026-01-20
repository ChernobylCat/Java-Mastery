package com.javamastery.dsa.graphs;

import java.util.*;

/**
 * GRAPH ALGORITHMS
 * Representasi graph dan algoritma-algoritma penting.
 */
public class GraphAlgorithms {

    public static void main(String[] args) {
        System.out.println("=== GRAPH ALGORITHMS ===\n");

        graphRepresentation();
        bfsDfs();
        dijkstraDemo();
        topologicalSortDemo();
        cycleDetection();
    }

    // GRAPH REPRESENTATION
    public static void graphRepresentation() {
        System.out.println("📐 GRAPH REPRESENTATION");
        System.out.println("-".repeat(40));

        // Adjacency List (more space efficient)
        System.out.println("\n1. Adjacency List:");
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        addEdge(adjList, 0, 1);
        addEdge(adjList, 0, 2);
        addEdge(adjList, 1, 2);
        addEdge(adjList, 2, 3);

        for (int node : adjList.keySet()) {
            System.out.println("   " + node + " -> " + adjList.get(node));
        }

        // Adjacency Matrix
        System.out.println("\n2. Adjacency Matrix:");
        int V = 4;
        int[][] matrix = new int[V][V];
        matrix[0][1] = matrix[1][0] = 1;
        matrix[0][2] = matrix[2][0] = 1;
        matrix[1][2] = matrix[2][1] = 1;
        matrix[2][3] = matrix[3][2] = 1;

        System.out.print("   ");
        for (int i = 0; i < V; i++)
            System.out.print(i + " ");
        System.out.println();
        for (int i = 0; i < V; i++) {
            System.out.print("   " + i + " ");
            for (int j = 0; j < V; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void addEdge(Map<Integer, List<Integer>> adj, int u, int v) {
        adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
        adj.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
    }

    // BFS & DFS
    public static void bfsDfs() {
        System.out.println("\n\n🔍 BFS & DFS TRAVERSAL");
        System.out.println("-".repeat(40));

        Graph g = new Graph(6);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);
        g.addEdge(2, 4);
        g.addEdge(3, 5);
        g.addEdge(4, 5);

        System.out.println("Graph:");
        System.out.println("   0 --- 1 --- 3");
        System.out.println("   |     |     |");
        System.out.println("   2 --- 4 --- 5");

        System.out.print("\nBFS from 0: ");
        g.bfs(0);

        System.out.print("DFS from 0: ");
        g.dfs(0);
    }

    // DIJKSTRA'S ALGORITHM
    public static void dijkstraDemo() {
        System.out.println("\n\n📏 DIJKSTRA'S SHORTEST PATH");
        System.out.println("-".repeat(40));

        WeightedGraph wg = new WeightedGraph(5);
        wg.addEdge(0, 1, 4);
        wg.addEdge(0, 2, 1);
        wg.addEdge(2, 1, 2);
        wg.addEdge(1, 3, 1);
        wg.addEdge(2, 3, 5);
        wg.addEdge(3, 4, 3);

        System.out.println("Weighted Graph:");
        System.out.println("   0 --4-- 1 --1-- 3 --3-- 4");
        System.out.println("   |      /       |");
        System.out.println("   1    2         5");
        System.out.println("   |  /           |");
        System.out.println("   2 -------------+");

        int source = 0;
        int[] dist = wg.dijkstra(source);

        System.out.println("\nShortest distances from " + source + ":");
        for (int i = 0; i < dist.length; i++) {
            System.out.println("   To " + i + ": " + dist[i]);
        }
    }

    // TOPOLOGICAL SORT
    public static void topologicalSortDemo() {
        System.out.println("\n\n📊 TOPOLOGICAL SORT (DAG)");
        System.out.println("-".repeat(40));

        DirectedGraph dg = new DirectedGraph(6);
        dg.addEdge(5, 2);
        dg.addEdge(5, 0);
        dg.addEdge(4, 0);
        dg.addEdge(4, 1);
        dg.addEdge(2, 3);
        dg.addEdge(3, 1);

        System.out.println("DAG (Directed Acyclic Graph):");
        System.out.println("   5 → 2 → 3 → 1");
        System.out.println("   ↓       ↑");
        System.out.println("   0   4 --+");

        List<Integer> topoOrder = dg.topologicalSort();
        System.out.println("\nTopological Order: " + topoOrder);
    }

    // CYCLE DETECTION
    public static void cycleDetection() {
        System.out.println("\n\n🔄 CYCLE DETECTION");
        System.out.println("-".repeat(40));

        // Undirected graph
        Graph g1 = new Graph(4);
        g1.addEdge(0, 1);
        g1.addEdge(1, 2);
        g1.addEdge(2, 3);
        System.out.println("Graph without cycle: " + !g1.hasCycleUndirected());

        g1.addEdge(3, 0); // creates cycle
        System.out.println("After adding 3-0 edge, has cycle: " + g1.hasCycleUndirected());

        // Directed graph
        DirectedGraph dg = new DirectedGraph(4);
        dg.addEdge(0, 1);
        dg.addEdge(1, 2);
        dg.addEdge(2, 3);
        System.out.println("Directed graph has cycle: " + dg.hasCycle());

        dg.addEdge(3, 1); // creates cycle
        System.out.println("After adding 3→1, has cycle: " + dg.hasCycle());
    }
}

// Undirected Graph
class Graph {
    private int V;
    private List<List<Integer>> adj;

    public Graph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public void bfs(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }

    public void dfs(int start) {
        boolean[] visited = new boolean[V];
        dfsRec(start, visited);
        System.out.println();
    }

    private void dfsRec(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfsRec(neighbor, visited);
            }
        }
    }

    public boolean hasCycleUndirected() {
        boolean[] visited = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (hasCycleUtil(i, visited, -1))
                    return true;
            }
        }
        return false;
    }

    private boolean hasCycleUtil(int node, boolean[] visited, int parent) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (hasCycleUtil(neighbor, visited, node))
                    return true;
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }
}

// Directed Graph
class DirectedGraph {
    private int V;
    private List<List<Integer>> adj;

    public DirectedGraph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
    }

    public List<Integer> topologicalSort() {
        boolean[] visited = new boolean[V];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i])
                topoSortUtil(i, visited, stack);
        }

        return new ArrayList<>(stack);
    }

    private void topoSortUtil(int node, boolean[] visited, Deque<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor])
                topoSortUtil(neighbor, visited, stack);
        }
        stack.push(node);
    }

    public boolean hasCycle() {
        int[] color = new int[V]; // 0=white, 1=gray, 2=black
        for (int i = 0; i < V; i++) {
            if (color[i] == 0 && hasCycleDFS(i, color))
                return true;
        }
        return false;
    }

    private boolean hasCycleDFS(int node, int[] color) {
        color[node] = 1; // gray
        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == 1)
                return true; // back edge
            if (color[neighbor] == 0 && hasCycleDFS(neighbor, color))
                return true;
        }
        color[node] = 2; // black
        return false;
    }
}

// Weighted Graph for Dijkstra
class WeightedGraph {
    private int V;
    private List<List<int[]>> adj; // [neighbor, weight]

    public WeightedGraph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[] { v, w });
        adj.get(v).add(new int[] { u, w });
    }

    public int[] dijkstra(int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Min-heap: [distance, node]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] { 0, src });

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];

            if (d > dist[u])
                continue;

            for (int[] edge : adj.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[] { dist[v], v });
                }
            }
        }
        return dist;
    }
}
