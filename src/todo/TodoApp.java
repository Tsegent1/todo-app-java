package todo;

import java.util.List;
import java.util.Scanner;

/**
 * The main app. Runs an interactive loop where users can manage their tasks.
 */
public class TodoApp {

    /**
     * Starts the app.
     */
    public static void main(String[] args) {
        TaskRepository repo = new TaskRepository("tasks.txt");
        runInteractiveMode(repo);
    }

    /**
     * The main loop. Keeps asking for commands until user types "exit".
     */
    private static void runInteractiveMode(TaskRepository repo) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Todo App!");
        System.out.println("Manage your tasks with categories.");
        System.out.println("Commands: add, remove, list, help, exit\n");

        while (true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "add":
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine().trim();
                    handleAdd(title, category, repo);
                    break;
                case "remove":
                    System.out.print("Enter task ID: ");
                    String idStr = scanner.nextLine().trim();
                    try {
                        int id = Integer.parseInt(idStr);
                        handleRemove(id, repo);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;
                case "list":
                    System.out.print("Enter category (or press Enter for all): ");
                    String filterCategory = scanner.nextLine().trim();
                    if (filterCategory.isEmpty()) {
                        handleList(null, repo);
                    } else {
                        handleList(filterCategory, repo);
                    }
                    break;
                case "help":
                    printHelp();
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Unknown command. Type 'help' for options.");
                    break;
            }
            System.out.println();
        }
    }

    private static void handleAdd(String title, String category, TaskRepository repo) {
        if (title.isEmpty() || category.isEmpty()) {
            System.out.println("Title and category cannot be empty.");
            return;
        }

        Task created = repo.addTask(title, category);
        System.out.println("Added: " + created);
    }

    private static void handleRemove(int id, TaskRepository repo) {
        boolean removed = repo.removeTask(id);

        if (removed) {
            System.out.println("Removed task #" + id);
        } else {
            System.out.println("Task #" + id + " not found.");
        }
    }

    private static void handleList(String category, TaskRepository repo) {
        List<Task> tasks = repo.listTasks(category);

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("ID | CATEGORY | TITLE");
        System.out.println("----------------------");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  add     - Add a new task");
        System.out.println("  remove  - Remove a task by ID");
        System.out.println("  list    - List tasks (can filter by category)");
        System.out.println("  help    - Show this help");
        System.out.println("  exit    - Exit the app");
    }
}
