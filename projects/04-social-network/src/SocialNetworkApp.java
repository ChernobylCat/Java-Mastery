import java.util.*;

/**
 * SOCIAL NETWORK GRAPH ANALYSIS
 * Analisis jejaring sosial menggunakan graph.
 * 
 * DSA yang digunakan:
 * - Graph (adjacency list) untuk connections
 * - BFS untuk shortest path
 * - DFS untuk traversal
 * - Union-Find untuk community detection
 */
public class SocialNetworkApp {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     SOCIAL NETWORK ANALYSIS              ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        SocialNetwork network = new SocialNetwork();

        setupNetwork(network);
        demonstrateOperations(network);
    }

    private static void setupNetwork(SocialNetwork network) {
        // Add users
        network.addUser(new User("U001", "Andi"));
        network.addUser(new User("U002", "Budi"));
        network.addUser(new User("U003", "Citra"));
        network.addUser(new User("U004", "Dewi"));
        network.addUser(new User("U005", "Eka"));
        network.addUser(new User("U006", "Fajar"));
        network.addUser(new User("U007", "Gita"));
        network.addUser(new User("U008", "Hadi"));

        // Create friendships (edges)
        network.addFriendship("U001", "U002");
        network.addFriendship("U001", "U003");
        network.addFriendship("U002", "U003");
        network.addFriendship("U002", "U004");
        network.addFriendship("U003", "U005");
        network.addFriendship("U004", "U005");
        network.addFriendship("U005", "U006");
        network.addFriendship("U006", "U007");
        network.addFriendship("U007", "U008");
    }

    private static void demonstrateOperations(SocialNetwork network) {
        // Display network
        System.out.println("🌐 NETWORK STRUCTURE");
        System.out.println("-".repeat(50));
        network.displayNetwork();

        // Friends list
        System.out.println("\n👥 FRIENDS OF ANDI (U001)");
        System.out.println("-".repeat(50));
        network.displayFriends("U001");

        // Mutual friends
        System.out.println("\n🤝 MUTUAL FRIENDS: Andi & Dewi");
        System.out.println("-".repeat(50));
        network.displayMutualFriends("U001", "U004");

        // Friend recommendations
        System.out.println("\n💡 FRIEND RECOMMENDATIONS FOR ANDI");
        System.out.println("-".repeat(50));
        network.displayRecommendations("U001");

        // Degrees of separation
        System.out.println("\n📏 DEGREES OF SEPARATION");
        System.out.println("-".repeat(50));
        network.findDegreesOfSeparation("U001", "U008");
        network.findDegreesOfSeparation("U001", "U005");

        // Influence score
        System.out.println("\n⭐ INFLUENCE SCORES");
        System.out.println("-".repeat(50));
        network.displayInfluenceScores();

        // Community detection
        System.out.println("\n🏘️ COMMUNITY DETECTION");
        System.out.println("-".repeat(50));
        network.detectCommunities();

        // Network statistics
        System.out.println("\n📊 NETWORK STATISTICS");
        System.out.println("-".repeat(50));
        network.displayStatistics();
    }
}

// =============================================================================
// ENTITIES
// =============================================================================

class User {
    private String id;
    private String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}

// =============================================================================
// UNION-FIND for Community Detection
// =============================================================================

class UnionFind {
    private int[] parent;
    private int[] rank;

    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX != rootY) {
            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
        }
    }

    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }
}

// =============================================================================
// SOCIAL NETWORK SERVICE
// =============================================================================

class SocialNetwork {
    private Map<String, User> users = new HashMap<>();
    private Map<String, Set<String>> adjacencyList = new HashMap<>();
    private List<String> userIds = new ArrayList<>();

    // ==================== USER MANAGEMENT ====================

    public void addUser(User user) {
        users.put(user.getId(), user);
        adjacencyList.put(user.getId(), new HashSet<>());
        userIds.add(user.getId());
    }

    public User getUser(String id) {
        return users.get(id);
    }

    // ==================== FRIENDSHIP (EDGES) ====================

    public void addFriendship(String userId1, String userId2) {
        adjacencyList.get(userId1).add(userId2);
        adjacencyList.get(userId2).add(userId1);
    }

    public void removeFriendship(String userId1, String userId2) {
        adjacencyList.get(userId1).remove(userId2);
        adjacencyList.get(userId2).remove(userId1);
    }

    public Set<String> getFriends(String userId) {
        return adjacencyList.getOrDefault(userId, new HashSet<>());
    }

    public void displayFriends(String userId) {
        User user = users.get(userId);
        System.out.println("Friends of " + user.getName() + ":");
        getFriends(userId).forEach(friendId -> System.out.println("  - " + users.get(friendId)));
    }

    // ==================== MUTUAL FRIENDS ====================

    public Set<String> getMutualFriends(String userId1, String userId2) {
        Set<String> friends1 = getFriends(userId1);
        Set<String> friends2 = getFriends(userId2);

        Set<String> mutual = new HashSet<>(friends1);
        mutual.retainAll(friends2);
        return mutual;
    }

    public void displayMutualFriends(String userId1, String userId2) {
        Set<String> mutual = getMutualFriends(userId1, userId2);
        System.out.println("Mutual friends between " +
                users.get(userId1).getName() + " and " +
                users.get(userId2).getName() + ":");
        mutual.forEach(id -> System.out.println("  - " + users.get(id)));
        if (mutual.isEmpty()) {
            System.out.println("  (No mutual friends)");
        }
    }

    // ==================== FRIEND RECOMMENDATIONS ====================

    public List<String> getRecommendations(String userId) {
        Set<String> friends = getFriends(userId);
        Map<String, Integer> scores = new HashMap<>();

        // Count mutual friends for each friend-of-friend
        for (String friendId : friends) {
            for (String fofId : getFriends(friendId)) {
                // Skip if already friends or self
                if (!friends.contains(fofId) && !fofId.equals(userId)) {
                    scores.merge(fofId, 1, Integer::sum);
                }
            }
        }

        // Sort by score (number of mutual friends)
        return scores.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .map(Map.Entry::getKey)
                .toList();
    }

    public void displayRecommendations(String userId) {
        List<String> recommendations = getRecommendations(userId);
        System.out.println("People you may know:");

        for (String recId : recommendations) {
            int mutualCount = getMutualFriends(userId, recId).size();
            System.out.println("  - " + users.get(recId) +
                    " (" + mutualCount + " mutual friends)");
        }
    }

    // ==================== DEGREES OF SEPARATION (BFS) ====================

    public int findDegreesOfSeparation(String userId1, String userId2) {
        if (userId1.equals(userId2))
            return 0;

        Queue<String> queue = new LinkedList<>();
        Map<String, Integer> distance = new HashMap<>();

        queue.offer(userId1);
        distance.put(userId1, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (String neighbor : getFriends(current)) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, distance.get(current) + 1);
                    queue.offer(neighbor);

                    if (neighbor.equals(userId2)) {
                        int degrees = distance.get(neighbor);
                        System.out.println(users.get(userId1).getName() + " → " +
                                users.get(userId2).getName() + ": " + degrees + " degree(s)");
                        return degrees;
                    }
                }
            }
        }

        System.out.println(users.get(userId1).getName() + " → " +
                users.get(userId2).getName() + ": Not connected");
        return -1;
    }

    // ==================== INFLUENCE SCORE ====================

    public Map<String, Double> calculateInfluenceScores() {
        Map<String, Double> scores = new HashMap<>();

        for (String userId : users.keySet()) {
            // Simple influence = number of connections + connections of connections
            int directFriends = getFriends(userId).size();
            int secondDegree = 0;

            for (String friendId : getFriends(userId)) {
                secondDegree += getFriends(friendId).size();
            }

            double score = directFriends + (secondDegree * 0.5);
            scores.put(userId, score);
        }

        return scores;
    }

    public void displayInfluenceScores() {
        Map<String, Double> scores = calculateInfluenceScores();

        scores.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .forEach(entry -> System.out.printf("  %s: %.1f%n",
                        users.get(entry.getKey()), entry.getValue()));
    }

    // ==================== COMMUNITY DETECTION (UNION-FIND) ====================

    public void detectCommunities() {
        int n = userIds.size();
        UnionFind uf = new UnionFind(n);
        Map<String, Integer> idToIndex = new HashMap<>();

        for (int i = 0; i < n; i++) {
            idToIndex.put(userIds.get(i), i);
        }

        // Union connected users
        for (String userId : userIds) {
            for (String friendId : getFriends(userId)) {
                uf.union(idToIndex.get(userId), idToIndex.get(friendId));
            }
        }

        // Group by community
        Map<Integer, List<String>> communities = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            communities.computeIfAbsent(root, k -> new ArrayList<>())
                    .add(userIds.get(i));
        }

        // Display communities
        int communityNum = 1;
        for (List<String> members : communities.values()) {
            System.out.println("Community " + communityNum++ + ":");
            members.forEach(id -> System.out.println("  - " + users.get(id)));
        }
    }

    // ==================== NETWORK DISPLAY ====================

    public void displayNetwork() {
        System.out.println("Network Graph (Adjacency List):");
        for (String userId : userIds) {
            User user = users.get(userId);
            Set<String> friends = getFriends(userId);
            System.out.print(user.getName() + " → ");
            System.out.println(friends.stream()
                    .map(id -> users.get(id).getName())
                    .toList());
        }
    }

    public void displayStatistics() {
        int totalUsers = users.size();
        int totalEdges = adjacencyList.values().stream()
                .mapToInt(Set::size).sum() / 2;

        double avgConnections = adjacencyList.values().stream()
                .mapToInt(Set::size).average().orElse(0);

        System.out.println("Total users: " + totalUsers);
        System.out.println("Total connections: " + totalEdges);
        System.out.printf("Avg connections per user: %.2f%n", avgConnections);
    }
}
