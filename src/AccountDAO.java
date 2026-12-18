import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AccountDAO {

    private final Properties properties = new Properties();

    // Load database configuration
    public AccountDAO() {
        try (FileInputStream input = new FileInputStream("db.properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load database configuration", e);
        }
    }

    // Establish database connection
    private Connection getConnection() throws SQLException {

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }

    // Create account
    public void addAccount(int accountNumber, String name, double balance) {

        String sql = "INSERT INTO accounts (account_number, account_holder_name, balance) VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);
            ps.setString(2, name);
            ps.setDouble(3, balance);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account created successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding account: " + e.getMessage());
        }
    }

    // Display all accounts
    public void displayAllAccounts() {

        String sql = "SELECT * FROM accounts";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                int number = rs.getInt("account_number");
                String name = rs.getString("account_holder_name");
                double balance = rs.getDouble("balance");

                System.out.println("\n------------------------");
                System.out.println("Account Number: " + number);
                System.out.println("Account Holder: " + name);
                System.out.println("Balance: " + balance);
                System.out.println("------------------------");

                found = true;
            }

            if (!found) {
                System.out.println("No accounts found!");
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving accounts: " + e.getMessage());
        }
    }

    // Update account balance
    public void updateBalance(int accountNumber, double newBalance) {

        if (newBalance < 0) {
            System.out.println("Balance cannot be negative!");
            return;
        }

        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setDouble(1, newBalance);
            ps.setInt(2, accountNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating balance: " + e.getMessage());
        }
    }

    // Delete account
    public void deleteAccount(int accountNumber) {

        String sql = "DELETE FROM accounts WHERE account_number = ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account deleted successfully!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
        }
    }

    // Search account
    public void searchAccount(int accountNumber) {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int number = rs.getInt("account_number");
                    String name = rs.getString("account_holder_name");
                    double balance = rs.getDouble("balance");

                    System.out.println("\n------------------------");
                    System.out.println("Account Number: " + number);
                    System.out.println("Account Holder: " + name);
                    System.out.println("Balance: " + balance);
                    System.out.println("------------------------");

                } else {
                    System.out.println("Account not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching account: " + e.getMessage());
        }
    }

    // Deposit money
    public void depositMoney(int accountNumber, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Deposit successful!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error depositing amount: " + e.getMessage());
        }
    }

    // Withdraw money
    public void withdrawMoney(int accountNumber, double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance - ? "
                + "WHERE account_number = ? AND balance >= ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountNumber);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Withdrawal successful!");
            } else {

                String query = "SELECT balance FROM accounts WHERE account_number = ?";

                try (PreparedStatement ps1 = connection.prepareStatement(query)) {

                    ps1.setInt(1, accountNumber);

                    try (ResultSet rs = ps1.executeQuery()) {

                        if (rs.next()) {
                            System.out.println("Insufficient balance!");
                        } else {
                            System.out.println("Account not found!");
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error withdrawing amount: " + e.getMessage());
        }
    }

    // Check account balance
    public void checkBalance(int accountNumber) {

        String sql = "SELECT account_number, account_holder_name, balance "
                + "FROM accounts WHERE account_number = ?";

        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int number = rs.getInt("account_number");
                    String name = rs.getString("account_holder_name");
                    double balance = rs.getDouble("balance");

                    System.out.println("\n------------------------");
                    System.out.println("Account Number: " + number);
                    System.out.println("Account Holder: " + name);
                    System.out.println("Balance: " + balance);
                    System.out.println("------------------------");

                } else {
                    System.out.println("Account not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error checking balance: " + e.getMessage());
        }
    }
}