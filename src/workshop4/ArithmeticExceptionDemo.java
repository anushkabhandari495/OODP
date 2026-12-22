package workshop4;

public class ArithmeticExceptionDemo {

    public static void main(String[] args) {

        try {
            int number1 = 20;
            int number2 = 0;

            int result = number1 / number2;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide a number by zero.");
        }

        System.out.println("Program continues normally.");
    }
}
