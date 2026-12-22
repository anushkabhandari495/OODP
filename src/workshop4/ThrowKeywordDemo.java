package workshop4;

import java.util.Scanner;

public class ThrowKeywordDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = input.nextInt();

            if (age < 18) {
                throw new IllegalArgumentException(
                    "Age must be 18 or above."
                );
            }

            System.out.println("Valid age. You can register.");

        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Please enter a valid number.");
        }

        input.close();
    }
}
