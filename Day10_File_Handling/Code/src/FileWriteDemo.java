/**
 * Day 10 - Writing to files using FileWriter and BufferedWriter
 */
import java.io.*;

public class FileWriteDemo {

    public static void main(String[] args) {

        String fileName = "training_log.txt";

        // ── FileWriter (simple write) ─────────────────────────
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("Wipro Training Log\n");
            fw.write("==================\n");
            fw.write("Day 10: File Handling\n");
            System.out.println("Written with FileWriter: " + fileName);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ── BufferedWriter (append mode) ──────────────────────
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write("Topic: IO Classes");
            bw.newLine();
            bw.write("Status: Completed");
            bw.newLine();
            System.out.println("Appended with BufferedWriter.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ── PrintWriter (formatted output) ────────────────────
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName, true))) {
            pw.printf("Date: %s%n", java.time.LocalDate.now());
            System.out.println("Appended with PrintWriter.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("File write operations complete.");
    }
}
