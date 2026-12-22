package workshop4;

import java.io.IOException;

public class ThrowVsThrowsDemo {

    // Demonstrating throws
    static void checkFile() throws IOException {
        throw new IOException("File could not be opened.");
    }

    // Demonstrating throw
    static void checkAge(int age) {
        if (age < 18) {
            throw new IllegalArgumentException(
                "Age must be 18 or above."
            );
        }

        System.out.println("Valid age.");
    }

    public static void main(String[] args) {

        // Handling the exception declared using throws
        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println("Throws example: " + e.getMessage());
        }

        // Handling the exception created using throw
        try {
            checkAge(15);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Throw example: " + e.getMessage());
        }

        System.out.println("Program completed successfully.");
    }
}
