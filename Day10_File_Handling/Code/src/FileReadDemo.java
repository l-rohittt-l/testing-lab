/**
 * Day 10 - Reading files using FileReader, BufferedReader, and Scanner
 */
import java.io.*;
import java.util.Scanner;

public class FileReadDemo {

    public static void main(String[] args) {

        String fileName = "training_log.txt";

        // First create the file if it doesn't exist
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("Line 1: Java Fundamentals\n");
            fw.write("Line 2: OOP Concepts\n");
            fw.write("Line 3: Exception Handling\n");
            fw.write("Line 4: Collections\n");
            fw.write("Line 5: File Handling\n");
        } catch (IOException e) {
            System.out.println("Could not create file: " + e.getMessage());
            return;
        }

        // ── BufferedReader (line-by-line) ─────────────────────
        System.out.println("=== BufferedReader ===");
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNum = 1;
            while ((line = br.readLine()) != null) {
                System.out.println(lineNum++ + ": " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }

        // ── Scanner (token-based) ─────────────────────────────
        System.out.println("\n=== Scanner ===");
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }

        // ── File metadata ─────────────────────────────────────
        System.out.println("\n=== File Metadata ===");
        File f = new File(fileName);
        System.out.println("Name   : " + f.getName());
        System.out.println("Exists : " + f.exists());
        System.out.println("Size   : " + f.length() + " bytes");
        System.out.println("Path   : " + f.getAbsolutePath());
    }
}
