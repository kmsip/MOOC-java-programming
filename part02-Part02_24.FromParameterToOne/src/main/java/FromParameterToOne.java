
public class FromParameterToOne {

    public static void main(String[] args) {

        printFromNumberToOne(5);

    }

    public static void printFromNumberToOne(int number) {
        int i = 1;
        System.out.println(number);
        while (number > i) {
            number--;
            System.out.println(number);
        }
    }

}
