import java.util.ArrayList;
import java.util.Scanner;

public class TodoList {
    private ArrayList<String> todos = new ArrayList<>();
    
    public void addTodo(String item) {
        todos.add(item);
        System.out.println("Added: " + item);
    }
    
    public void removeTodo(int index) {
        if (index >= 0 && index < todos.size()) {
            System.out.println("Removed: " + todos.remove(index));
        } else {
            System.out.println("Invalid index!");
        }
    }
    
    public void displayTodos() {
        if (todos.isEmpty()) {
            System.out.println("List is empty.");
        } else {
            for (int i = 0; i < todos.size(); i++) {
                System.out.println((i + 1) + ". " + todos.get(i));
            }
        }
    }
    
    public static void main(String[] args) {
        TodoList todoList = new TodoList();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n1-Add 2-Remove 3-Show 4-Exit");
            System.out.print("Option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.print("Task: ");
                    todoList.addTodo(scanner.nextLine());
                    break;
                case 2:
                    todoList.displayTodos();
                    System.out.print("Number: ");
                    todoList.removeTodo(scanner.nextInt() - 1);
                    scanner.nextLine();
                    break;
                case 3:
                    todoList.displayTodos();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
