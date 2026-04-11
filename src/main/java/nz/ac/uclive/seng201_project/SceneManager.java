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

    public static void setMainContainer(BorderPane mainContainer) {
        SceneManager.mainContainer = mainContainer;
    }

    /**
     * Switch new by loading new scene, replaces old scene
     * @param fxmlPath scene to load from .fxml file
     */
    public static void switchView(String fxmlPath) {
        try {
            Parent view = FXMLLoader.load(SceneManager.class.getResource(fxmlPath));
            mainContainer.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
