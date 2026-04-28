
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int count = 0;
        String longestName = "";

        while (true) {
            String text = scanner.nextLine();
            if (text.equals("")) {
                break;
            }

            String[] parts = text.split(",");
            String name = parts[0];
            int age = Integer.valueOf(parts[1]);

            sum = sum + age;
            count++;

            if (name.length() > longestName.length()) {
                longestName = name;
            }

        }
        System.out.println("Longest name: " + longestName);
        if (count > 0) {
            System.out.println("Average of the birth years: " + (1.0 * sum / count));
        }

    }
}
