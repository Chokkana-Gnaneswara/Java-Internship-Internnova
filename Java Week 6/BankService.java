import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class BankService {
    private final ArrayList<BankAccount> accounts = new ArrayList<>();
    private final HashSet<Integer> accountNumbers = new HashSet<>();
    private final HashMap<Integer, BankAccount> accountMap = new HashMap<>();

    public synchronized void createAccount(int number, String name, double balance) {
        if (number <= 0) {
            throw new IllegalArgumentException("Account number must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative or invalid.");
        }
        if (accountNumbers.contains(number)) {
            throw new IllegalArgumentException("Account number already exists!");
        }

        BankAccount account = new SavingsAccount(number, name.trim(), balance);
        accounts.add(account);
        accountNumbers.add(number);
        accountMap.put(number, account);
        System.out.println("Account created successfully!");
    }

    public synchronized BankAccount findAccount(int number) {
        BankAccount account = accountMap.get(number);
        if (account == null) {
            throw new IllegalArgumentException("Account not found!");
        }
        return account;
    }

    public synchronized void deposit(int number, double amount) {
        findAccount(number).deposit(amount);
        FileManager.saveAccounts(this);
    }

    public synchronized void withdraw(int number, double amount) {
        findAccount(number).withdraw(amount);
        FileManager.saveAccounts(this);
    }

    public synchronized void transfer(int from, int to, double amount) {
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        BankAccount sender = findAccount(from);
        BankAccount receiver = findAccount(to);

        // Validate before changing either balance.
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }
        if (amount > sender.getBalance()) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        sender.withdraw(amount);
        receiver.deposit(amount);
        FileManager.saveAccounts(this);
        System.out.println("Transfer completed successfully!");
    }

    public synchronized void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount account : accounts) {
            account.displayAccountDetails();
        }
    }

    public synchronized ArrayList<BankAccount> getAccounts() {
        return new ArrayList<>(accounts);
    }
}
