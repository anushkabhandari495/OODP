package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class CheckedUncheckedDemo {

    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("sample.txt");
            file.close();

            System.out.println("File opened successfully.");
        }
        catch (IOException e) {
            System.out.println("Checked Exception: File not found.");
        }

        // Unchecked Exception
        try {
            int number1 = 10;
            int number2 = 0;

            int result = number1 / number2;

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero.");
        }

        System.out.println("Program completed.");
    }
}
