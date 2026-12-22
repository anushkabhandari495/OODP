package workshop4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInputErrorDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your first number: ");
            int number1 = input.nextInt();

            System.out.print("Enter your second number: ");
            int number2 = input.nextInt();

            int result = number1 / number2;

            System.out.println("Result: " + result);
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide a number by zero.");
        }
        finally {
            input.close();
            System.out.println("Input operation completed.");
        }
    }
}
