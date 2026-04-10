package nz.ac.uclive.seng201_project;

import javafx.fxml.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.*;
import javafx.scene.*;

import java.io.IOException;
import java.nio.file.*;
import javafx.fxml.*;

public class SceneManager {

    public static Stage stage;
    private static BorderPane mainContainer;
    private static final String PREFIX = "";

    public static void setMainContainer(BorderPane mainContainer) {
        SceneManager.mainContainer = mainContainer;
    }

    public static void switchView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(SceneManager.class.getResource(PREFIX + fxmlPath));
            mainContainer.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
