
import java.util.Scanner;

public class LastWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        while (!text.equals("")) {
            String[] strings = text.split(" ");
            int last = strings.length - 1;
            System.out.println(strings[last]);

            text = scanner.nextLine();
        }


    }
}
