package nz.ac.uclive.seng201_project;

import javafx.fxml.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.*;
import javafx.scene.*;

import java.io.IOException;
import java.net.URL;
import java.nio.file.*;
import javafx.fxml.*;

public class SceneManager {

    public static Stage stage;
    private static StackPane mainContainer;
    private static final String path = "/nz/ac/uclive/seng201_project/";

    public static void setMainContainer(StackPane mainContainer) {
        SceneManager.mainContainer = mainContainer;
    }

    /**
     * Switch new by loading new scene, replaces old scene
     * @param fxmlPath scene to load from .fxml file
     */
    public static void switchView(String fxml) {
        try {
            URL resource = SceneManager.class.getResource(path + fxml);
            FXMLLoader loader = new FXMLLoader(resource);
            Parent view = loader.load();
            mainContainer.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
