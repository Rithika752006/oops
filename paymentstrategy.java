public interface PaymentStrategy {
    boolean pay(Wallet wallet, double amount);
}
