
public class AdvancedAstrology {

    public static void printStars(int number) {
        int n = number;
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }

    public static void printSpaces(int number) {
        int n = number;
        for (int i = 0; i < n; i++) {
            System.out.print(" ");
        }
    }

    public static void printTriangle(int size) {
        int n = size;
        for (int i = 1; i <= n; i++) {

            printSpaces(size - i);

            printStars(i);
        }
    }

    public static void christmasTree(int height) {
        int h = height;
        for (int i = 0; i < h; i++) {

            printSpaces(height - i - 1);

            printStars(i + i + 1);

        }

        //retangle base
        int width = 3;
        int retangleHeight = 2;
        while (retangleHeight <= 2 && retangleHeight > 0) {
            printSpaces(height - 2);
            printStars(width);
            retangleHeight--;
        }
    }

    public static void main(String[] args) {
        // The tests are not checking the main, so you can modify it freely.

        printTriangle(3);
        System.out.println("---");
        christmasTree(4);
        System.out.println("---");
        christmasTree(10);
    }
}
