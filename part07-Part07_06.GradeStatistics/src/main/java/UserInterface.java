import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {
    
    private Scanner scanner;
    private Grade grade;
    
    public UserInterface(Scanner scanner, Grade grade){
        this.scanner = scanner;
        this.grade = grade;
    }
    
    public void start(){
        Scanner scan = new Scanner(System.in);
        Grade points = new Grade();
        System.out.println("Enter point totals, -1 stops:");
        
        while (true){
            int input = Integer.valueOf(scan.nextLine());
            
            if (input == -1){
                break;
            }
            
            points.addGradeBasedOnPoints(input);
        }
        System.out.println("Point average (all): " + points.pointsAverage());
        
        if (points.passingAverage() == 0){
            System.out.println("Point average (passing): -");
        } else {
            System.out.println("Point average (passing): " + points.passingAverage());
        }
        System.out.println("Pass percentage: " + points.passPercentage());
        System.out.println("Grade distribution: ");
        int grade = 5;
        while (grade >= 0) {
            int stars = points.numberOfGrades(grade);
            System.out.print(grade + ": ");
            printStars(stars);
            System.out.println("");

            grade = grade - 1;
        }
    }
    
    public static void printStars(int stars) {
        while (stars > 0) {
            System.out.print("*");
            stars--;
        }
    }
}
