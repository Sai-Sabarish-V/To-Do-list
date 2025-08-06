import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;


public class ToDoApp {
    public ToDoApp() {
        this.tasks = new ArrayList<>();
    }
    private ArrayList<Task> tasks;
    public void displayMenu(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Welcome to To Do List!");
        System.out.println("What would you like to do?");
        System.out.println("1. View To Do");
        System.out.println("2. Add To Do");
        System.out.println("3. Delete To Do");
        System.out.println("4. Edit To Do");
        System.out.println("5. Exit Application");
        Scanner scanner = new Scanner(System.in);
        int option =  scanner.nextInt();

        do {
            if(option > 5 || option <= 0) {
                option = scanner.nextInt();
            }



        } while (option > 5 || option <= 0);
        switch (option) {
            case 1 -> viewTasks(0);
            case 2 -> addTask();
            case 3 -> deleteTasks();
            case 4 -> editTask();
            case 5 -> System.exit(0);
        }
    }

    private void addTask() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Describe your task: \n");
        Scanner scanner = new Scanner(System.in);
        String taskDescription = scanner.nextLine();
        while (true) {

            if (!taskDescription.trim().isEmpty()) {
                break;
            } else {
                System.out.println("Task Description cannot be empty. Please try again. \n");
                taskDescription = scanner.nextLine();
            }

        }
        tasks.add(new Task(taskDescription));
        System.out.println("Task has been added successfully. \n");
        System.out.println("Would you like to add another task? (yes/no) \n");
        String input =  scanner.nextLine();
        while (!input.equalsIgnoreCase("yes") && !input.equalsIgnoreCase("no")) {
            System.out.println("Please answer yes or no. \n");
            input =  scanner.nextLine();
        }
        if(input.equalsIgnoreCase("yes")) {
            addTask();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
            displayMenu();
        }


    }

    private void viewTasks(int replay) {
        if (tasks.isEmpty()) {
            System.out.println("You do not have any active tasks! \n");
        } else {
            if (replay == 1) {
                System.out.print("\033[H\033[2J");
                System.out.flush();
                System.out.println("------ Tasks ------ \n");
            }
            int i = 1;
            for (Task task : tasks) {
                System.out.println(i + ". " + task.getDescription());
                i++;
            }
        }
        Scanner scanner = new Scanner(System.in);
        if (replay == 1) {
            System.out.println("Do you want to go back to the main menu? (yes/no)");
            String input =  scanner.nextLine();
            while (input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("no")) {
                System.out.println("Please answer yes or no. \n");
                input =  scanner.nextLine();
            }
            if(Objects.equals(scanner.nextLine(), "yes")) {
                System.out.print("\033[H\033[2J");
                System.out.flush();
                displayMenu();
            } else {
                System.exit(0);
            }
            displayMenu();
        }


    }
    private void deleteTasks() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        if (!tasks.isEmpty()) {
            System.out.println("What would you like to delete?");

            viewTasks(0);
            Scanner scanner = new Scanner(System.in);
            int option;
            while (true) {
                if (scanner.hasNextInt()) {
                    option = scanner.nextInt();
                    break;


                } else {
                    System.out.println("Please provide the number of the task. \n");
                    option = scanner.nextInt();
                }
            }
            System.out.println("Task " + tasks.get(option - 1).getDescription() + " has been deleted.");
            tasks.remove(option - 1);
            System.out.println("Would you like to delete another task? (yes/no)");
            String input = scanner.nextLine();
            while (!input.equalsIgnoreCase("yes") && !input.equalsIgnoreCase("no")) {
                System.out.println("Please answer yes or no. \n");
                input = scanner.nextLine();
            }
            if (input.equalsIgnoreCase("yes")) {
                deleteTasks();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
                displayMenu();
            }

        }  else {
            System.out.print("You do not have any active tasks! ");
            displayMenu();
        }
    }
    private void editTask() {

        if (tasks.isEmpty()) {
            System.out.println("You do not have any active tasks! \n");
        } else {
            Scanner Scanner = new Scanner(System.in);
            viewTasks(0);
            System.out.println("Which task would you like to edit?");
            int taskId = Scanner.nextInt();
            System.out.println("Edit your task: ");
            String edited = Scanner.nextLine();
            while(edited.trim().isEmpty()) {
                edited = Scanner.nextLine();
            }
            tasks.set(taskId - 1, new Task(edited));
            System.out.println("Task has been edited successfully. \n");
            displayMenu();
        }

    }
}
