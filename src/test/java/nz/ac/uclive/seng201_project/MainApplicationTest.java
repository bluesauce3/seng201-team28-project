package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

class MainApplicationTest extends ApplicationTest {

    private MainApplication app;

    @Override
    public void start(Stage stage) throws Exception {

        app = new MainApplication();
        app.start(stage);
    }

    @Test
    void shouldOpenNewStage() {
        assertEquals("Underwater Wonders", SceneManager.stage.getTitle());
        assertTrue(SceneManager.stage.isFullScreen());
        assertEquals(KeyCombination.NO_MATCH, SceneManager.stage.getFullScreenExitKeyCombination());
        assertEquals("", SceneManager.stage.getFullScreenExitHint());
        assertEquals(640, SceneManager.stage.getMinWidth());
        assertEquals(360 + 32, SceneManager.stage.getMinHeight());
        assertNotNull(SceneManager.stage.getScene());
    }

}