package todo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores tasks in a text file.
 * All the file reading and writing happens here.
 */
public class TaskRepository {
    private final Path filePath;

    /**
     * Sets up the repository to use the given file name.
     */
    public TaskRepository(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    /**
     * Reads all tasks from the file. Returns empty list if file doesn't exist yet.
     */
    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return tasks;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                Task task = parseTaskLine(line);
                if (task != null) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read tasks file: " + e.getMessage());
        }

        return tasks;
    }

    /**
     * Writes all tasks to the file, replacing whatever was there before.
     */
    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (Task task : tasks) {
                writer.write(formatTaskLine(task));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save tasks file: " + e.getMessage());
        }
    }

    /**
     * Creates a new task with the next available ID and saves it.
     */
    public Task addTask(String title, String category) {
        List<Task> tasks = loadTasks();
        int newId = getNextId(tasks);

        String safeTitle = sanitize(title);
        String safeCategory = sanitize(category);

        Task newTask = new Task(newId, safeTitle, safeCategory);
        tasks.add(newTask);

        saveTasks(tasks);
        return newTask;
    }

    /**
     * Deletes a task. Returns true if found and deleted, false otherwise.
     */
    public boolean removeTask(int id) {
        List<Task> tasks = loadTasks();
        int originalSize = tasks.size();

        tasks.removeIf(task -> task.getId() == id);

        if (tasks.size() == originalSize) {
            return false;
        }

        saveTasks(tasks);
        return true;
    }

    /**
     * Gets tasks by category. Pass null to get all tasks.
     */
    public List<Task> listTasks(String category) {
        List<Task> tasks = loadTasks();

        if (category == null) {
            return tasks;
        }

        String target = category.trim().toLowerCase();
        List<Task> filtered = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getCategory().trim().toLowerCase().equals(target)) {
                filtered.add(task);
            }
        }

        return filtered;
    }

    private int getNextId(List<Task> tasks) {
        int maxId = 0;
        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        return maxId + 1;
    }

    private String formatTaskLine(Task task) {
        return task.getId() + "|" + task.getCategory() + "|" + task.getTitle();
    }

    private Task parseTaskLine(String line) {
        String[] parts = line.split("\\|", -1);

        if (parts.length != 3) {
            return null;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            String category = parts[1].trim();
            String title = parts[2].trim();

            if (category.isEmpty() || title.isEmpty()) {
                return null;
            }

            return new Task(id, title, category);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String sanitize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim().replace("|", "/");
    }
}
