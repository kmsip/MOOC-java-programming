
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Where to?");
        int numberTo = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from?");
        int numberFrom = Integer.valueOf(scanner.nextLine());

        if (numberTo >= numberFrom) {
            for (int i = numberFrom; i <= numberTo; i++) {
                System.out.println(i);
            }
        }

    }
}
