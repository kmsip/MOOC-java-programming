
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int firstContainer = 0;
        int secondContainer = 0;
        while (true) {

            if (firstContainer < 100) {
                System.out.println("First: " + firstContainer + "/100");
            } else if (firstContainer >= 100){
                firstContainer = 100;
                System.out.println("First: " + firstContainer + "/100");
            }
            
            if (secondContainer < 100) {
                System.out.println("Second: " + secondContainer + "/100");
            } else if (secondContainer >= 100){
                secondContainer = 100;
                System.out.println("Second: " + secondContainer + "/100");
            }

            String input = scan.nextLine();

            if (input.equals("quit")) {
                break;
            }

            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);
            if (command.equals("add")) {
                if (amount > 0 && firstContainer < 100) {
                    if (amount > 100){
                        amount = 100;
                    }
                    firstContainer += amount;
                }
                continue;
            }
            
            if (command.equals("move")){
                if (amount > 0 && secondContainer < 100) {
                    if (amount > firstContainer){
                        amount = firstContainer;
                    }
                    firstContainer -= amount;
                    secondContainer += amount;
                }
                if (firstContainer < 0){
                    firstContainer += amount;
                    secondContainer -= amount;
                }
                continue;
            }
            
            if (command.equals("remove")){
                if (secondContainer != 0){
                    secondContainer -= amount;
                } if (secondContainer < 0) {
                    secondContainer += amount;
                }
                continue;
            }

        }
    }

}
