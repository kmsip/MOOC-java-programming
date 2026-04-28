
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        while (!text.equals("")) {
            String[] strings = text.split(" ");
            for (String word : strings) {
                if (word.contains("av")) {
                    System.out.println(word);
                }

            }

            text = scanner.nextLine();
        }

    }
}
