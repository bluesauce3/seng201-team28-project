package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.SceneManager;

public class QuitConfirmController {
    @FXML
    public void quit() {
        SceneManager.stage.close();
    }
    @FXML
    public void removeQuitConfirm() {
        SceneManager.hideAllOverlays();
    }
}
