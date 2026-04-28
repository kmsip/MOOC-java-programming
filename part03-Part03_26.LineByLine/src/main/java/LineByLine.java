
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        while (!text.equals("")) {
            String[] strings = text.split(" ");
            for (String word : strings) {
                System.out.println(word);
            }
            
            text = scanner.nextLine();
        }
    }

}
