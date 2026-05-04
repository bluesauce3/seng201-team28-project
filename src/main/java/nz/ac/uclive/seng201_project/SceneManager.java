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
        hideOverlay();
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
     * Push an overlay on top of the current base view. Safe to call mid-expedition.
     */
    public static void showOverlay(String fxml) {
        if (mainContainer.getChildren().size() > 1) {
            // replace existing overlay rather than stack multiple
            hideOverlay();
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
     * Remove the overlay layer, returning to the base view underneath.
     */
    public static void hideOverlay() {
        if (mainContainer.getChildren().size() > 1) {
            mainContainer.getChildren().remove(mainContainer.getChildren().size() - 1);
        }
    }

}
