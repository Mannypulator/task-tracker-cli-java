package com.tasktracker.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tasktracker.model.Task;
import com.tasktracker.model.TaskStatus;

@Service
public class TaskService {
    private final JsonFileService jsonFileService;
    private List<Task> tasks;

    public TaskService(JsonFileService jsonFileService) {
        this.jsonFileService = jsonFileService;
        this.tasks = jsonFileService.loadTasks();
    }

    public void executeCommand(String command, String[] args) {
        switch (command.toLowerCase()) {
            case "add":
                handleAddCommand(args);
                break;
            case "update":
                handleUpdateCommand(args);
                break;
            case "delete":
                handleDeleteCommand(args);
                break;
            case "mark-in-progress":
                handleMarkInProgressCommand(args);
                break;
            case "mark-done":
                handleMarkDoneCommannd(args);
                break;
            case "list":
                handleListCommand(args);
                break;
            default:
                System.out.println("Unknown command: " + command);
                printUsage();
                break;
        }
    }

    public void addTask(String description) {
        if (description == null || description.trim().isEmpty()) {
            System.out.println("Error: Task decsription cannot be empty");
            return;
        }

        int newId = jsonFileService.getNextId(tasks);
        Task newTask = new Task(newId, description);
        tasks.add(newTask);
        jsonFileService.saveTasks(tasks);
        System.out.println("Task added successfully (ID: " + newId + ")");
    }

    public void updateTask(int id, String newDescription) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID" + id + "not found");
            return;
        }

        if (newDescription == null || newDescription.trim().isEmpty()) {
            System.out.println("Error: Task description cannot be empty");
        }

        task.setDescription(newDescription);
        jsonFileService.saveTasks(tasks);
        System.out.println("Task updated succesfully (ID: " + id + ")");
    }

    public void deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + "not found");
        }

        tasks.remove(task);
        jsonFileService.saveTasks(tasks);
        System.out.println("Task deleted sucessfully (ID: " + id + ")");
    }

    public void markInProgress(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + "not found");
            return;
        }

        task.setStatus(TaskStatus.IN_PROGRESS);
        jsonFileService.saveTasks(tasks);
        System.out.println("Task marked as in progress sucessfully (ID: " + id + ")");
    }

    public void markDone(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Error: Task with ID " + id + "not found");
            return;
        }

        task.setStatus(TaskStatus.DONE);
        jsonFileService.saveTasks(tasks);
        System.out.println("Task marked as done sucessfully (ID: " + id + ")");
    }

    public void listAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found");
            return;
        }

        System.out.println("All Tasks: ");
        for (Task task : tasks) {
            printTask(task);
        }

    }

    public void ListTasksByStatus(TaskStatus status) {
        List<Task> filteredTasks = tasks.stream()
                .filter(task -> task.getStatus() == status)
                .toList();

        if (filteredTasks.isEmpty()) {
            System.out.println("No tasks found with status: " + status.getStatus());
            return;
        }

        System.out.println("Tasks with status " + status.getStatus() + ":");
        for (Task task : filteredTasks) {
            printTask(task);
        }
    }

    private Task findTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private void printTask(Task task) {
        System.out.printf("ID: %d | Status: %-12s | Description: %s | Created: %s%n",
                task.getId(),
                task.getStatus().getStatus(),
                task.getDescription(),
                task.getCreatedAt());
    }

    private void printUsage() {
        System.out.println("Task Tracker CLI Usage:");
        System.out.println("  add \"task description\"           - Add a new task");
        System.out.println("  update id \"new description\"      - Update a task");
        System.out.println("  delete id                        - Delete a task");
        System.out.println("  mark-in-progress id              - Mark task as in progress");
        System.out.println("  mark-done id                     - Mark task as done");
        System.out.println("  list                             - List all tasks");
        System.out.println("  list todo                        - List todo tasks");
        System.out.println("  list in-progress                 - List in-progress tasks");
        System.out.println("  list done                        - List done tasks");
    }

    private void handleAddCommand(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: add \"task description");
            return;
        }

        String description = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        if (description.startsWith("\"") && description.endsWith("\"")) {
            description = description.substring(1, description.length() - 1);
        }

        addTask(description);
    }

    private void handleUpdateCommand(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: udpate id \"new description\"");
            return;
        }

        try {
            int id = Integer.parseInt(args[1]);
            String newDescription = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
            if (newDescription.startsWith("\"") && newDescription.endsWith("\"")) {
                newDescription = newDescription.substring(1, newDescription.length() - 1);
            }

            updateTask(id, newDescription);
        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number");
        }
    }

    private void handleDeleteCommand(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: delete id");
            return;
        }

        try {
            int id = Integer.parseInt(args[1]);
            deleteTask(id);
        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number");
        }
    }

    private void handleMarkInProgressCommand(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: mark-in-progress id");
            return;
        }
        try {
            int id = Integer.parseInt(args[1]);
            markInProgress(id);
        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number");
        }
    }

    private void handleMarkDoneCommannd(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: mark-in-progress id");
            return;
        }
        try {
            int id = Integer.parseInt(args[1]);
            markDone(id);
        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number");
        }
    }

    private void handleListCommand(String[] args) {
        if (args.length == 1) {
            listAllTasks();
        } else if (args.length == 2) {
            String status = args[1].toLowerCase();
            try {
                TaskStatus taskStatus = TaskStatus.fromString(status);
                ListTasksByStatus(taskStatus);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: Invalid status '" + status + "'. Valid status are: todo, in-progress, done");
            }
        } else {
            System.out.println("Usage: List [Status]");
            System.out.println("Status can be: todo, in-progress, done");
        }
    }
}
