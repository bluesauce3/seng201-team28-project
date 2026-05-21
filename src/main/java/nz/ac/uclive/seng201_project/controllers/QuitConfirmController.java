package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.SceneManager;

public class QuitConfirmController {
    /**
     * When confirmed quits the game
     */
    @FXML
    public void quit() {
        SceneManager.stage.close();
    }
    /**
     * Cancels exiting the game and closes the overlay
     */
    @FXML
    public void removeQuitConfirm() {
        SceneManager.hideAllOverlays();
    }
}
