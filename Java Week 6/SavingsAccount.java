public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    @Override
    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
        System.out.println("Amount deposited successfully!");
    }

    @Override
    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance -= amount;
        System.out.println("Amount withdrawn successfully!");
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\\nAccount Number: " + getAccountNumber());
        System.out.println("Account Holder: " + getAccountHolderName());
        System.out.printf("Balance: Rs. %.2f%n", balance);
    }
}
