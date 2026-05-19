package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.GameManager.GameOverType;
import nz.ac.uclive.seng201_project.SceneManager;

public class ForfeitConfirmController {
    @FXML
    public void confirmForfeit() {
        GameManager.setGameOver(
                GameOverType.FORFEIT,
                "Forfeit",
                "You chose to forfeit the run before finishing all expeditions."
        );
        SceneManager.switchView("gameOver.fxml");
    }

    @FXML
    public void cancelForfeit() {
        SceneManager.hideAllOverlays();
    }
}