class Bank_2
{
    private long accountNumber;
    private String accountHolderName;
    private double balance;

    // Setter methods
    void setAccountNumber(long accountNumber)
    {
        this.accountNumber = accountNumber;
    }

    void setAccountHolderName(String accountHolderName)
    {
        this.accountHolderName = accountHolderName;
    }

    void setBalance(double balance)
    {
        if(balance >= 0)
        {
            this.balance = balance;
        }
        else
        {
            System.out.println("Invalid balance!");
        }
    }

    // Getter methods
    long getAccountNumber()
    {
        return accountNumber;
    }

    String getAccountHolderName()
    {
        return accountHolderName;
    }

    double getBalance()
    {
        return balance;
    }

    void displayDetails()
    {
        System.out.println("Account Number : " + getAccountNumber());
        System.out.println("Account Holder : " + getAccountHolderName());
        System.out.println("Balance        : Rs. " + getBalance());
    }
}
