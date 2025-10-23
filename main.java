import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Map<String, Wallet> wallets = new HashMap<>();

        while (true) {
            System.out.println("\n=== DIGITAL WALLET SYSTEM ===");
            System.out.println("1. Create Wallet");
            System.out.println("2. Deposit Money");
            System.out.println("3. Make Payment");
            System.out.println("4. View Transactions");
            System.out.println("5. Save Wallet");
            System.out.println("6. Load Wallet");
            System.out.println("7. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter userId: ");
                    String uid = sc.next();
                    System.out.print("Wallet type (basic/premium): ");
                    String type = sc.next();
                    System.out.print("Initial balance: ");
                    double bal = sc.nextDouble();
                    Wallet w = WalletFactory.createWallet(type, uid, bal);
                    wallets.put(uid, w);
                    System.out.println("Wallet created!");
                    w.walletTypeInfo();
                    break;

                case 2:
                    System.out.print("Enter userId: ");
                    uid = sc.next();
                    w = wallets.get(uid);
                    if (w == null) { System.out.println("Wallet not found."); break; }
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    w.balance += dep;
                    w.addTransaction(new Transaction("deposit", dep, "CASH", "success"));
                    System.out.println("Deposit successful. Balance: " + w.getBalance());
                    break;

                case 3:
                    System.out.print("Enter userId: ");
                    uid = sc.next();
                    w = wallets.get(uid);
                    if (w == null) { System.out.println("Wallet not found."); break; }
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    System.out.print("Payment mode (upi/card/wallet): ");
                    String mode = sc.next();

                    PaymentStrategy ps;
                    if (mode.equalsIgnoreCase("upi")) ps = new UPIPayment();
                    else if (mode.equalsIgnoreCase("card")) ps = new CardPayment();
                    else ps = new WalletBalancePayment();

                    Thread t = new PaymentThread(w, ps, amt);
                    t.start();
                    t.join();
                    break;

                case 4:
                    System.out.print("Enter userId: ");
                    uid = sc.next();
                    w = wallets.get(uid);
                    if (w != null)
                        w.getTransactions().forEach(System.out::println);
                    else
                        System.out.println("Wallet not found.");
                    break;

                case 5:
                    System.out.print("Enter userId: ");
                    uid = sc.next();
                    if (wallets.containsKey(uid))
                        FileManager.saveWallet(wallets.get(uid));
                    else
                        System.out.println("Wallet not found.");
                    break;

                case 6:
                    System.out.print("Enter userId: ");
                    uid = sc.next();
                    Wallet loaded = FileManager.loadWallet(uid);
                    if (loaded != null) wallets.put(uid, loaded);
                    break;

                case 7:
                    System.out.println("Thank you for using Digital Wallet!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
