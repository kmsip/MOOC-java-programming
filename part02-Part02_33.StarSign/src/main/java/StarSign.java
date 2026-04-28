
public class StarSign {

    public static void main(String[] args) {

        //The tests are not checking the main, so you can modify it freely.
        //NB: If the tests don't seem to pass, you should try the methods here
        //in the main to make sure they print the correct shapes!
        printStars(3);
        System.out.println("\n---");  // printing --- between the shapes
        printSquare(4);
        System.out.println("\n---");
        printRectangle(5, 6);
        System.out.println("\n---");
        printTriangle(3);
        System.out.println("\n---");
    }

    public static void printStars(int number) {
        int n = number;
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }

    public static void printSquare(int size) {
        int n = size;
        while (n <= size && n > 0) {
            printStars(size);
            n--;
        }
        System.out.println("");
    }

    public static void printRectangle(int width, int height) {
        int w = width;
        int h = height;
        while (h <= height && h > 0) {
            printStars(width);
            h--;
        }
        System.out.println("");
    }

    public static void printTriangle(int size) {
        int n = size;
        for (int i = 0; i <= n; i++) {
            printStars(i);
        }
        System.out.println("");
    }
}
