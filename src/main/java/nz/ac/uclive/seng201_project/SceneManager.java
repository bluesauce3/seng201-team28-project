package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class SceneManager {

    public static Stage stage;
    private static StackPane mainContainer;
    private static final String path = "/nz/ac/uclive/seng201_project/";

    public static void setMainContainer(StackPane mainContainer) {
        SceneManager.mainContainer = mainContainer;
    }

    /**
     * Switch the base view layer (index 0). Closes any open overlay first.
     */
    public static void switchView(String fxml) {
        hideAllOverlays();
        try {
            URL resource = SceneManager.class.getResource(path + fxml);
            FXMLLoader loader = new FXMLLoader(resource);
            Parent view = loader.load();
            if (mainContainer.getChildren().isEmpty()) {
                mainContainer.getChildren().add(view);
            } else {
                mainContainer.getChildren().set(0, view);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Add an overlay on top of the current scene
     */
    public static void showOverlay(String fxml) {
        showOverlay(fxml, true);
    }

    public static void showOverlay(String fxml, boolean maximumOneOverlay) {
        if (maximumOneOverlay) {
            hideAllOverlays();
        }
        try {
            URL resource = SceneManager.class.getResource(path + fxml);
            FXMLLoader loader = new FXMLLoader(resource);
            Parent overlay = loader.load();
            mainContainer.getChildren().add(overlay);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Remove the overlay layer, returning to the scene underneath.
     */
    public static void hideAllOverlays() {
        while (mainContainer.getChildren().size() > 1) {
            mainContainer.getChildren().remove(mainContainer.getChildren().size() - 1);
        }
    }

    public static void hideOverlay() {
        if (mainContainer.getChildren().size() > 1) {
            mainContainer.getChildren().remove(mainContainer.getChildren().size() - 1);
        }
    }
}
