/**
 * Day 02 - String Practice
 * Deeper practice on String API methods not fully covered on Day 01.
 * Demonstrates: charAt, indexOf, compareTo, format, valueOf,
 *               isEmpty, startsWith, endsWith, join, toCharArray.
 */
public class StringPractice {

    public static void main(String[] args) {

        // ── charAt and character traversal ────────────────────
        System.out.println("=== charAt & Character Traversal ===");
        String word = "Selenium";
        for (int i = 0; i < word.length(); i++) {
            System.out.print(word.charAt(i) + " ");
        }
        System.out.println();
        System.out.println("First char : " + word.charAt(0));   // S
        System.out.println("Last char  : " + word.charAt(word.length() - 1)); // m

        // ── indexOf and lastIndexOf ───────────────────────────
        System.out.println("\n=== indexOf / lastIndexOf ===");
        String sentence = "Java is great. Java is powerful.";
        System.out.println("First 'Java'  at index: " + sentence.indexOf("Java"));       // 0
        System.out.println("Last  'Java'  at index: " + sentence.lastIndexOf("Java"));   // 15
        System.out.println("'Python' found : " + (sentence.indexOf("Python") != -1));    // false

        // ── compareTo ────────────────────────────────────────
        System.out.println("\n=== compareTo ===");
        // Returns 0 if equal, negative if less, positive if greater (lexicographic)
        String s1 = "Apple";
        String s2 = "Mango";
        String s3 = "Apple";
        System.out.println("\"Apple\" compareTo \"Mango\" : " + s1.compareTo(s2));  // negative (A < M)
        System.out.println("\"Apple\" compareTo \"Apple\" : " + s1.compareTo(s3));  // 0
        System.out.println("\"Mango\" compareTo \"Apple\" : " + s2.compareTo(s1));  // positive

        // ── startsWith and endsWith ───────────────────────────
        System.out.println("\n=== startsWith / endsWith ===");
        String filename = "TestLogin.java";
        System.out.println("Starts with 'Test' : " + filename.startsWith("Test"));  // true
        System.out.println("Ends with '.java'  : " + filename.endsWith(".java"));   // true
        System.out.println("Ends with '.class' : " + filename.endsWith(".class"));  // false

        // ── isEmpty and isBlank ───────────────────────────────
        System.out.println("\n=== isEmpty / isBlank ===");
        String empty   = "";
        String blank   = "   ";
        String content = "hello";
        System.out.println("\"\"    isEmpty  : " + empty.isEmpty());    // true
        System.out.println("\"   \" isEmpty  : " + blank.isEmpty());    // false (has spaces)
        System.out.println("\"   \" isBlank  : " + blank.isBlank());    // true  (Java 11+)
        System.out.println("\"hello\" isEmpty: " + content.isEmpty());  // false

        // ── String.valueOf ────────────────────────────────────
        System.out.println("\n=== String.valueOf (convert to String) ===");
        int    num     = 42;
        double price   = 19.99;
        boolean active = true;
        System.out.println("valueOf(42)    : " + String.valueOf(num));     // "42"
        System.out.println("valueOf(19.99) : " + String.valueOf(price));   // "19.99"
        System.out.println("valueOf(true)  : " + String.valueOf(active));  // "true"
        System.out.println("valueOf('X')   : " + String.valueOf('X'));     // "X"

        // ── String.format ─────────────────────────────────────
        System.out.println("\n=== String.format ===");
        String name   = "Alice";
        int    age    = 28;
        double salary = 75000.50;
        String info = String.format("Name: %-10s | Age: %3d | Salary: %,.2f", name, age, salary);
        System.out.println(info);

        // Practical: build a formatted table
        System.out.println(String.format("%-5s %-12s %6s", "No.", "Module", "Days"));
        System.out.println("-".repeat(26));
        String[][] modules = {
            {"1", "Java Basics",    "2"},
            {"2", "OOP",            "2"},
            {"3", "Collections",    "1"},
            {"4", "Selenium",       "5"},
        };
        for (String[] row : modules) {
            System.out.println(String.format("%-5s %-12s %6s", row[0], row[1], row[2]));
        }

        // ── String.join ───────────────────────────────────────
        System.out.println("\n=== String.join ===");
        String csv  = String.join(", ", "Java", "Selenium", "TestNG", "Maven");
        String path = String.join("/", "com", "wipro", "training");
        System.out.println("CSV  : " + csv);   // Java, Selenium, TestNG, Maven
        System.out.println("Path : " + path);  // com/wipro/training

        // ── toCharArray ───────────────────────────────────────
        System.out.println("\n=== toCharArray ===");
        String text = "WIPRO";
        char[] chars = text.toCharArray();
        System.out.print("Chars: ");
        for (char c : chars) System.out.print("[" + c + "]");
        System.out.println();

        // Count vowels using toCharArray
        int vowels = 0;
        for (char c : "Automation Testing".toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) vowels++;
        }
        System.out.println("Vowels in 'Automation Testing': " + vowels);

        // ── String immutability proof ─────────────────────────
        System.out.println("\n=== Immutability Proof ===");
        String original = "Hello";
        String modified = original.concat(" World");   // creates a NEW String
        System.out.println("original : " + original);  // still "Hello" — unchanged
        System.out.println("modified : " + modified);  // "Hello World"
        System.out.println("Same object? " + (original == modified)); // false
    }
}
