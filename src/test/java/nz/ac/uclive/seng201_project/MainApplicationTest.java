package nz.ac.uclive.seng201_project;

import javafx.application.Application;
import javafx.scene.input.KeyCombination;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class MainApplicationTest {

    @Test
    void shouldOpenNewStage() {
        Application.launch(MainApplication.class);
        assertEquals("Underwater Wonders", SceneManager.stage.getTitle());
        assertTrue(SceneManager.stage.isFullScreen());
        assertEquals(KeyCombination.NO_MATCH, SceneManager.stage.getFullScreenExitKeyCombination());
        assertEquals("", SceneManager.stage.getFullScreenExitHint());
        assertEquals(640, SceneManager.stage.getMinWidth());
        assertEquals(360 + 32, SceneManager.stage.getMinHeight());
        assertNotNull(SceneManager.stage.getScene());
    }

}