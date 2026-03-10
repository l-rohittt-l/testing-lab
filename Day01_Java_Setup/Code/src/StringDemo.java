/**
 * Day 01 - String, StringBuffer, StringBuilder
 * Demonstrates: common String methods and mutable string classes
 */
public class StringDemo {

    public static void main(String[] args) {

        // ── String (immutable) ────────────────────────────────
        String name = "Wipro Training";
        System.out.println("Original  : " + name);
        System.out.println("Length    : " + name.length());
        System.out.println("UpperCase : " + name.toUpperCase());
        System.out.println("LowerCase : " + name.toLowerCase());
        System.out.println("Contains 'Training': " + name.contains("Training"));
        System.out.println("Replace   : " + name.replace("Wipro", "SDET"));
        System.out.println("Substring : " + name.substring(6));    // "Training"
        System.out.println("IndexOf   : " + name.indexOf("T"));
        System.out.println("Trim      : " + "  hello  ".trim());
        System.out.println("Split     : ");
        for (String part : "Java,Selenium,TestNG".split(",")) {
            System.out.println("  " + part);
        }

        // ── String comparison ─────────────────────────────────
        String a = new String("hello");
        String b = new String("hello");
        System.out.println("\n== comparison  : " + (a == b));       // false (different objects)
        System.out.println(".equals()      : " + a.equals(b));     // true (content equal)
        System.out.println("equalsIgnoreCase: " + "HELLO".equalsIgnoreCase("hello")); // true

        // ── StringBuffer (thread-safe, mutable) ───────────────
        System.out.println("\n=== StringBuffer ===");
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        sb.insert(5, ",");
        sb.reverse();
        System.out.println("After append+insert+reverse: " + sb);

        // ── StringBuilder (fast, mutable, not thread-safe) ────
        System.out.println("\n=== StringBuilder ===");
        StringBuilder sBuilder = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sBuilder.append("Day").append(i).append(" ");
        }
        System.out.println("StringBuilder result: " + sBuilder);
    }
}
