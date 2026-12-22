package workshop4;

public class ExceptionVsError {

    public static void main(String[] args) {

        // Demonstrating Exception
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e);
        }

        // Demonstrating Error
        try {
            throw new AssertionError("This is an Error example");
        }
        catch (AssertionError e) {
            System.out.println("Error occurred: " + e);
        }

        System.out.println("Program completed successfully.");
    }
}
