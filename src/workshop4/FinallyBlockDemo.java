package workshop4;

public class FinallyBlockDemo {

    public static void main(String[] args) {

        try {
            int number1 = 20;
            int number2 = 0;

            int result = number1 / number2;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled: Cannot divide by zero.");
        }
        finally {
            System.out.println("Finally block is always executed.");
        }

        System.out.println("Program completed successfully.");
    }
}
