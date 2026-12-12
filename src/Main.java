import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Account[] accounts = new Account[10];
        TransactionHandler transactionHandler = new TransactionHandler();
        transactionHandler.loadTransactions();

        int count = FileHandler.loadAccounts(accounts);
        int choice = 0;

        while (choice != 8) {

            System.out.println("\n================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Transaction History");
            System.out.println("8. Exit");

            System.out.print("\nSelect an option: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    if (count >= accounts.length) {
                        System.out.println("Account list is full!");
                        break;
                    }

                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();

                    if (findAccount(accounts, count, accountNumber) != null) {
                        System.out.println("Account number already exists!");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    try {
                        accounts[count] = new Account(accountNumber, name, balance);

                        FileHandler.saveAccount(accounts[count]);

                        count++;

                        System.out.println("Account created successfully!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;

                case 2:

                    if (count == 0) {
                        System.out.println("No accounts available!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            accounts[i].displayAccountDetails();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter account number: ");
                    int searchNumber = sc.nextInt();

                    Account searchAccount = findAccount(accounts, count, searchNumber);

                    if (searchAccount != null) {
                        searchAccount.displayAccountDetails();
                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter account number: ");
                    int depositNumber = sc.nextInt();

                    Account depositAccount = findAccount(accounts, count, depositNumber);

                    if (depositAccount != null) {

                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();

                        double oldBalance = depositAccount.getBalance();

                        depositAccount.deposit(depositAmount);

                        if (depositAccount.getBalance() > oldBalance) {

                            String date = LocalDateTime.now().format(
                                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

                            transactionHandler.addTransaction(
                                    "Deposit", depositAmount, date, depositNumber);
                            transactionHandler.saveTransactions();
                            FileHandler.updateAccounts(accounts, count);
                        }

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter account number: ");
                    int withdrawNumber = sc.nextInt();

                    Account withdrawAccount = findAccount(accounts, count, withdrawNumber);

                    if (withdrawAccount != null) {

                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();

                        double oldBalance = withdrawAccount.getBalance();

                        withdrawAccount.withdraw(withdrawAmount);

                        if (withdrawAccount.getBalance() < oldBalance) {

                            String date = LocalDateTime.now().format(
                                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

                            transactionHandler.addTransaction(
                                    "Withdraw", withdrawAmount, date, withdrawNumber);
                            transactionHandler.saveTransactions();
                            FileHandler.updateAccounts(accounts, count);
                        }

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 6:

                    System.out.print("Enter account number: ");
                    int balanceNumber = sc.nextInt();

                    Account balanceAccount = findAccount(accounts, count, balanceNumber);

                    if (balanceAccount != null) {

                        System.out.println("Account Holder: "
                                + balanceAccount.getAccountHolderName());

                        System.out.println("Available Balance: "
                                + balanceAccount.getBalance());

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 7:

                    System.out.print("Enter account number: ");
                    int historyAccountNumber = sc.nextInt();

                    if (findAccount(accounts, count, historyAccountNumber) != null) {
                        transactionHandler.displayTransactionHistory(historyAccountNumber);
                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 8:

                    System.out.println("Thank you for using our banking system!");

                    break;

                default:

                    System.out.println("Invalid choice! Select between 1 and 8.");

                    break;
            }

            if (choice != 8) {

                try {
                    Thread.sleep(2000);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }

        sc.close();
    }

    public static Account findAccount(
            Account[] accounts, int count, int accountNumber) {

        for (int i = 0; i < count; i++) {

            if (accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }

        return null;
    }
}