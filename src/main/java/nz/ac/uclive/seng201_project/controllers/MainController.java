package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import nz.ac.uclive.seng201_project.SceneManager;

import java.io.IOException;

public class MainController {
    /**
     * Parent container all game scenes will be in
     */
    public StackPane mainContainer;

    /**
     * Initialize mainContainer in SceneManager and open title screen
     */
    @FXML
    public void initialize() {
        System.out.println("MainController initialized");
        SceneManager.setMainContainer(mainContainer);
        SceneManager.switchView("title.fxml");
    }

}
