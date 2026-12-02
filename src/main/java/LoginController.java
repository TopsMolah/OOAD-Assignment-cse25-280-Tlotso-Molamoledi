import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    @FXML
    private void onLogin(){
        String id = usernameField.getText() == null? "" : usernameField.getText().trim();
        String pw = passwordField.getText() == null? "" : passwordField.getText();

        if (id.isEmpty() || pw.isEmpty()){
            messageLabel.setText("Enter correct username and password");
            return;
        }
        Customer c = new CustomerDAO().findById(id);
        if (c == null || !c.checkPassword(pw)){
            messageLabel.setText("Wrong username or password");
            return;
        }
        Session.setCustomer(c);
        try {
            javafx.scene.Scene scene = usernameField.getScene();
            scene.setRoot(FXMLLoader.load(getClass().getResource("/account.fxml")));
            javafx.stage.Stage stage=(javafx.stage.Stage)scene.getWindow();
            stage.setWidth(900);
            stage.setHeight(560);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            messageLabel.setText("Could not open the account screen"+ e.getMessage());
        }

    }
    @FXML
    private void onForgotPassword(){
        messageLabel.setText("Call branch to get assistance on how to reset password");
    }
}