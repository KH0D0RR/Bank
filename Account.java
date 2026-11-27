import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base class for all bank accounts.
 * Subclasses decide how much money can be withdrawn (availableFunds).
 */
public abstract class Account {
    private final String accountNumber;
    private final String owner;
    protected double balance;
    private final List<String> transactions = new ArrayList<>();

    protected Account(String accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        record("Deposit", amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > availableFunds()) {
            throw new InsufficientFundsException(String.format(
                    "Insufficient funds. Available: %.2f, requested: %.2f", availableFunds(), amount));
        }
        balance -= amount;
        record("Withdrawal", amount);
    }

    /** How much money can currently be taken out of this account. */
    protected abstract double availableFunds();

    /** "SAVINGS" or "CHECKING" (used for display and saving to file). */
    public abstract String getType();

    /** The extra value stored for this account type (interest rate or overdraft limit). */
    public abstract double getExtraValue();

    protected void record(String type, double amount) {
        transactions.add(String.format("%-12s %10.2f   balance: %.2f", type, amount, balance));
    }

    public List<String> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public String toString() {
        return String.format("[%s] %-8s owner: %-15s balance: %.2f",
                accountNumber, getType(), owner, balance);
    }
}
