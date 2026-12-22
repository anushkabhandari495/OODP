package workshop4;

public class RethrowingExceptionDemo {

    static void checkNumber() {

        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {

            System.out.println("Exception caught in checkNumber().");

            // Rethrowing the exception
            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber();
        }
        catch (ArithmeticException e) {

            System.out.println("Exception rethrown and handled in main().");
            System.out.println("Message: " + e.getMessage());
        }

        System.out.println("Program completed successfully.");
    }
}
