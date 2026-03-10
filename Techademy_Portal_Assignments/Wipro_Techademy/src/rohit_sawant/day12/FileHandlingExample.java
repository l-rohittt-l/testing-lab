package rohit_sawant.day12;

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandlingExample {

    public static void main(String[] args) {

        // 🔹 Logic for creating a new file
        try {
            File file = new File("Demo.txt");

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // 🔹 Logic for writing inside the file
        try {
            // Step 1: Create FileWriter object
            FileWriter fileWriter = new FileWriter("Demo.txt");

            // Step 2: Write text into the file
            fileWriter.write("Testing a demo file handling txt file.\n");
            fileWriter.write("This line is written from Java program.");

            // Step 3: Close the writer
            fileWriter.close();

            System.out.println("Data written successfully");

        } catch (IOException e) {
            System.out.println("Error occurred while writing to file.");
        }

        // 🔹 Logic for reading from the file
        try {
            // Step 1: Create FileReader object
            FileReader fileReader = new FileReader("Demo.txt");

            // Step 2: Read character by character
            int ch;
            System.out.println("\nReading from file:");
            while ((ch = fileReader.read()) != -1) {
                System.out.print((char) ch);
            }

            // Step 3: Close the reader
            fileReader.close();

        } catch (IOException e) {
            System.out.println("Error occurred while reading the file.");
        }
    }
}
