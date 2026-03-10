/**
 * Day 11 - Serialization and Deserialization Demo
 */
import java.io.*;
import java.util.*;

public class SerializationDemo {

    static final String FILE = "students.ser";

    // Serialize a list of students to file
    public static void serialize(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(students);
            System.out.println("Serialized " + students.size() + " students to " + FILE);
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
    }

    // Deserialize students from file
    @SuppressWarnings("unchecked")
    public static List<Student> deserialize() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            List<Student> students = (List<Student>) ois.readObject();
            System.out.println("Deserialized " + students.size() + " students.");
            return students;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {

        // Create student objects
        List<Student> original = new ArrayList<>();
        original.add(new Student("Alice", 101, 3.8, "secret1"));
        original.add(new Student("Bob",   102, 3.5, "secret2"));
        original.add(new Student("Carol", 103, 3.9, "secret3"));

        System.out.println("=== Before Serialization ===");
        original.forEach(System.out::println);

        // Serialize
        serialize(original);

        // Deserialize
        System.out.println("\n=== After Deserialization ===");
        List<Student> restored = deserialize();
        // Note: password field is null because it was 'transient'
        restored.forEach(System.out::println);

        // ── BufferedStream demo ───────────────────────────────
        System.out.println("\n=== Buffered Byte Stream ===");
        String data = "Buffered stream test data.";
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("buffer_test.txt"))) {
            bos.write(data.getBytes());
            System.out.println("Written with BufferedOutputStream.");
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("buffer_test.txt"))) {
            byte[] buf = bis.readAllBytes();
            System.out.println("Read back: " + new String(buf));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
