public class BankAccount
{
    String accountHolderName;
    long accountNumber;
    double balance;
    static int totalAccounts = 0;
    BankAccount(String accountHolderName, long accountNumber, double balance)
    {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;

        totalAccounts++;
    }

    void displayDetails()
    {
        System.out.println("Account Holder : " + accountHolderName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : Rs. " + balance);
        System.out.println("--------------------------------");
    }
}

