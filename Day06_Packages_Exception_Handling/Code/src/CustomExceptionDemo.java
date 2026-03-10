/**
 * Day 06 - Custom Exception Demo (main class)
 */
public class CustomExceptionDemo {

    // Validate user age – throws unchecked exception
    public static void registerUser(String name, int age) {
        if (age < 18 || age > 60) {
            throw new InvalidAgeException(age);
        }
        System.out.println("User registered: " + name + " (age " + age + ")");
    }

    public static void main(String[] args) {

        // ── Custom Checked Exception ──────────────────────────
        System.out.println("=== BankAccount ===");
        BankAccount acc = new BankAccount("Alice", 1000.00);
        acc.deposit(500.00);

        try {
            acc.withdraw(200.00);  // OK
            acc.withdraw(2000.00); // throws InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.printf("You need %.2f more.%n", e.getAmount());
        } finally {
            System.out.printf("Final balance for %s: %.2f%n",
                acc.getOwner(), acc.getBalance());
        }

        // ── Custom Unchecked Exception ────────────────────────
        System.out.println("
=== User Registration ===");
        String[] names = {"Bob", "Teen", "Senior"};
        int[]    ages  = {25, 15, 65};

        for (int i = 0; i < names.length; i++) {
            try {
                registerUser(names[i], ages[i]);
            } catch (InvalidAgeException e) {
                System.out.println("Registration failed – " + e.getMessage());
            }
        }

        // ── Exception chaining ────────────────────────────────
        System.out.println("
=== Exception Chaining ===");
        try {
            try {
                int[] arr = new int[2];
                arr[5] = 10; // ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new RuntimeException("Wrapped exception", e);  // chaining
            }
        } catch (RuntimeException e) {
            System.out.println("Caught wrapped: " + e.getMessage());
            System.out.println("Caused by     : " + e.getCause().getClass().getSimpleName());
        }
    }
}
