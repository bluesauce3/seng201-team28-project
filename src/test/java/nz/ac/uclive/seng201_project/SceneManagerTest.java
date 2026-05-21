package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import nz.ac.uclive.seng201_project.controllers.MainController;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SceneManagerTest extends ApplicationTest {

    private StackPane testContainer;

    @Override
    public void start(Stage stage) {
        testContainer = new StackPane();

        SceneManager.stage = stage;
        SceneManager.setMainContainer(testContainer);

        stage.setScene(new Scene(testContainer, 800, 600));
        stage.show();
    }

    @Test
    void shouldOpenScene() throws IOException {

        interact(() -> {
            SceneManager.switchView("title.fxml");
        });
        assertFalse(testContainer.getChildren().isEmpty());
        assertTrue(lookup("#titleText").tryQuery().isPresent());
    }
    @Test
    void shouldOpenSceneAfterRemovingCurrent() throws IOException {

        interact(() -> {
            SceneManager.switchView("title.fxml");
            SceneManager.switchView("nameSelection.fxml");
        });
        assertFalse(testContainer.getChildren().isEmpty());
        assertFalse(lookup("#titleText").tryQuery().isPresent());
        assertTrue(lookup("#selectButton").tryQuery().isPresent());
    }
    @Test
    void shouldOpenOverlay() throws IOException {
        interact(() -> {
            SceneManager.switchView("title.fxml");
            SceneManager.showOverlay("nameSelection.fxml");
        });
        assertFalse(testContainer.getChildren().isEmpty());
        assertEquals(2, testContainer.getChildren().size());
    }
    @Test
    void shouldCloseAllOverlays() throws IOException {
        interact(() -> {
            SceneManager.switchView("title.fxml");
            SceneManager.showOverlay("nameSelection.fxml");
            SceneManager.showOverlay("diffSelection.fxml");
            SceneManager.hideAllOverlays();
        });
        assertFalse(testContainer.getChildren().isEmpty());
        assertEquals(1, testContainer.getChildren().size());
    }

}