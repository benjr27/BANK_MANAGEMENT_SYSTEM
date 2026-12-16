import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;
        AccountDAO accountDAO = new AccountDAO();

        while (choice != 4) {

            System.out.println("\n================================");
            System.out.println("       BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Exit");

            System.out.print("\nSelect an option: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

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

                    System.out.println("Thank you for using our banking system!");

                    break;

                default:

                    System.out.println("Invalid choice! Select between 1 and 4.");

                    break;
            }
        }

        sc.close();
    }
}