import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class TransactionHandler {
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void addTransaction(String type, double amount, String date, int accountNumber) {
        Transaction t1 = new Transaction(type, amount, date, accountNumber);
        transactions.add(t1);
    }

    public void displayTransactionHistory(int accountNumber) {

        boolean found = false;

        for (int i = 0; i < transactions.size(); i++) {

            if (transactions.get(i).getAccountNumber() == accountNumber) {

                System.out.println("Type: " + transactions.get(i).getType());
                System.out.println("Amount: " + transactions.get(i).getAmount());
                System.out.println("Date: " + transactions.get(i).getDate());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found!");
        }
    }

    public void saveTransactions() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transactions.txt", false))) {
            for (int i = 0; i < transactions.size(); i++) {
                writer.write(transactions.get(i).getType() + ",");
                writer.write(transactions.get(i).getAmount() + ",");
                writer.write(transactions.get(i).getDate() + ",");
            }
            System.out.println("Transaction history saved successfully");

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error saving transaction:" + e.getMessage());
        }

    }

    public void loadTransactions() {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("transactions.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", 4);

                int accountNumber = Integer.parseInt(data[0]);
                String type = data[1];
                double amount = Double.parseDouble(data[2]);
                String date = data[3];

                Transaction transaction = new Transaction(type, amount, date, accountNumber);

                transactions.add(transaction);
            }

            System.out.println("Transaction history loaded successfully!");

        } catch (FileNotFoundException e) {

            System.out.println("No previous transaction history found!");

        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }
}
