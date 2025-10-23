public class WalletBalancePayment implements PaymentStrategy {
    public boolean pay(Wallet wallet, double amount) {
        if (wallet.getBalance() >= amount) {
            wallet.balance -= amount;
            return true;
        }
        return false;
    }
}