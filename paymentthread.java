public class PaymentThread extends Thread {
    private Wallet wallet;
    private PaymentStrategy strategy;
    private double amount;

    public PaymentThread(Wallet wallet, PaymentStrategy strategy, double amount) {
        this.wallet = wallet;
        this.strategy = strategy;
        this.amount = amount;
    }

    @Override
    public void run() {
        synchronized (wallet) {
            boolean success = strategy.pay(wallet, amount);
            String status = success ? "success" : "failed";
            wallet.addTransaction(new Transaction("payment", amount, strategy.getClass().getSimpleName(), status));
            System.out.println(Thread.currentThread().getName() + " -> " + status + " | New Balance: " + wallet.getBalance());
        }
    }
}
