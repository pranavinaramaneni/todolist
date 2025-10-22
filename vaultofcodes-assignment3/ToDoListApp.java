import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListApp {
    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== TO-DO LIST APPLICATION =====");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display All Tasks");
            System.out.println("4. Mark Task as Complete");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addTask();
                case 2 -> deleteTask();
                case 3 -> displayTasks();
                case 4 -> markComplete();
                case 5 -> System.out.println("Thank you! Exiting...");
                default -> System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);
    }

    // Method to add a task
    public static void addTask() {
        System.out.print("Enter task to add: ");
        String task = sc.nextLine();
        tasks.add("[ ] " + task);
        System.out.println("Task added successfully!");
    }

    // Method to delete a task
    public static void deleteTask() {
        displayTasks();
        if (tasks.isEmpty()) return;
        System.out.print("Enter task number to delete: ");
        int index = sc.nextInt() - 1;
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Method to display tasks
    public static void displayTasks() {
        System.out.println("\nYour Tasks:");
        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    // Method to mark a task as complete
    public static void markComplete() {
        displayTasks();
        if (tasks.isEmpty()) return;
        System.out.print("Enter task number to mark complete: ");
        int index = sc.nextInt() - 1;
        if (index >= 0 && index < tasks.size()) {
            String task = tasks.get(index);
            if (!task.contains("[✔]")) {
                tasks.set(index, task.replace("[ ]", "[✔]"));
                System.out.println("Task marked as complete!");
            } else {
                System.out.println("Task already completed!");
            }
        } else {
            System.out.println("Invalid task number.");
        }
    }
}
