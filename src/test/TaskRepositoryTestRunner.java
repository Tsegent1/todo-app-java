package test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import todo.Task;
import todo.TaskRepository;

/**
 * Simple test runner for TaskRepository.
 * Uses a temporary file and prints PASS/FAIL results.
 */
public class TaskRepositoryTestRunner {

    public static void main(String[] args) throws Exception {
        // Use a separate test file so we do not touch tasks.txt
        Path testFile = Path.of("tasks_test.txt");

        // Clean start: delete test file if it exists
        Files.deleteIfExists(testFile);

        TaskRepository repo = new TaskRepository(testFile.toString());

        // Test 1: Add tasks
        Task t1 = repo.addTask("Buy milk", "Errands");
        Task t2 = repo.addTask("Study Java", "School");

        assertTrue(t1.getId() == 1, "First task ID should be 1");
        assertTrue(t2.getId() == 2, "Second task ID should be 2");

        // Test 2: List all tasks
        List<Task> allTasks = repo.loadTasks();
        assertTrue(allTasks.size() == 2, "Should have 2 tasks after adding");

        // Test 3: List by category (case-insensitive)
        List<Task> errands = repo.listTasks("eRrAnDs");
        assertTrue(errands.size() == 1, "Errands category should have 1 task");
        assertTrue(
                errands.get(0).getTitle().equals("Buy milk"),
                "Errands task title should be 'Buy milk'"
        );

        // Test 4: Remove task
        boolean removed = repo.removeTask(1);
        assertTrue(removed, "Removing task with ID 1 should succeed");

        List<Task> remaining = repo.loadTasks();
        assertTrue(remaining.size() == 1, "One task should remain after removal");
        assertTrue(
                remaining.get(0).getId() == 2,
                "Remaining task should have ID 2"
        );

        // Test 5: Remove non-existent task
        boolean removedMissing = repo.removeTask(99);
        assertTrue(!removedMissing, "Removing non-existent task should return false");

        // Cleanup test file
        Files.deleteIfExists(testFile);

        System.out.println("\nALL TESTS PASSED");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException("TEST FAILED: " + message);
        }
        System.out.println("PASS: " + message);
    }
}

