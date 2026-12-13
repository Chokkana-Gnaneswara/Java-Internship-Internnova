class Bank_2_Main
{
    public static void main(String[] args)
    {
        Bank_2 b1 = new Bank_2();

        b1.setAccountNumber(1001001);
        b1.setAccountHolderName("Gnaneswara");
        b1.setBalance(25000);

    
        System.out.println("===== BANKING SYSTEM =====");
        System.out.println();

      
        System.out.println("\n----- Account Details -----");
        b1.displayDetails();

        System.out.println("\n----- Deposit Details -----");
      
        System.out.println("\n----- Final Account Details -----");
        b1.displayDetails();
    }
}