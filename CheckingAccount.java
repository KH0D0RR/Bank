/**
 * Checking account: may go below zero, up to the overdraft limit.
 */
public class CheckingAccount extends Account {
    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() { return overdraftLimit; }

    @Override
    protected double availableFunds() {
        return balance + overdraftLimit;
    }

    @Override
    public String getType() { return "CHECKING"; }

    @Override
    public double getExtraValue() { return overdraftLimit; }
}
