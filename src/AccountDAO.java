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

    // Constructor: Load database configuration
    public AccountDAO() {
        try (FileInputStream input = new FileInputStream("db.properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to load database configuration", e);
        }
    }

    // Establish database connection
    private Connection getConnection() throws SQLException {

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }

    // 1. INSERT - Add new account
    public void addAccount(int accountNumber, String name, double balance) {

        String sql = "INSERT INTO accounts "
                + "(account_number, account_holder_name, balance) "
                + "VALUES (?, ?, ?)";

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

    // 2. SELECT - Display all accounts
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

    // 3. UPDATE - Update account balance
    public void updateBalance(int accountNumber, double newBalance) {

        String sql = "UPDATE accounts SET balance = ? "
                + "WHERE account_number = ?";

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

    // 4. DELETE - Delete account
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

    // 5. SELECT - Search account by account number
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
}