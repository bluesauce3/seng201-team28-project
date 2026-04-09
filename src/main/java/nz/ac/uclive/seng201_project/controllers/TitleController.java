package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.SceneManager;

public class TitleController {
    @FXML
    public void startGame() {
        SceneManager.switchScene("start.fxml");
    }
}
