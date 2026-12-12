import java.util.ArrayList;

/**
 * Transaction
 */
public class Transaction {
    private String type;
    private double amount;
    private String date;
    private int accountNumber;

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public Transaction(String type, double amount, String date, int accountNumber) {
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.accountNumber = accountNumber;
    }

}
