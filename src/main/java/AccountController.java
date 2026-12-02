import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class AccountController {
    @FXML private Label welcomeLabel, messageLabel;
    @FXML private TextField amountField;
    @FXML private TableView<Account> accountsTable;
    @FXML private TableColumn<Account, String> typeColumn, numberColumn, balanceColumn;
    @FXML private TableView<Transaction> transactionsTable;
    @FXML private TableColumn<Transaction, String> descColumn, amtColumn;

    private Customer customer;

    @FXML
    private void initialize() {
        customer = Session.getCustomer();
        welcomeLabel.setText("Welcome, " + customer.getDisplayName());

        typeColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getAccountType()));
        numberColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getAccountNumber()));
        balanceColumn.setCellValueFactory(c ->
                new SimpleStringProperty(String.format("%.2f", c.getValue().getBalance())));
        descColumn.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getType()));
        amtColumn.setCellValueFactory(c ->
                new SimpleStringProperty(String.format("%.2f", c.getValue().getAmount())));

        accountsTable.getSelectionModel().selectedItemProperty()
                .addListener((obs, old, a) -> showHistory(a));
        refresh();
    }

    private void refresh() {
        int row = accountsTable.getSelectionModel().getSelectedIndex();
        accountsTable.setItems(FXCollections.observableArrayList(customer.getAccounts()));
        if (row >= 0) accountsTable.getSelectionModel().select(row);
        showHistory(accountsTable.getSelectionModel().getSelectedItem());
    }

    private void showHistory(Account a) {
        transactionsTable.setItems(a == null
                ? FXCollections.observableArrayList()
                : FXCollections.observableArrayList(a.getTransactions()));
    }

    private double readAmount() {
        return Double.parseDouble(amountField.getText().trim());
    }

    @FXML
    private void onDeposit() {
        Account a = accountsTable.getSelectionModel().getSelectedItem();
        if (a == null) { messageLabel.setText("Select an account first"); return; }
        try {
            a.deposit(readAmount());
            persist(a);
            messageLabel.setText("");
            amountField.clear();
            refresh();
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid amount");
        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onWithdraw() {
        Account a = accountsTable.getSelectionModel().getSelectedItem();
        if (a == null) { messageLabel.setText("Select an account first"); return; }
        if (!(a instanceof Withdrawable w)) {
            messageLabel.setText("This account does not allow withdrawals");
            return;
        }
        try {
            if (w.withdraw(readAmount())) {
                persist(a);
                messageLabel.setText("");
                amountField.clear();
                refresh();
            } else {
                messageLabel.setText("Invalid amount or insufficient funds");
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid amount");
        }
    }

    @FXML
    private void onOpenAccount() {
        switchTo("/open-account.fxml");
    }

    @FXML
    private void onLogout() {
        Session.clear();
        switchTo("/login.fxml");
    }

    private  void persist(Account a) {
        java.util.List<Transaction> ts = a.getTransactions();
        new TransactionDAO().save(a.getAccountNumber(),ts.get(ts.size()-1));
        new AccountDAO().updateBalance(a);
    }
    
    
    
    private void switchTo(String fxml) {
        try {
           javafx.scene.Scene scene = amountField.getScene();
           scene.setRoot(FXMLLoader.load(getClass().getResource(fxml)));
           scene.getWindow().sizeToScene();
        } catch (Exception e) {
            messageLabel.setText("Could not open screen");
        }
    }
}