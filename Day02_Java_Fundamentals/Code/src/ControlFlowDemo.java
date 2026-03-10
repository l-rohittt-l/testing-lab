/**
 * Day 02 - Control Flow Statements
 * Demonstrates: if-else, switch, for, while, do-while, break, continue
 */
public class ControlFlowDemo {

    public static void main(String[] args) {

        // ── if-else if-else ───────────────────────────────────
        int marks = 75;
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        // ── switch ────────────────────────────────────────────
        String day = "MONDAY";
        switch (day) {
            case "MONDAY":
            case "TUESDAY":
            case "WEDNESDAY":
            case "THURSDAY":
            case "FRIDAY":
                System.out.println(day + " is a weekday.");
                break;
            case "SATURDAY":
            case "SUNDAY":
                System.out.println(day + " is a weekend.");
                break;
            default:
                System.out.println("Invalid day.");
        }

        // ── for loop ──────────────────────────────────────────
        System.out.print("for loop (1-5): ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ── while loop ────────────────────────────────────────
        System.out.print("while (powers of 2): ");
        int val = 1;
        while (val <= 32) {
            System.out.print(val + " ");
            val *= 2;
        }
        System.out.println();

        // ── do-while ──────────────────────────────────────────
        int count = 0;
        do {
            count++;
        } while (count < 5);
        System.out.println("do-while count: " + count);

        // ── break and continue ────────────────────────────────
        System.out.print("continue (skip even): ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("break (stop at 5): ");
        for (int i = 1; i <= 10; i++) {
            if (i > 5) break;
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
