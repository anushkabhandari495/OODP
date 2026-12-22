package workshop4;

import java.util.Scanner;

// Creating a custom exception
class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

public class InvalidAgeDemo {

    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException(
                "Age must be 18 or above."
            );
        }

        System.out.println("Valid age.");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = input.nextInt();

            checkAge(age);
        }
        catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Please enter a valid number.");
        }

        input.close();
    }
}
