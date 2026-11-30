import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override 
    public void start(Stage stage) throws Exception{
      DatabaseManager.init();
      SampleData.load();

        Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/login.fxml")), 600, 800);
        stage.setScene(scene);
        stage.setTitle("Tops Bank");
        stage.show();
    }
    public static void main (String[] args) { launch (args); }
    
  }
