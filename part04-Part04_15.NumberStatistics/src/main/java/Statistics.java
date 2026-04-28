
public class Statistics {

    private int count;
    private int sum;

    public Statistics() {
        int numberCount = count;
        this.sum = 0;

    }

    public void addNumber(int number) {
        sum = sum + number;
        count++;
    }

    public int getCount() {
        return count;
    }

    public int sum() {
        return sum;
    }

    public double average() {
        if (count > 0) {
            return 1.0 * sum / count;
        } else {
            return 0;
        }
    }
}
