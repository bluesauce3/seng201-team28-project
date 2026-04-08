package nz.ac.uclive.seng201_project;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TitleController {
    @FXML
    public void startGame() {
        SceneManager.switchScene("start.fxml");
    }
}
