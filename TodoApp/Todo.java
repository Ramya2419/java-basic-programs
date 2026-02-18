import java.util.*;

public class Todo {

    public static void main(String[] args) {

        ArrayList<String> tasks = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while(running){
            System.out.println("1. Add Tasks");
            System.out.println("2. View Tasks List");
            System.out.println("3. Delete Tasks");
            System.out.println("4. Exit");
            System.out.println("Enter your Choice:");
            int choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    System. out.println("Enter the task:");
                    String task = input.nextLine();
                    tasks.add(task);
                    System.out.println("Task added successfully");
                    break;
                case 2:
                    if(tasks.isEmpty()){
                        System.out.println("No tasks available");
                    }
                    else{
                         System.out.println("The tasks are:");
                        for( int i=0; i<tasks.size();i++){
                            System.out.println((i+1)+"."+tasks.get(i));
                    }

                    }
                   
                    break;
                case 3:
                    if(tasks.isEmpty()){
                        System.out.println("No tasks available");
                    }
                    else { 
                        System.out.println("Enter the task number to be deleted:");
                        int del = input.nextInt();
                        input.nextLine();
                        if( del > 0 && del <= tasks.size()){
                            tasks.remove(del-1);
                            System.out.println("Task deleted successfully");
                        }
                        else{
                            System.out.println("Invalid task number");
                        }
                    }
                    
                    break;
                case 4:
                    running = false;
                    System.out.println("Existing App");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        input.close();
    }

}