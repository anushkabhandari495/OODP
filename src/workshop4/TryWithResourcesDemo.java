package workshop4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;

public class TryWithResourcesDemo {

    public static void main(String[] args) {

        // Creating a sample file
        try (FileWriter writer = new FileWriter("sample.txt")) {
            writer.write("Welcome to Java Exception Handling.");
        }
        catch (IOException e) {
            System.out.println("Error creating file.");
        }

        // Reading the file using try-with-resources
        try (BufferedReader reader =
                new BufferedReader(new FileReader("sample.txt"))) {

            String line = reader.readLine();

            System.out.println("File content: " + line);

        }
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        System.out.println("File operation completed.");
    }
}
