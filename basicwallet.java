public class BasicWallet extends Wallet {
    public BasicWallet(String userId, double balance) {
        super(userId, balance);
    }

    @Override
    public void walletTypeInfo() {
        System.out.println("Basic Wallet: No cashback benefits.");
    }
}