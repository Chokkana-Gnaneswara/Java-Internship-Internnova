import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        FileManager.loadAccounts(service);

        int choice = 0;

        do {
            try {
                System.out.println("\\n===== BANK MANAGEMENT SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Deposit Money");
                System.out.println("4. Withdraw Money");
                System.out.println("5. Check Balance");
                System.out.println("6. Transfer Money");
                System.out.println("7. Save Accounts");
                System.out.println("8. Total Accounts");
                System.out.println("9. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1:
                        System.out.print("Enter Account Number: ");
                        int number = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = Double.parseDouble(sc.nextLine().trim());

                        service.createAccount(number, name, balance);
                        FileManager.saveAccounts(service);
                        break;

                    case 2:
                        service.displayAllAccounts();
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        number = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter Deposit Amount: ");
                        balance = Double.parseDouble(sc.nextLine().trim());
                        service.deposit(number, balance);
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        number = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter Withdrawal Amount: ");
                        balance = Double.parseDouble(sc.nextLine().trim());
                        service.withdraw(number, balance);
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        number = Integer.parseInt(sc.nextLine().trim());
                        BankAccount account = service.findAccount(number);
                        System.out.printf("Available Balance: Rs. %.2f%n", account.getBalance());
                        break;

                    case 6:
                        System.out.print("Enter Sender Account Number: ");
                        int from = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter Receiver Account Number: ");
                        int to = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter Transfer Amount: ");
                        balance = Double.parseDouble(sc.nextLine().trim());
                        service.transfer(from, to, balance);
                        break;

                    case 7:
                        FileManager.saveAccounts(service);
                        break;

                    case 8:
                        System.out.println("Total Accounts: " + BankAccount.getTotalAccounts());
                        break;

                    case 9:
                        BankTask task = new BankTask(service);
                        task.start();
                        task.join();
                        System.out.println("Thank you for using our bank!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please select 1 to 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Background task interrupted.");
                break;
            }
        } while (choice != 9);

        sc.close();
    }
}
