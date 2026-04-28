
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("File:");
        String file = scan.nextLine();

        System.out.println("Team:");
        String team = scan.nextLine();
        int count = 0;
        int wins = 0;
        int losses = 0;

        try (Scanner scanner = new Scanner(Paths.get(file))) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split(",");
                String homeTeam = parts[0];
                String visitingTeam = parts[1];
                int homePoints = Integer.valueOf(parts[2]);
                int visitingPoints = Integer.valueOf(parts[3]);

                for (String findTeam : parts) {
                    if (findTeam.equals(team)) {
                        count++;
                        if (findTeam.equals(homeTeam) && homePoints > visitingPoints) {
                            wins++;
                        } else if (findTeam.equals(homeTeam) && homePoints < visitingPoints) {
                            losses++;
                        } else if (findTeam.equals(visitingTeam) && homePoints > visitingPoints) {
                            losses++;
                        } else if (findTeam.equals(visitingTeam) && homePoints < visitingPoints){
                            wins++;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error!");
        }
        System.out.println("Games: " + count);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);

    }

}
