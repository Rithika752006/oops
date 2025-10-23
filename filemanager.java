import java.io.*;

public class FileManager {
    public static void saveWallet(Wallet wallet) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(wallet.getUserId() + ".dat"))) {
            out.writeObject(wallet);
            System.out.println("Wallet saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving wallet: " + e.getMessage());
        }
    }

    public static Wallet loadWallet(String userId) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(userId + ".dat"))) {
            return (Wallet) in.readObject();
        } catch (Exception e) {
            System.out.println("Error loading wallet: " + e.getMessage());
            return null;
        }
    }
}
