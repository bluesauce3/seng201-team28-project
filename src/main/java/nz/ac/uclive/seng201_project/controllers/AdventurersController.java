package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.SceneManager;

public class AdventurersController {
    @FXML
    public void onClose() {
        SceneManager.hideOverlay();
    }
}
