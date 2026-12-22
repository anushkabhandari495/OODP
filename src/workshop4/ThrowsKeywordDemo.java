package workshop4;

import java.io.IOException;

public class ThrowsKeywordDemo {

    // Method declaring an exception using throws
    static void checkFile() throws IOException {

        throw new IOException("File could not be opened.");
    }

    public static void main(String[] args) {

        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        System.out.println("Program completed successfully.");
    }
}
