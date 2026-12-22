package workshop4;

public class NestedTryCatchDemo {

    public static void main(String[] args) {

        try {

            System.out.println("Outer try block started.");

            try {
                int number = 10 / 0;
                System.out.println("Result: " + number);
            }
            catch (ArithmeticException e) {
                System.out.println("Inner catch: Cannot divide by zero.");
            }

            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Invalid array index.");
        }

        System.out.println("Program completed successfully.");
    }
}
