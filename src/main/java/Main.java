
import java.util.Scanner;

import taskManager.TaskList;

public class Main {
    public static void main(String[] args) {
        TaskList taskList = new TaskList();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Create a task: ");
            String input = sc.nextLine();
            taskList.add(input);
            
            while (!"e".equalsIgnoreCase(input)) {
                
                System.out.println("Choose an option:");
                System.out.println("Add a new task -------------------- (a)");
                System.out.println("Remove an existing task ----------- (r)");
                System.out.println("Update an existing task ----------- (u)");
                System.out.println("Display task list ----------------- (dl)");
                System.out.println("Display specific task ------------- (dt)");
                System.out.println("Mark specific task complete ------- (c)");
                System.out.println("Mark specific task incomplete ----- (i)");
                System.out.println("Mark specific task in-progress ---- (ip)");
                System.out.println("Exit ------------------------------ (e)");

                input = sc.nextLine();

                System.out.println();
                switch (input) {
                    case "a" -> {
                        System.out.println("Enter new task: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.add(input);
                    }
                    case "r" -> {
                        System.out.println("Enter task ID: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.remove(input);
                    }
                    case "u" -> {
                        System.out.println("Enter task ID: ");
                        final String id = sc.nextLine();
                        if (id.equalsIgnoreCase("c")) break;

                        System.out.println("Enter updated task: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.getTask(id).updateTask(input);
                    }
                    case "dl" -> {
                        System.out.println(taskList.toString());
                    }
                    case "dt" -> {
                        System.out.println("Enter task ID: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.getTask(input).getTask();
                    }
                    case "c" -> {
                        System.out.println("Enter task ID: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.getTask(input).complete();
                    }
                    case "i" -> {
                        System.out.println("Enter task ID: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.getTask(input).incomplete();
                    }
                    case "ip" -> {
                        System.out.println("Enter task ID: ");
                        input = sc.nextLine();
                        if (input.equalsIgnoreCase("c")) break;

                        taskList.getTask(input).inProgress();
                    }
                    case "e" -> {
                        return;
                    }

                    default -> throw new AssertionError();
                }
                System.out.println();
            }
        }

    }
}
