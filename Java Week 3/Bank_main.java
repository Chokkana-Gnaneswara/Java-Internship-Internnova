public class Bank_main {
    public static void main(String[] args)
    {
        BankAccount b1 = new BankAccount("Gnaneswara", 1001001, 25000);
        BankAccount b2 = new BankAccount("Rahul", 1001002, 40000);
        BankAccount b3 = new BankAccount("Priya", 1001003, 55000);

        System.out.println("===== BANK ACCOUNT DETAILS =====");
        System.out.println();

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        System.out.println("Total Bank Accounts Created : " + BankAccount.totalAccounts);
    }
} 
    



