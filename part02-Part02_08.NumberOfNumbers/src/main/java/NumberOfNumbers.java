
import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int values = 0;
        int sum = 0;

        while (true) {
            System.out.println("Give a number:");
            values = Integer.valueOf(scanner.nextLine());

            if (values == 0) {
                break;
            }

            sum = sum + 1;

        }

        System.out.println("Number of numbers: " + sum);

    }
}
