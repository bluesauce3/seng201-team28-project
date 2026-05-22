package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.GameManager.GameOverType;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the forfeit confirmation overlay.
 */
public class ForfeitConfirmController {
    /**
     * When confirmed, ends the game
     */
    @FXML
    public void confirmForfeit() {
        GameManager.setGameOver(
                GameOverType.FORFEIT,
                "Forfeit",
                "You chose to forfeit the run before finishing all expeditions."
        );
        SceneManager.switchView("gameOver.fxml");
    }

    /**
     * When cancelled, goes back to home screen
     */
    @FXML
    public void cancelForfeit() {
        SceneManager.hideAllOverlays();
    }
}