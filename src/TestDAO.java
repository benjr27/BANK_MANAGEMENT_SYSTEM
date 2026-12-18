public class TestDAO {

    public static void main(String[] args) {

        AccountDAO accountDAO = new AccountDAO();

        // Search account by account number
        // accountDAO.searchAccount(2);
        // accountDAO.searchAccount(1);
        // accountDAO.depositMoney(22, 10);
        // accountDAO.displayAllAccounts();
        // accountDAO.withdrawMoney(1, 199);
        // accountDAO.searchAccount(1);
        accountDAO.checkBalance(5);
    }
}