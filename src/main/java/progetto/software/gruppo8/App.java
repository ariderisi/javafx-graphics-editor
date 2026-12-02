package progetto.software.gruppo8;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("FXMLDocument.fxml")));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("FXMLDocument");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}