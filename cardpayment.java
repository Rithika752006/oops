public class CardPayment implements PaymentStrategy {
    public boolean pay(Wallet wallet, double amount) {
        wallet.balance -= amount; // assume external card handles it
        return true;
    }
}