package workshop4;

import java.io.IOException;

public class ExceptionPropagationDemo {

    // First method
    static void methodOne() throws IOException {
        throw new IOException("Error in methodOne.");
    }

    // Second method
    static void methodTwo() throws IOException {
        methodOne();
    }

    // Main method
    public static void main(String[] args) {

        try {
            methodTwo();
        }
        catch (IOException e) {
            System.out.println("Exception handled in main method.");
            System.out.println("Message: " + e.getMessage());
        }

        System.out.println("Program completed successfully.");
    }
}
