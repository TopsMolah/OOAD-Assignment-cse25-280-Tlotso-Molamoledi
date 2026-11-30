import java.time.LocalDateTime;

public class Transaction{
    private static int counter = 0;
    private final String transactionId;
    private final String type;
    private final double amount;
    private final LocalDateTime date;

    public Transaction(String type, double amount) {
        this.transactionId = "TXN" + (++counter);
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public Transaction(String id, String type, double amount, LocalDateTime date) {
        this.transactionId = id;
        this.type = type;
        this.amount = amount;
        this.date = date;
        int n = Integer.parseInt(id.substring(3));
        if (n > counter) counter = n;
    }



    public String getTransactionId() {return transactionId; }
    public String getType() {return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
    @Override public String toString() {
        return transactionId + " | " + type + " | BWP" + String.format("%.2f", amount) + " | " + date;
    }
}