
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = 0;
        int sum = 0;
        int amountOfNumbers = 0;
        double average = 0.0;

        while (true) {
            System.out.println("Give a number:");
            number = Integer.valueOf(scanner.nextLine());

            if (number == 0) {
                break;
            }

            sum = sum + number;
            amountOfNumbers = amountOfNumbers + 1;
            average = (double) sum / (double) amountOfNumbers;
        }

        System.out.println("Average of the numbers: " + average);

    }
}
