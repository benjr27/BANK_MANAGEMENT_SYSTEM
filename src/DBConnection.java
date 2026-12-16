import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/bank_management";
        String username="root";
        String password="2003";
        try {
            Connection connection=DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully");
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Connection failed:"+e.getMessage());
        }
    }
}