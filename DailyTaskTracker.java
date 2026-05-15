import java.util.Scanner;

class Task {

    int taskId;
    String taskName;
    String status;

    // Constructor
    Task(int taskId, String taskName) {

        this.taskId = taskId;
        this.taskName = taskName;
        this.status = "Pending";
    }

    // Display Task
    void displayTask() {

        System.out.println("-----------------------------------");
        System.out.println("Task ID     : " + taskId);
        System.out.println("Task Name   : " + taskName);
        System.out.println("Task Status : " + status);
        System.out.println("-----------------------------------");
    }
}

public class DailyTaskTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Task tasks[] = new Task[100];

        int count = 0;

        int choice;

        do {

            System.out.println("\n====== DAILY TASK TRACKER ======");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                // Add Task
                case 1:

                    System.out.print("Enter Task ID : ");

                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Task Name : ");

                    String name = sc.nextLine();

                    tasks[count] = new Task(id, name);

                    count++;

                    System.out.println("Task Added Successfully");

                    break;

                // View Tasks
                case 2:

                    if(count == 0) {

                        System.out.println("No Tasks Available");
                    }
                    else {

                        for(int i = 0; i < count; i++) {

                            if(tasks[i] != null) {

                                tasks[i].displayTask();
                            }
                        }
                    }

                    break;

                // Mark Task Completed
                case 3:

                    System.out.print("Enter Task ID : ");

                    int completeId = sc.nextInt();

                    boolean completed = false;

                    for(int i = 0; i < count; i++) {

                        if(tasks[i] != null &&
                           tasks[i].taskId == completeId) {

                            tasks[i].status = "Completed";

                            System.out.println("Task Marked as Completed");

                            completed = true;

                            break;
                        }
                    }

                    if(completed == false) {

                        System.out.println("Task Not Found");
                    }

                    break;

                // Delete Task
                case 4:

                    System.out.print("Enter Task ID : ");

                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for(int i = 0; i < count; i++) {

                        if(tasks[i] != null &&
                           tasks[i].taskId == deleteId) {

                            tasks[i] = null;

                            System.out.println("Task Deleted Successfully");

                            deleted = true;

                            break;
                        }
                    }

                    if(deleted == false) {

                        System.out.println("Task Not Found");
                    }

                    break;

                // Exit
                case 5:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 5);

        sc.close();
    }
}