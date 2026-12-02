import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;

public class OpenAccountController {
    @FXML private ComboBox<String> typeCombo;
    @FXML private TextField depositField, employerNameField, employerAddressField;
    @FXML private Label messageLabel;

    @FXML
    private void initialize() {
        typeCombo.getItems().addAll("Savings", "Investment", "Cheque");
        typeCombo.setPromptText("Choose account type");
        showEmployerFields(false);
    }

    @FXML
    private void onTypeChanged() {
        showEmployerFields("Cheque".equals(typeCombo.getValue()));
    }

    private void showEmployerFields(boolean show) {
        employerNameField.setVisible(show);
        employerNameField.setManaged(show);
        employerAddressField.setVisible(show);
        employerAddressField.setManaged(show);
    }

    @FXML
    private void onOpen() {
        String type = typeCombo.getValue();
        if (type == null) {
            messageLabel.setText("Choose an account type");
            return;
        }
        try {
            double deposit = depositField.getText().isBlank()
                    ? 0 : Double.parseDouble(depositField.getText().trim());
            Customer c = Session.getCustomer();
            if ("Cheque".equals(type)) {
                c.openAccount(type, deposit,
                        employerNameField.getText().trim(),
                        employerAddressField.getText().trim());
            } else {
                c.openAccount(type, deposit);
            }
            goBack();
        } catch (NumberFormatException e) {
            messageLabel.setText("Enter a valid deposit amount");
        } catch (IllegalStateException | IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void onCancel() { goBack(); }

    private void goBack() {
        try {
           javafx.scene.Scene scene = typeCombo.getScene();
            scene.setRoot(FXMLLoader.load(getClass().getResource("/account.fxml")));
            javafx.stage.Stage stage=(javafx.stage.Stage)scene.getWindow();
            stage.setWidth(900);
            stage.setHeight(560);
            stage.centerOnScreen();

        } catch (Exception e) {
            e.getStackTrace();
            messageLabel.setText("Could not return to the account screen");
        }
    }
}