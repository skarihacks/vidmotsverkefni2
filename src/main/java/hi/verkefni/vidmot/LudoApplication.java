package hi.verkefni.vidmot;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** JavaFX application entry point. */
public class LudoApplication extends Application {

    /** Opens the primary stage. */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ludo-view.fxml"));
        Scene scene = new Scene(loader.load(), 820, 860);
        scene.getStylesheets().add(getClass().getResource("ludo.css").toExternalForm());

        stage.setTitle("Simple Ludo");
        stage.setScene(scene);
        stage.setMinWidth(760);
        stage.setMinHeight(820);
        stage.show();
    }

    /** Starts JavaFX runtime. */
    public static void main(String[] args) {
        launch(args);
    }
}
