import java.util.Scanner;

public class main {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        TodoManager manager =new TodoManager();
        manager.loadFromFile();

        while(true){
            System.out.println("------TO-DO LIST------");
            System.out.println("1. VIEW TASKS");
            System.out.println("2. ADD TASKS");
            System.out.println("3. DELETE TASKS");
            System.out.println("4. MARK AS DONE");
            System.out.println("5. SAVE & EXIT ");
            System.out.println("Choose: ");
            
    
            int  choice =  sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1 -> manager.showTasks();
                case 2 -> {
                    System.out.println("TASK TITLE: ");
                    String title = sc.nextLine();
                    System.out.println("Priority(HIGH/MEDIUM/LOW)");
                    String priority = sc.nextLine().toUpperCase();
                    manager.addTask(title, priority);
                }
                case 3 -> {
                    manager.showTasks();
                    System.out.print("Task number to delete: ");
                    manager.deleteTask(sc.nextInt());
                }
                case 4 -> {
                    manager.showTasks();
                    System.out.print("Task number to mark done: ");
                    manager.markDone(sc.nextInt());
                }
                case 5 -> {
                    manager.saveToFile();
                    System.out.println("👋 Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice, try again.");
            }

            }
        }
    }
    

