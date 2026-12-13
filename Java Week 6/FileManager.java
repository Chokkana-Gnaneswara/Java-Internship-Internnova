import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    private static final String FILE_NAME = "accounts.txt";

    public static synchronized void saveAccounts(BankService service) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount account : service.getAccounts()) {
                // Replace commas in names so each record remains readable.
                String safeName = account.getAccountHolderName().replace(",", " ");
                writer.write(account.getAccountNumber() + "," + safeName + "," + account.getBalance());
                writer.newLine();
            }
            System.out.println("Account data saved successfully!");
        } catch (IOException e) {
            System.out.println("File saving error: " + e.getMessage());
        }
    }

    public static void loadAccounts(BankService service) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No previous account data found. A new file will be created when data is saved.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] data = line.split(",", -1);
                    if (data.length != 3) {
                        System.out.println("Skipping invalid record: " + line);
                        continue;
                    }

                    int number = Integer.parseInt(data[0]);
                    String name = data[1];
                    double balance = Double.parseDouble(data[2]);
                    service.createAccount(number, name, balance);
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping invalid record: " + line);
                }
            }
            System.out.println("Account data loaded.");
        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }
}
