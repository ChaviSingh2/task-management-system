package service;

import model.Task;
import model.User;
import util.IdGenerator;

import java.util.HashMap;
import java.util.Map;

public class TaskService {

    private Map<Integer, User> users = new HashMap<>();
    private Map<Integer, Task> tasks = new HashMap<>();

    // ================= USER METHODS =================

    public User addUser(String name, String email) {
        int id = IdGenerator.generateUserId();
        User user = new User(id, name, email);
        users.put(id, user);
        return user;
    }

    // ================= TASK METHODS =================

    public Task createTask(String title, String description) {
        int id = IdGenerator.generateTaskId();
        Task task = new Task(id, title, description);
        tasks.put(id, task);
        return task;
    }

    public void assignTask(int taskId, int userId) {
        if (!users.containsKey(userId)) {
            throw new IllegalArgumentException("User not found");
        }
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task not found");
        }
        tasks.get(taskId).assignUser(userId);
    }

    public void updateTaskStatus(int taskId, String status) {
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task not found");
        }
        tasks.get(taskId).updateStatus(status);
    }

    // ================= DISPLAY =================

    public void printAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks.values()) {
            System.out.println(
                "Task ID: " + task.getTaskId() +
                ", Title: " + task.getTitle() +
                ", Status: " + task.getStatus() +
                ", Assigned User ID: " + task.getAssignedUserId()
            );
        }
    }
}
