
import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {

    private Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        ArrayList<Bird> birdDB = new ArrayList<>();

        while (true) {
            System.out.println("?");
            String command = scanner.nextLine();

            if (command.equals("Quit")) {
                break;
            }

            if (command.equals("Add")) {
                System.out.println("Name: ");
                String name = scanner.nextLine();
                System.out.println("Name in Latin: ");
                String latinName = scanner.nextLine();

                Bird bird = new Bird(name, latinName);
                birdDB.add(bird);
                continue;
            }

            if (command.equals("Observation")) {
                System.out.println("Bird?");
                String observedBird = scanner.nextLine();
                boolean found = false;

                for (Bird bird : birdDB) {
                    if (bird.getName().equals(observedBird)) {
                        bird.addObservation(1);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Not a bird!");
                }
                continue;
            }

            if (command.equals("All")) {
                for (Bird bird : birdDB) {
                    System.out.println(bird);
                }
                continue;
            }

            if (command.equals("One")) {
                System.out.println("Bird?");
                String oneBird = scanner.nextLine();

                for (Bird bird : birdDB) {
                    if (bird.getName().equals(oneBird)) {
                        System.out.println(bird);
                    }
                }
            }

        }
    }

}
