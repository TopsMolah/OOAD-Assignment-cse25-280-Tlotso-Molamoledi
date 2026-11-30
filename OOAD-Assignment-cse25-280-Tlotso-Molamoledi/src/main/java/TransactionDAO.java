import java.sql.*;
import java.util.*;

public class TransactionDAO{

    public void save(String accountNumber, Transaction t){
        String sql = "INSERT INTO transactions"
        + "(transaction_id, account_number, txn_type, amount, txn_date)"
        +"VALUES (?,?,?,?,?)";
        try (Connection c = DatabaseManager.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getTransactionId());
            ps.setString(2, accountNumber);
            ps.setString(3, t.getType());
            ps.setDouble(4, t.getAmount());
            ps.setTimestamp(5, Timestamp.valueOf(t.getDate()));
            ps.executeUpdate();
} catch (SQLException e) {
    throw new RuntimeException("Could not save transaction", e);
  
    }
}
public List<Transaction> findByAccount(String accountNumber) {
    List<Transaction> list = new ArrayList<>();
    String sql = "SELECT FROM transactions WHERE account_number = ? "
               + "ODER BY txn_date, transaction_id";
    try (Connection c = DatabaseManager.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)) {
    ps.setString(1, accountNumber);
    ResultSet rs = ps.executeQuery();
    while(rs.next()) {
        list.add(new Transaction(
            rs.getString("transaction_id"),
            rs.getString("txn_type"),
            rs.getDouble("amount"),
            rs.getTimestamp("txn_date").toLocalDateTime()));
    }       
}catch (SQLException e) {
    throw new RuntimeException("Could not save transaction", e);
}
return list;
}
public void delete(String transactionId) {
      try (Connection c = DatabaseManager.getConnection(); 
           PreparedStatement ps = c.prepareStatement(
                "DELETE FROM transaction WHERE transaction_id = ?")) {
            ps.setString(1, transactionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete transaction", e);
        }
    }
}