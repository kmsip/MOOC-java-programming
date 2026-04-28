
import java.util.Scanner;

public class UserInterface {

    private TodoList todoList;
    private Scanner scanner;

    public UserInterface(TodoList todoList, Scanner scanner) {
        this.todoList = todoList;
        this.scanner = scanner;
    }

    public void start() {

        while (true) {
            System.out.println("Command:");
            String command = scanner.nextLine();
            boolean stop = command.equals("stop");

            if (stop) {
                break;
            }

            if (command.equals("add")) {
                System.out.println("To add: ");
                String note = scanner.nextLine();

                if (note.equals("stop")) {
                    break;
                } else {
                   todoList.add(note); 
                }
                
                continue;
            }
            
            if (command.equals("list")){
                todoList.print();
                continue;
            }
            
            if (command.equals("remove")){
                System.out.println("Which one is removed?");
                String remove = scanner.nextLine();
                int removeIndex = Integer.valueOf(remove);
                
                if (remove.equals("stop")) {
                    break;
                } else {
                    todoList.remove(removeIndex);
                }
                continue;
            }
        }
    }
}
