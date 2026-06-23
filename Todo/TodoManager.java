import java.util.*;
import java.io.*;

public class TodoManager {
    private ArrayList<Task> tasks =  new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

     public void addTask(String title ,String priority){
        tasks.add(new  Task(title, priority));
        System.out.println("✅ Task added!");
     }
     public void deleteTask(int index){
        if(index<1 || index>tasks.size()){
          System.out.println("❌ Invalid task number.");
          return;
        }
        tasks.remove(index-1);
        System.out.println("🗑️ Task deleted!");
     }

     public void markDone(int index){
        if(index<1 || index>tasks.size()){
            System.out.println("❌ Invalid task number.");
        }
        tasks.get(index-1).markDone();
        System.out.println("🎉 Task marked as done!");
     }
     public void showTasks(){
        if(tasks.isEmpty()){
            System.out.println("📭 No tasks yet!");
            return;
        }
        System.out.println("\n--- Your Tasks ---");
        for(int i = 0 ; i <tasks.size(); i++){
        System.out.println((i+1) + "." + tasks.get(i));

        }
        System.out.println("--------------------\n");
    }
    public void saveToFile(){
        try(PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))){
            for(Task t : tasks){
               writer.println(t.getTitle() + " , " + t.getPrioriity() + " , " + t.isDone());
            }
            System.out.println("💾 Tasks saved!");
        }catch(IOException e){
            System.out.println("❌ Error saving: " + e.getMessage());
        }
    }
    public void loadFromFile(){
        File file =  new File(FILE_NAME);
        if(!file.exists()){
            return;
        }
        try(Scanner sc = new Scanner(file)){
            while(sc.hasNextLine()){
                String[] parts = sc.nextLine().split(",");
                Task t = new Task(parts[0],parts[1]);
                if(parts[2].equals("true")) t.markDone();
                tasks.add(t);
            }
            System.out.println("📂 Tasks loaded!");
        }catch (IOException e) {
        System.out.println("❌ Error loading: " + e.getMessage());
    }
}
    }
    

