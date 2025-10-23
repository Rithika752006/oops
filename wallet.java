import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Wallet implements Serializable {
    private static int counter = 1;
    private int walletId;
    private String userId;
    protected double balance;
    private List<Transaction> transactions;

    public Wallet(String userId, double balance) {
        this.walletId = counter++;
        this.userId = userId;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public double getBalance() { return balance; }
    public void addTransaction(Transaction t) { transactions.add(t); }
    public List<Transaction> getTransactions() { return transactions; }

    public abstract void walletTypeInfo();
}
