public class TestDAO {

    public static void main(String[] args) {

        AccountDAO accountDAO = new AccountDAO();

        // Search account by account number
        accountDAO.searchAccount(2);
        accountDAO.searchAccount(1);

    }
}