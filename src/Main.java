import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;
        AccountDAO accountDAO = new AccountDAO();

        while (choice != 7) {

            System.out.println("\n================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Check Balance");
            System.out.println("7. Exit");
            System.out.println("================================");

            System.out.print("Select an option (1-7): ");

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

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    if (accountNumber <= 0 || balance < 0) {
                        System.out.println("Invalid account number or balance!");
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
                        System.out.println("Enter valid account number and amount!");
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
                        System.out.println("Enter valid account number and amount!");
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
                    System.out.println("Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("Invalid choice! Select between 1 and 7.");
                    break;
            }
        }

        sc.close();
    }
}