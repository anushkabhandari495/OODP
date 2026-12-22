package workshop4;

public class MultiCatchDemo {

    public static void main(String[] args) {

        try {

            int numbers[] = {10, 20, 30};

            int number = 10 / 0;

            System.out.println(numbers[5]);

        }
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Exception handled: " + e);
        }

        System.out.println("Program completed successfully.");
    }
}
