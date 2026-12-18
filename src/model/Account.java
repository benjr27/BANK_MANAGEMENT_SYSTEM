package model;

public class Account {

    // Instance variables
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor
    public Account(int accountNumber, String accountHolderName, double balance) {

        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Invalid account number!");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty!");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative!");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;

        System.out.println("Amount deposited successfully!");
        System.out.println("Available balance: " + balance);
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= amount;

        System.out.println("Amount withdrawn successfully!");
        System.out.println("Available balance: " + balance);
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("\n------------------------------");
        System.out.println("       ACCOUNT DETAILS");
        System.out.println("------------------------------");

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);

        System.out.println("------------------------------");
    }
}