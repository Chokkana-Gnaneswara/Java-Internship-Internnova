public class BankTask extends Thread {
    private final BankService service;

    public BankTask(BankService service) {
        this.service = service;
    }

    @Override
    public void run() {
        System.out.println("\\nBackground task started: " + Thread.currentThread().getName());
        FileManager.saveAccounts(service);
        System.out.println("Background task completed!");
    }
}
