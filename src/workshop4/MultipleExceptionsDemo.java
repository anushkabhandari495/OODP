
package workshop4;

public class MultipleExceptionsDemo {

    public static void main(String[] args) {

        try {

            // ArithmeticException
            int number1 = 10;
            int number2 = 0;
            int result = number1 / number2;

            System.out.println("Result: " + result);

            // ArrayIndexOutOfBoundsException
            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

            // NullPointerException
            String name = null;
            System.out.println(name.length());

        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled.");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled.");
        }
        catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }

        System.out.println("Program completed.");
    }
}
