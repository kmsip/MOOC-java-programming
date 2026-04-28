
import java.util.Scanner;

public class TextUI {

    private Scanner scanner;
    private SimpleDictionary dictionary;

    public TextUI(Scanner scanner, SimpleDictionary dictionary) {
        this.scanner = scanner;
        this.dictionary = dictionary;
    }

    public void start() {

        while (true) {
            System.out.println("Command:");
            String command = scanner.nextLine();
            boolean end = command.equals("end");

            if (end) {
                System.out.println("Bye bye!");
                break;
            }

            if (command.equals("add")) {
                System.out.println("Word: ");
                String word = scanner.nextLine();

                if (word.equals("end")) {
                    System.out.println("Bye bye!");
                    break;
                }

                System.out.println("Translation: ");
                String translation = scanner.nextLine();

                if (translation.equals("end")) {
                    System.out.println("Bye bye!");
                    break;
                }

                dictionary.add(word, translation);
                continue;
            }

            if (command.equals("search")) {
                System.out.println("To be translated: ");
                String search = scanner.nextLine();
                if (search.equals("end")) {
                    System.out.println("Bye bye!");
                    break;
                }
                String translation = dictionary.translate(search);                
                if (translation == null) {
                    System.out.println("Word " + search + " was not found");
                } else {
                    System.out.println("Translation: " + translation);       
                }
                continue; 
                
            }
            
            System.out.println("Unknown command");

        }

    }

}
