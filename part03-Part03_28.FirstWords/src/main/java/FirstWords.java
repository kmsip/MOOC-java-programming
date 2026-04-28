
import java.util.Scanner;

public class FirstWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        while (!text.equals("")) {
            String[] strings = text.split(" ");

            System.out.println(strings[0]);

            text = scanner.nextLine();
        }

    }
}
