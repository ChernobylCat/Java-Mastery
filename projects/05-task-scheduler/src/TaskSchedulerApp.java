import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

/**
 * TASK SCHEDULER SYSTEM
 * Sistem penjadwalan dengan dependency dan priority.
 * 
 * DSA yang digunakan:
 * - Priority Queue untuk scheduling
 * - Graph untuk dependencies
 * - Topological Sort untuk resolusi dependency
 */
public class TaskSchedulerApp {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         TASK SCHEDULER SYSTEM            ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        TaskScheduler scheduler = new TaskScheduler();

        setupTasks(scheduler);
        demonstrateOperations(scheduler);
    }

    private static void setupTasks(TaskScheduler scheduler) {
        // Create tasks with different priorities
        Task task1 = new Task("T001", "Setup Database", Priority.HIGH, 2);
        Task task2 = new Task("T002", "Design API", Priority.HIGH, 3);
        Task task3 = new Task("T003", "Implement Backend", Priority.MEDIUM, 5);
        Task task4 = new Task("T004", "Implement Frontend", Priority.MEDIUM, 4);
        Task task5 = new Task("T005", "Integration Testing", Priority.HIGH, 2);
        Task task6 = new Task("T006", "Deploy to Staging", Priority.LOW, 1);
        Task task7 = new Task("T007", "Documentation", Priority.LOW, 2);

        scheduler.addTask(task1);
        scheduler.addTask(task2);
        scheduler.addTask(task3);
        scheduler.addTask(task4);
        scheduler.addTask(task5);
        scheduler.addTask(task6);
        scheduler.addTask(task7);

        // Add dependencies (task depends on prerequisite)
        scheduler.addDependency("T003", "T001"); // Backend depends on Database
        scheduler.addDependency("T003", "T002"); // Backend depends on API Design
        scheduler.addDependency("T004", "T002"); // Frontend depends on API Design
        scheduler.addDependency("T005", "T003"); // Testing depends on Backend
        scheduler.addDependency("T005", "T004"); // Testing depends on Frontend
        scheduler.addDependency("T006", "T005"); // Deploy depends on Testing
        scheduler.addDependency("T007", "T003"); // Docs depends on Backend
    }

    private static void demonstrateOperations(TaskScheduler scheduler) {
        // Display all tasks
        System.out.println("📋 ALL TASKS");
        System.out.println("-".repeat(60));
        scheduler.displayAllTasks();

        // Display dependency graph
        System.out.println("\n🔗 DEPENDENCY GRAPH");
        System.out.println("-".repeat(60));
        scheduler.displayDependencyGraph();

        // Topological order
        System.out.println("\n📊 EXECUTION ORDER (Topological Sort)");
        System.out.println("-".repeat(60));
        scheduler.displayExecutionOrder();

        // Check if task can start
        System.out.println("\n✅ TASK READINESS CHECK");
        System.out.println("-".repeat(60));
        scheduler.checkReadiness("T001");
        scheduler.checkReadiness("T003");

        // Execute tasks in order
        System.out.println("\n⚙️ EXECUTING TASKS");
        System.out.println("-".repeat(60));
        scheduler.executeTasksInOrder();

        // Display completed tasks
        System.out.println("\n✔️ COMPLETED TASKS");
        System.out.println("-".repeat(60));
        scheduler.displayCompletedTasks();

        // Priority queue simulation
        System.out.println("\n🎯 PRIORITY QUEUE DEMO");
        System.out.println("-".repeat(60));
        scheduler.demonstratePriorityQueue();
    }
}

// =============================================================================
// ENTITIES
// =============================================================================

enum Priority {
    CRITICAL(1), HIGH(2), MEDIUM(3), LOW(4);

    private int value;

    Priority(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}

enum TaskStatus {
    PENDING, READY, IN_PROGRESS, COMPLETED, BLOCKED
}

class Task implements Comparable<Task> {
    private String id;
    private String name;
    private Priority priority;
    private int estimatedHours;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public Task(String id, String name, Priority priority, int estimatedHours) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.estimatedHours = estimatedHours;
        this.status = TaskStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Priority getPriority() {
        return priority;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
        if (status == TaskStatus.COMPLETED) {
            this.completedAt = LocalDateTime.now();
        }
    }

    @Override
    public int compareTo(Task other) {
        // Lower priority value = higher priority
        int priorityCompare = this.priority.getValue() - other.priority.getValue();
        if (priorityCompare != 0)
            return priorityCompare;
        // If same priority, shorter tasks first
        return this.estimatedHours - other.estimatedHours;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %dh | %s",
                id, name, priority, estimatedHours, status);
    }
}

// =============================================================================
// TASK SCHEDULER
// =============================================================================

class TaskScheduler {
    private Map<String, Task> tasks = new LinkedHashMap<>();
    private Map<String, Set<String>> dependencies = new HashMap<>(); // task -> prerequisites
    private Map<String, Set<String>> dependents = new HashMap<>(); // task -> dependents
    private List<Task> completedTasks = new ArrayList<>();

    // ==================== TASK MANAGEMENT ====================

    public void addTask(Task task) {
        tasks.put(task.getId(), task);
        dependencies.put(task.getId(), new HashSet<>());
        dependents.put(task.getId(), new HashSet<>());
    }

    public Task getTask(String id) {
        return tasks.get(id);
    }

    public void addDependency(String taskId, String prerequisiteId) {
        dependencies.get(taskId).add(prerequisiteId);
        dependents.get(prerequisiteId).add(taskId);
    }

    public void displayAllTasks() {
        tasks.values().forEach(System.out::println);
    }

    // ==================== DEPENDENCY GRAPH ====================

    public void displayDependencyGraph() {
        for (String taskId : tasks.keySet()) {
            Task task = tasks.get(taskId);
            Set<String> prereqs = dependencies.get(taskId);

            System.out.print(task.getName());
            if (!prereqs.isEmpty()) {
                System.out.print(" ← depends on: ");
                System.out.print(prereqs.stream()
                        .map(id -> tasks.get(id).getName())
                        .toList());
            }
            System.out.println();
        }
    }

    // ==================== TOPOLOGICAL SORT ====================

    public List<String> getExecutionOrder() {
        Map<String, Integer> inDegree = new HashMap<>();

        // Calculate in-degrees
        for (String taskId : tasks.keySet()) {
            inDegree.put(taskId, dependencies.get(taskId).size());
        }

        // Queue tasks with no prerequisites
        Queue<String> queue = new LinkedList<>();
        for (String taskId : tasks.keySet()) {
            if (inDegree.get(taskId) == 0) {
                queue.offer(taskId);
            }
        }

        List<String> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            String taskId = queue.poll();
            order.add(taskId);

            // Reduce in-degree for dependents
            for (String dependentId : dependents.get(taskId)) {
                inDegree.put(dependentId, inDegree.get(dependentId) - 1);
                if (inDegree.get(dependentId) == 0) {
                    queue.offer(dependentId);
                }
            }
        }

        // Check for cycles
        if (order.size() != tasks.size()) {
            System.out.println("⚠️ Circular dependency detected!");
            return Collections.emptyList();
        }

        return order;
    }

    public void displayExecutionOrder() {
        List<String> order = getExecutionOrder();
        int step = 1;
        for (String taskId : order) {
            Task task = tasks.get(taskId);
            System.out.println(step++ + ". " + task.getName() +
                    " [" + task.getPriority() + ", " + task.getEstimatedHours() + "h]");
        }
    }

    // ==================== TASK EXECUTION ====================

    public boolean canStart(String taskId) {
        Set<String> prereqs = dependencies.get(taskId);
        return prereqs.stream()
                .allMatch(id -> tasks.get(id).getStatus() == TaskStatus.COMPLETED);
    }

    public void checkReadiness(String taskId) {
        Task task = tasks.get(taskId);
        boolean ready = canStart(taskId);

        System.out.println(task.getName() + ": " + (ready ? "✅ READY" : "❌ BLOCKED"));
        if (!ready) {
            Set<String> blocking = dependencies.get(taskId).stream()
                    .filter(id -> tasks.get(id).getStatus() != TaskStatus.COMPLETED)
                    .collect(java.util.stream.Collectors.toSet());
            System.out.println("  Waiting for: " + blocking.stream()
                    .map(id -> tasks.get(id).getName())
                    .toList());
        }
    }

    public void executeTask(String taskId) {
        Task task = tasks.get(taskId);
        if (!canStart(taskId)) {
            System.out.println("❌ Cannot start " + task.getName() + " - dependencies not met");
            return;
        }

        task.setStatus(TaskStatus.IN_PROGRESS);
        System.out.println("▶️ Starting: " + task.getName());

        // Simulate work
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
        }

        task.setStatus(TaskStatus.COMPLETED);
        completedTasks.add(task);
        System.out.println("✅ Completed: " + task.getName());
    }

    public void executeTasksInOrder() {
        List<String> order = getExecutionOrder();
        for (String taskId : order) {
            executeTask(taskId);
        }
    }

    public void displayCompletedTasks() {
        int totalHours = 0;
        for (Task task : completedTasks) {
            System.out.println("✔️ " + task.getName() + " (" + task.getEstimatedHours() + "h)");
            totalHours += task.getEstimatedHours();
        }
        System.out.println("-".repeat(30));
        System.out.println("Total estimated hours: " + totalHours);
    }

    // ==================== PRIORITY QUEUE DEMO ====================

    public void demonstratePriorityQueue() {
        PriorityQueue<Task> priorityQueue = new PriorityQueue<>();

        // Reset and add fresh tasks
        priorityQueue.add(new Task("NEW1", "Critical Bug Fix", Priority.CRITICAL, 1));
        priorityQueue.add(new Task("NEW2", "Feature Request", Priority.LOW, 8));
        priorityQueue.add(new Task("NEW3", "Security Patch", Priority.HIGH, 2));
        priorityQueue.add(new Task("NEW4", "Code Review", Priority.MEDIUM, 1));
        priorityQueue.add(new Task("NEW5", "Urgent Meeting", Priority.CRITICAL, 1));

        System.out.println("Processing tasks by priority:");
        int order = 1;
        while (!priorityQueue.isEmpty()) {
            Task task = priorityQueue.poll();
            System.out.println(order++ + ". " + task.getName() +
                    " [" + task.getPriority() + "]");
        }
    }
}
