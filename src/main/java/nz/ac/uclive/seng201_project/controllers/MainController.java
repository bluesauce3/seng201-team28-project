package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import nz.ac.uclive.seng201_project.SceneManager;

public class MainController {
    /**
     * Parent container all game scenes will be in
     */
    @FXML
    private StackPane mainContainer;
    /**
     * Initialize mainContainer in SceneManager and open title screen
     */
    @FXML
    public void initialize() {
        SceneManager.setMainContainer(mainContainer);
        SceneManager.switchView("startingAdventurer.fxml");
    }
}
