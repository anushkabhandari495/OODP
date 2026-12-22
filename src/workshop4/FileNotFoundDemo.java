package workshop4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileNotFoundDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter filename: ");
            String filename = input.nextLine();

            File file = new File(filename);

            Scanner fileReader = new Scanner(file);

            System.out.println("File content:");

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                System.out.println(line);
            }

            fileReader.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
        finally {
            input.close();
        }
    }
}
