

public class PremiumWallet extends Wallet {
    public PremiumWallet(String userId, double balance) {
        super(userId, balance);
    }

    @Override
    public void walletTypeInfo() {
        System.out.println("Premium Wallet: 5% cashback on every transaction!");
    }
}
