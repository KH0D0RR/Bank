import java.io.*;
import java.util.*;

/**
 * Manages all accounts and handles saving/loading.
 */
public class Bank {
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextNumber = 1000;

    public SavingsAccount openSavings(String owner, double initialDeposit, double interestRate) {
        SavingsAccount account = new SavingsAccount(newNumber(), owner, 0, interestRate);
        if (initialDeposit > 0) account.deposit(initialDeposit);
        accounts.put(account.getAccountNumber(), account);
        return account;
    }

    public CheckingAccount openChecking(String owner, double initialDeposit, double overdraftLimit) {
        CheckingAccount account = new CheckingAccount(newNumber(), owner, 0, overdraftLimit);
        if (initialDeposit > 0) account.deposit(initialDeposit);
        accounts.put(account.getAccountNumber(), account);
        return account;
    }

    private String newNumber() {
        return "ACC" + (nextNumber++);
    }

    public Account find(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new NoSuchElementException("No account found with number " + accountNumber + ".");
        }
        return account;
    }

    public void transfer(String fromNumber, String toNumber, double amount)
            throws InsufficientFundsException {
        if (fromNumber.equals(toNumber)) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        Account from = find(fromNumber);
        Account to = find(toNumber);
        from.withdraw(amount); // throws if there is not enough money
        to.deposit(amount);
    }

    public void addInterestToAllSavings() {
        for (Account a : accounts.values()) {
            if (a instanceof SavingsAccount) {
                ((SavingsAccount) a).addInterest();
            }
        }
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    // ---------- Persistence (balances only; transaction history is not saved) ----------

    public void save(String dir) throws IOException {
        File folder = new File(dir);
        if (!folder.exists() && !folder.mkdirs()) {
            throw new IOException("Could not create folder: " + dir);
        }
        try (PrintWriter out = new PrintWriter(new FileWriter(new File(folder, "accounts.txt")))) {
            for (Account a : accounts.values()) {
                out.println(a.getType() + "|" + a.getAccountNumber() + "|" + a.getOwner() + "|"
                        + a.getBalance() + "|" + a.getExtraValue());
            }
        }
    }

    public void load(String dir) throws IOException {
        File file = new File(dir, "accounts.txt");
        if (!file.exists()) return;
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\\|", -1);
                if (p.length < 5) continue;
                try {
                    double balance = Double.parseDouble(p[3]);
                    double extra = Double.parseDouble(p[4]);
                    Account account = p[0].equals("SAVINGS")
                            ? new SavingsAccount(p[1], p[2], balance, extra)
                            : new CheckingAccount(p[1], p[2], balance, extra);
                    accounts.put(account.getAccountNumber(), account);
                    int number = Integer.parseInt(p[1].replace("ACC", ""));
                    if (number >= nextNumber) nextNumber = number + 1;
                } catch (NumberFormatException e) {
                    // skip corrupted line
                }
            }
        }
    }
}
