import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        while (true) {
            System.out.println("===========To Do List===========");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Task");
            System.out.println("4. Exit");
            System.out.println(" Enter your choice");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println(" Enter task to add: ");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println(" Task Added 👍🏽");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to remove ❌");
                    } else {
                        System.out.println("Enter task to remove");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + "." + tasks.get(i));
                        }
                        int removeIndex = sc.nextInt() - 1;
                        sc.nextLine();

                        if (removeIndex >= 0 && removeIndex < tasks.size()) {
                            System.out.println(" Task removed: " + tasks.remove(removeIndex));
                        } else {
                            System.out.println(" Invalid Task Number! ");
                        }
                    }
                    break;

                case 3:

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks yet!!");

                    } else {
                        System.out.println(" your tasks");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println(i + 1 + "." + tasks.get(i));
                        }
                    }
                    break;
                case 4:
                    System.out.println(" Exiting ");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid, try again");

            }
        }
    }
}