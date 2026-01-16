package testing;

import model.Task;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.TaskService;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setup() {
        taskService = new TaskService();
    }

    @Test
    void shouldCreateUserSuccessfully() {
        User user = taskService.addUser("Chavi", "chavi@gmail.com");

        assertNotNull(user);
        assertEquals("Chavi", user.getName());
        assertEquals("chavi@gmail.com", user.getEmail());
    }

    @Test
    void shouldCreateTaskSuccessfully() {
        Task task = taskService.createTask("IBM Resume", "Prepare resume for IBM");

        assertNotNull(task);
        assertEquals("IBM Resume", task.getTitle());
        assertEquals("OPEN", task.getStatus());
    }

    @Test
    void shouldAssignTaskToUser() {
        User user = taskService.addUser("Chavi", "chavi@gmail.com");
        Task task = taskService.createTask("JUnit Test", "Write test cases");

        taskService.assignTask(task.getTaskId(), user.getUserId());

        assertEquals(user.getUserId(), task.getAssignedUserId());
    }

    @Test
    void shouldUpdateTaskStatus() {
        Task task = taskService.createTask("Backend Logic", "Implement services");

        taskService.updateTaskStatus(task.getTaskId(), "IN_PROGRESS");

        assertEquals("IN_PROGRESS", task.getStatus());
    }

    @Test
    void shouldThrowExceptionForInvalidUser() {
        Task task = taskService.createTask("Error Case", "Invalid user");

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> taskService.assignTask(task.getTaskId(), 999)
        );

        assertEquals("User not found", exception.getMessage());
    }
}
