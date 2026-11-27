/**
 * Savings account: earns interest and can never go below zero.
 */
public class SavingsAccount extends Account {
    private final double interestRate; // e.g. 0.03 = 3%

    public SavingsAccount(String accountNumber, String owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() { return interestRate; }

    @Override
    protected double availableFunds() {
        return balance;
    }

    public void addInterest() {
        double interest = balance * interestRate;
        if (interest > 0) {
            balance += interest;
            record("Interest", interest);
        }
    }

    @Override
    public String getType() { return "SAVINGS"; }

    @Override
    public double getExtraValue() { return interestRate; }
}
