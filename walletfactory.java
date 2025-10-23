public class WalletFactory {
    public static Wallet createWallet(String type, String userId, double balance) {
        if (type.equalsIgnoreCase("basic")) return new BasicWallet(userId, balance);
        else if (type.equalsIgnoreCase("premium")) return new PremiumWallet(userId, balance);
        else throw new IllegalArgumentException("Invalid wallet type!");
    }
}
