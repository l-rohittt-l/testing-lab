/**
 * Day 06 - Custom Checked Exception
 * Extends Exception (checked – must be declared with throws or caught)
 */
public class InsufficientFundsException extends Exception {

    private double amount;

    public InsufficientFundsException(double amount) {
        super("Insufficient funds. Short by: " + amount);
        this.amount = amount;
    }

    public double getAmount() { return amount; }
}
