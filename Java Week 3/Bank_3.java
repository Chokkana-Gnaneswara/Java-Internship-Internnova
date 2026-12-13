class SavingsAccount extends Bank_Account_2
{
    BankAccount account;

    SavingsAccount(BankAccount account)
    {
        this.account = account;
    }

    // Implementing abstract method
    @Override
    void deposit(double amount)
    {
        if(amount > 0)
        {
        }
        else
        {
            System.out.println("Please enter a valid deposit amount.");
        }
    }
}