package workshop4;

import java.util.Scanner;

// Creating a custom exception
class NegativeNumberException extends Exception {

    public NegativeNumberException(String message) {
        super(message);
    }
}

public class NegativeNumberDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            if (number < 0) {
                throw new NegativeNumberException(
                    "Negative numbers are not allowed."
                );
            }

            System.out.println("You entered: " + number);
        }
        catch (NegativeNumberException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Invalid input. Please enter an integer.");
        }

        input.close();
    }
}
