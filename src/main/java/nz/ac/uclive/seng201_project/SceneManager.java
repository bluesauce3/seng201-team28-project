package nz.ac.uclive.seng201_project;

import javafx.fxml.*;
import javafx.stage.*;
import javafx.scene.*;

import java.io.IOException;
import java.nio.file.*;

public class SceneManager {
    public static Stage stage;

    public static void switchScene(String scenePath) {
        String prefix = "src/main/resources/nz/ac/uclive/seng201_project/";
        try {
            stage.setScene(new Scene(FXMLLoader.load(
                    Paths.get(prefix + scenePath).toUri().toURL()
            )));
            stage.setFullScreen(true);
            stage.setFullScreenExitHint("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
