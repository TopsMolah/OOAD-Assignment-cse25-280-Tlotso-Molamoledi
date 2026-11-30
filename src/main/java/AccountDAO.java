import java.sql.*;
import java.util.*;

public class AccountDAO {
    public void save(String customerId, Account a) {
        String sql = "INSERT INTO accounts (account_number, customer_id, account_type, "
                   + "balance, employer_name, employer_address) VALUES (?,?,?,?,?,?)";
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getAccountNumber());
            ps.setString(2, customerId);
            ps.setString(3, a.getAccountType());
            ps.setDouble(4, a.getBalance());
            if (a instanceof ChequeAccount ch) {
                ps.setString(5, ch.getEmployerName());
                ps.setString(6, ch.getEmployerAddress());
            } else {
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.VARCHAR);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save account", e);
        }
    }

    public List<Account> findByCustomer(String CustomerId) {
        List<Account> list = new ArrayList<>();
        String sql = " SELECT * FROM accounts WHERE customer_id = ? ORDER BY account_number";
        try (Connection c = DatabaseManager.getConnection();
    PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, CustomerId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Account a = switch (rs.getString("account_type")) {
                case "Savings" -> new SavingsAccount();
                case "Investment" -> new InvestmentAccount();
                case "Cheque" -> new ChequeAccount(
                    rs.getString("employer_name"), rs.getString("employer_address"));
                default -> throw new IllegalStateException("Unknown account type");    
            };
            a.restore(rs.getString("account_number"), rs.getDouble("balance"));
            list.add(a);
        }
    } catch (SQLException e) {
        throw new RuntimeException("Could not read accounts", e);
    } 
    return list;
    }
    public void updateBalance(Account a) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (Connection c = DatabaseManager.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)){
            ps.setDouble(1, a.getBalance());
            ps.setString(2, a.getAccountNumber());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not update account, e");
        }
    }
    public void delete(String accountNumber) {
       try (Connection c = DatabaseManager.getConnection()) {
            try (PreparedStatement t = c.prepareStatement(
                "DELETE FROM transactions WHERE account_number = ?")) {
                    t.setString(1, accountNumber);
                    t.executeUpdate();
                }
        
        try (PreparedStatement ps = c.prepareStatement(
                "DELETE FROM accounts WHERE account_number = ?")) {
                    ps.setString(1, accountNumber);
                    ps.executeUpdate();
    }
} catch (SQLException e){
    throw new RuntimeException("Could not delete account", e);
    }
  }
}