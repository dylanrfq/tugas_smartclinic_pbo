package smartclinic;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;

public class AppMain extends Application {
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("view/pasien.fxml"));
        stage.setScene(new Scene(root));
        stage.setTitle("Smart Clinic");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}