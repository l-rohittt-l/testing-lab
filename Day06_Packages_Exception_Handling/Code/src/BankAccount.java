/**
 * Day 06 - BankAccount using custom exceptions
 */
public class BankAccount {

    private String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner   = owner;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        System.out.printf("Deposited: %.2f | New balance: %.2f%n", amount, balance);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        balance -= amount;
        System.out.printf("Withdrawn: %.2f | New balance: %.2f%n", amount, balance);
    }

    public double getBalance() { return balance; }
    public String getOwner()   { return owner;   }
}
