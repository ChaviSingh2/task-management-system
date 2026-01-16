import service.TaskService;

public class Main {
    public static void main(String[] args) {

        TaskService service = new TaskService();

        var user1 = service.addUser("Chavi", "chavi@gmail.com");
        var task1 = service.createTask(
                "IBM Resume",
                "Prepare resume for IBM Software Developer Intern role"
        );

        service.assignTask(task1.getTaskId(), user1.getUserId());
        service.updateTaskStatus(task1.getTaskId(), "IN_PROGRESS");

        service.printAllTasks();
    }
}
