
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = 0;
        int sum = 0;
        int amountOfPositives = 0;
        double average = 0.0;

        while (true) {
            number = Integer.valueOf(scanner.nextLine());

            if (number == 0) {
                break;
            }

            if (number > 0) {
                amountOfPositives = amountOfPositives + 1;
                sum = sum + number;
            }

            average = (double) sum / (double) amountOfPositives;

        }
        if (amountOfPositives == 0) {
            System.out.println("Cannot calculate the average");
        }
        if (average > 0) {
            System.out.println(average);
        }

    }
}
