import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private static int counter = 1000;
    private int id;
    private String type;
    private double amount;
    private String status;
    private String mode;
    private LocalDateTime date;

    public Transaction(String type, double amount, String mode, String status) {
        this.id = counter++;
        this.type = type;
        this.amount = amount;
        this.mode = mode;
        this.status = status;
        this.date = LocalDateTime.now();
    }

    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getMode() { return mode; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        return String.format("Txn[%d] %s | %.2f | %s | %s | %s", id, type, amount, mode, status, date);
    }
}
