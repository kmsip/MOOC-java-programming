
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Statistics statsAll = new Statistics();
        Statistics statsEven = new Statistics();
        Statistics statsOdd = new Statistics();

        System.out.println("Enter numbers:");
        int number = 0;

        while (true) {
            number = Integer.valueOf(scanner.nextLine());
            if (number == -1) {
                break;
            }
            statsAll.addNumber(number);

            if (number % 2 == 0) {
                statsEven.addNumber(number);

            }
            if (number % 2 != 0) {
                statsOdd.addNumber(number);

            }
        }

        System.out.println("Sum: " + statsAll.sum());
        System.out.println("Sum of even numbers: " + statsEven.sum());
        System.out.println("Sum of odd numbers: " + statsOdd.sum());
    }
}
