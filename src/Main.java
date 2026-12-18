import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;
        AccountDAO accountDAO = new AccountDAO();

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
            System.out.println("7. Delete Account");
            System.out.println("8. Exit");
            System.out.println("================================");

            System.out.print("Select an option (1-8): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine().trim();

                    if (accountNumber <= 0 || name.isEmpty()) {
                        System.out.println("Invalid account number or name!");
                        break;
                    }

                    System.out.print("Enter initial balance: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid balance!");
                        sc.nextLine();
                        break;
                    }

                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Balance cannot be negative!");
                        break;
                    }

                    accountDAO.addAccount(accountNumber, name, balance);
                    break;

                case 2:
                    accountDAO.displayAllAccounts();
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    int searchNumber = sc.nextInt();

                    accountDAO.searchAccount(searchNumber);
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    int depositNumber = sc.nextInt();

                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();

                    if (depositNumber <= 0 || depositAmount <= 0) {
                        System.out.println("Enter a valid account number and amount!");
                        break;
                    }

                    accountDAO.depositMoney(depositNumber, depositAmount);
                    break;

                case 5:
                    System.out.print("Enter account number: ");
                    int withdrawNumber = sc.nextInt();

                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();

                    if (withdrawNumber <= 0 || withdrawAmount <= 0) {
                        System.out.println("Enter a valid account number and amount!");
                        break;
                    }

                    accountDAO.withdrawMoney(withdrawNumber, withdrawAmount);
                    break;

                case 6:
                    System.out.print("Enter account number: ");
                    int balanceNumber = sc.nextInt();

                    accountDAO.checkBalance(balanceNumber);
                    break;

                case 7:
                    System.out.print("Enter account number to delete: ");
                    int deleteNumber = sc.nextInt();

                    if (deleteNumber <= 0) {
                        System.out.println("Invalid account number!");
                        break;
                    }

                    System.out.print("Are you sure you want to delete this account? (1 = Yes, 2 = No): ");
                    int confirmation = sc.nextInt();

                    if (confirmation == 1) {
                        accountDAO.deleteAccount(deleteNumber);
                    } else {
                        System.out.println("Account deletion cancelled.");
                    }
                    break;

                case 8:
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid choice! Select between 1 and 8.");
                    break;
            }
        }

        sc.close();
    }
}