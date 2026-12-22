package workshop4;

public class ExceptionReliabilityDemo {

    public static void main(String[] args) {

        int firstNumber = 20;
        int secondNumber = 0;

        System.out.println("Program started.");

        try {
            int result = firstNumber / secondNumber;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }
        finally {
            System.out.println("Calculation process completed.");
        }

        System.out.println("Program continues normally.");
        System.out.println("Program completed successfully.");
    }
}
