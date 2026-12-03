import java.util.LinkedList;
import java.util.Queue;

class Task {
    private final int id;
    private final String name;
    private final Runnable action;

    public Task(int id, String name, Runnable action) {
        this.id = id;
        this.name = name;
        this.action = action;
    }

    public void execute() {
        System.out.println("Executing Task #" + id + ": " + name);
        if(action != null) {
            action.run();
        }
    }

    @Override 
    public String toString() {
        return "Task{#" + id + " - " + name + "}";
    }
}

class TaskScheduler {
    private final Queue<Task> taskQueue;
    public TaskScheduler() {
        this.taskQueue = new LinkedList<>();
    }

    public void addTask(Task task) {
        taskQueue.offer(task);
        System.out.println("Scheduled: " + task);
    }

    public void runAllTasks() {
        System.out.println("\n--- Starting FIFO Execution ---");
        while(!taskQueue.isEmpty()) {
            Task currentTask = taskQueue.poll();
            currentTask.execute();
        }
        System.out.println("--- All Tasks Completed ---");
    }
    
    public int getPendingTaskCount() {
        return taskQueue.size();
    }
}

public class Scheduling {
    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask(new Task(1, "Initialize Database", () -> {
            System.out.println(" -> Database connection established.");
        }));

        scheduler.addTask(new Task(2, "Load User Configurations", () -> {
            System.out.println(" -> Configurations loaded into memory.");
        }));

        scheduler.addTask(new Task(3, "Start Web Server", () -> {
            System.out.println(" -> Server listening on port 8080.");
        }));

        System.out.println("\nPending tasks in queue: " + scheduler.getPendingTaskCount());

        scheduler.runAllTasks();
    }
}