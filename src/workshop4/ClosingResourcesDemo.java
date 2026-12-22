package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class ClosingResourcesDemo {

    public static void main(String[] args) {

        FileReader reader = null;

        try {
            reader = new FileReader("sample.txt");

            System.out.println("File opened successfully.");

            int data = reader.read();

            System.out.println("First character: " + (char) data);
        }
        catch (IOException e) {
            System.out.println("File operation error: " + e.getMessage());
        }
        finally {

            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed successfully.");
                }
            }
            catch (IOException e) {
                System.out.println("Error closing the file.");
            }

            System.out.println("Finally block executed.");
        }
    }
}
