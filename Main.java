import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Console menu for the Banking App.
 */
public class Main {
    private static final String DATA_DIR = "data";

    public static void main(String[] args) {
        Bank bank = new Bank();
        try {
            bank.load(DATA_DIR);
        } catch (IOException e) {
            System.out.println("Could not load saved data: " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": openSavings(bank, scanner); break;
                    case "2": openChecking(bank, scanner); break;
                    case "3": deposit(bank, scanner); break;
                    case "4": withdraw(bank, scanner); break;
                    case "5": transfer(bank, scanner); break;
                    case "6": System.out.println(bank.find(ask(scanner, "Account number: "))); break;
                    case "7": listAccounts(bank); break;
                    case "8": history(bank, scanner); break;
                    case "9":
                        bank.addInterestToAllSavings();
                        System.out.println("Interest added to all savings accounts.");
                        break;
                    case "0":
                        bank.save(DATA_DIR);
                        System.out.println("Data saved. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                }
            } catch (InsufficientFundsException | IllegalArgumentException | NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n========== Banking App ==========");
        System.out.println("1. Open savings account");
        System.out.println("2. Open checking account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Show account");
        System.out.println("7. List all accounts");
        System.out.println("8. Transaction history");
        System.out.println("9. Add interest to all savings accounts");
        System.out.println("0. Save and exit");
        System.out.print("Choose an option: ");
    }

    /** Reads a line and removes '|' (used as a file separator). */
    private static String ask(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim().replace("|", "/");
    }

    private static double askAmount(Scanner scanner, String prompt) {
        String text = ask(scanner, prompt);
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + text + "\" is not a valid number.");
        }
    }

    private static String askOwner(Scanner scanner) {
        String owner = ask(scanner, "Owner name: ");
        if (owner.isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        return owner;
    }

    private static void openSavings(Bank bank, Scanner scanner) {
        String owner = askOwner(scanner);
        double deposit = askAmount(scanner, "Initial deposit: ");
        double rate = askAmount(scanner, "Interest rate in % (e.g. 3): ") / 100.0;
        System.out.println("Opened: " + bank.openSavings(owner, deposit, rate));
    }

    private static void openChecking(Bank bank, Scanner scanner) {
        String owner = askOwner(scanner);
        double deposit = askAmount(scanner, "Initial deposit: ");
        double overdraft = askAmount(scanner, "Overdraft limit: ");
        System.out.println("Opened: " + bank.openChecking(owner, deposit, overdraft));
    }

    private static void deposit(Bank bank, Scanner scanner) {
        Account account = bank.find(ask(scanner, "Account number: "));
        account.deposit(askAmount(scanner, "Amount: "));
        System.out.println("Done. " + account);
    }

    private static void withdraw(Bank bank, Scanner scanner) throws InsufficientFundsException {
        Account account = bank.find(ask(scanner, "Account number: "));
        account.withdraw(askAmount(scanner, "Amount: "));
        System.out.println("Done. " + account);
    }

    private static void transfer(Bank bank, Scanner scanner) throws InsufficientFundsException {
        String from = ask(scanner, "From account: ");
        String to = ask(scanner, "To account: ");
        bank.transfer(from, to, askAmount(scanner, "Amount: "));
        System.out.println("Transfer complete.");
    }

    private static void listAccounts(Bank bank) {
        if (bank.getAllAccounts().isEmpty()) {
            System.out.println("No accounts yet.");
            return;
        }
        bank.getAllAccounts().forEach(System.out::println);
    }

    private static void history(Bank bank, Scanner scanner) {
        Account account = bank.find(ask(scanner, "Account number: "));
        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions in this session.");
        } else {
            account.getTransactions().forEach(System.out::println);
        }
    }
}
