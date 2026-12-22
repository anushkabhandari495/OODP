package workshop4;

// Creating a custom checked exception
class InvalidNumberException extends Exception {

    public InvalidNumberException(String message) {
        super(message);
    }
}

public class CustomCheckedExceptionDemo {

    static void checkNumber(int number) throws InvalidNumberException {

        if (number < 0) {
            throw new InvalidNumberException(
                "Negative numbers are not allowed."
            );
        }

        System.out.println("Valid number: " + number);
    }

    public static void main(String[] args) {

        try {
            checkNumber(-5);
        }
        catch (InvalidNumberException e) {
            System.out.println("Custom Checked Exception: " + e.getMessage());
        }

        // Demonstrating unchecked exception
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero.");
        }

        System.out.println("Program completed successfully.");
    }
}
