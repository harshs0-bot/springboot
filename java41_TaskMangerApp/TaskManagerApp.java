package java41_TaskMangerApp;

import java.util.*;

public class TaskManagerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskScheduler scheduler = new TaskScheduler();
        List<Task> tasks = new ArrayList<>();

        System.out.println("=== 🧠 Task Manager App ===");

        while (true) {
            System.out.println("\n1️⃣ Add Task  2️⃣ View Tasks  3️⃣ Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    System.out.print("Reminder after (seconds): ");
                    int seconds = sc.nextInt();
                    sc.nextLine();

                    Task task = new Task(title, seconds);
                    tasks.add(task);
                    scheduler.ScheduleTask(task);
                    break;

                case 2:
                    System.out.println("\n📋 Your Tasks:");
                    tasks.forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("👋 Exiting...");
                    scheduler.shutdown();
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}

