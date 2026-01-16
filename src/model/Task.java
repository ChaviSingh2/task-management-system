package model;

public class Task {

    private int taskId;
    private String title;
    private String description;
    private String status;
    private int assignedUserId;

    public Task(int taskId, String title, String description) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.status = "OPEN";
        this.assignedUserId = -1; // not assigned
    }

    // ===== GETTERS =====
    public int getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public int getAssignedUserId() {
        return assignedUserId;
    }

    // ===== BUSINESS METHODS =====
    public void assignUser(int userId) {
        this.assignedUserId = userId;
    }

    public void updateStatus(String status) {
        this.status = status;
    }
}
