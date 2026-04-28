
import java.util.ArrayList;

public class Grade {

    private ArrayList<Integer> grades;
    private ArrayList<Integer> points;

    public Grade() {
        this.grades = new ArrayList<>();
        this.points = new ArrayList<>();
    }

    public ArrayList<Integer> getPoints() {
        return points;
    }

    public void addPoints(int point) {
        if (point >= 0 && point <= 100) {
            points.add(point);
        }
    }

    public void addGradeBasedOnPoints(int points) {
        if (points >= 0 && points <= 100) {
            this.grades.add(pointsToGrade(points));
            this.points.add(points);
        }

    }

    public int numberOfGrades(int grade) {
        int count = 0;
        for (int received : this.grades) {
            if (received == grade) {
                count++;
            }
        }

        return count;
    }

    public int participants() {
        int participants = 0;
        for (int point : points) {
            participants++;
        }
        return participants;
    }

    public double pointsAverage() {
        int pointSum = 0;
        int pointCount = 0;

        for (int point : points) {
            pointSum += point;
            pointCount++;
        }
        return 1.0 * pointSum / pointCount;
    }

    public double passingAverage() {
        int sum = 0;
        int count = 0;
        for (int point : points) {
            if (point >= 50) {
                sum += point;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return 1.0 * sum / count;
    }

    public double passPercentage() {
        int passing = 0;
        for (int point : points) {
            if (point >= 50) {
                passing++;
            }
        }
        return 100.0 * passing / this.participants();
    }

    public static int pointsToGrade(int points) {

        int grade = 0;
        if (points < 50) {
            grade = 0;
        } else if (points < 60) {
            grade = 1;
        } else if (points < 70) {
            grade = 2;
        } else if (points < 80) {
            grade = 3;
        } else if (points < 90) {
            grade = 4;
        } else {
            grade = 5;
        }

        return grade;
    }

}
