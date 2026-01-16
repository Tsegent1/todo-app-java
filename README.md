# Todo List Application

A simple command-line todo list app that stores tasks in a file. You can add, remove, and list tasks. Tasks can be organized by category.

## Project Structure

```
src/
  todo/
    Task.java            - Task data class (id, title, category)
    TaskRepository.java  - Handles reading/writing tasks to file
    TodoApp.java         - Main app with interactive interface
  test/
    TaskRepositoryTestRunner.java - Tests for TaskRepository
```

## How to Compile

```
javac src/todo/*.java
```

## How to Run

```
java -cp src todo.TodoApp
```

This starts the app in interactive mode. You will see a welcome message and can type commands:

```
Welcome to Todo App!
Manage your tasks with categories.
Commands: add, remove, list, help, exit

Enter command: add
Enter title: Buy milk
Enter category: Errands
Added: 1 | Errands | Buy milk

Enter command: list
Enter category (or press Enter for all):
ID | CATEGORY | TITLE
----------------------
1 | Errands | Buy milk

Enter command: exit
Goodbye!
```

### Available Commands

- `add` - Add a new task (prompts for title and category)
- `remove` - Remove a task (prompts for ID)
- `list` - List tasks (can filter by category or show all)
- `help` - Show available commands
- `exit` - Exit the app

## How to Run Tests

```
java -cp src test.TaskRepositoryTestRunner
```

## Design Approach

I used three classes to keep the code organized:

1. **Task** - Holds the task data (id, title, category). Simple class with getters.

2. **TaskRepository** - Handles all the file operations. Loads tasks from file, saves tasks to file, and has methods to add/remove/list tasks.

3. **TodoApp** - The main class that runs an interactive loop and calls the repository methods.

Tasks are stored in a text file (`tasks.txt`) with this format:
```
1|Errands|Buy milk
2|School|Study for exam
```

## Features

- Add tasks with a title and category
- Remove tasks by ID
- List all tasks
- Filter tasks by category (case-insensitive)
- Data persists in a file
