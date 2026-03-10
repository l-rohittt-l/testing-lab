/**
 * Day 02 - Arrays in Java
 * Demonstrates: 1D array, 2D array, enhanced for loop, sorting
 */
import java.util.Arrays;

public class ArrayDemo {

    public static void main(String[] args) {

        // ── 1D Array ──────────────────────────────────────────
        int[] scores = {85, 42, 97, 61, 73};
        System.out.println("Original: " + Arrays.toString(scores));

        Arrays.sort(scores);
        System.out.println("Sorted  : " + Arrays.toString(scores));
        System.out.println("Max     : " + scores[scores.length - 1]);
        System.out.println("Min     : " + scores[0]);

        // Sum using enhanced for
        int total = 0;
        for (int s : scores) total += s;
        System.out.println("Average : " + (total / scores.length));

        // ── 2D Array (matrix) ─────────────────────────────────
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\n2D Matrix:");
        for (int[] row : matrix) {
            for (int cell : row) {
                System.out.printf("%3d", cell);
            }
            System.out.println();
        }

        // ── String array ──────────────────────────────────────
        String[] modules = {"Java", "Selenium", "TestNG", "Maven", "Cucumber"};
        System.out.println("\nTraining modules:");
        for (int i = 0; i < modules.length; i++) {
            System.out.println((i + 1) + ". " + modules[i]);
        }
    }
}
