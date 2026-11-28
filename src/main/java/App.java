
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override 
    public void start(Stage stage) throws Exception {
        IndividualCustomer c = new IndividualCustomer("C001", "Tlotso","Molamoledi", "Parakarungu", "767474790");
        c.setPassword("pass123");
        c.openAccount("savings",1000);
        c.openAccount("investment", 500);
        new CustomerDAO().save(c);

        Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/login.fxml")), 600, 800);
        stage.setScene(scene);
        stage.setTitle("Tops Bank");
        stage.show();
    }
    public static void main (String[] args) { launch (args);}
    
}
