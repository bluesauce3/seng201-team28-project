package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import nz.ac.uclive.seng201_project.SceneManager;

import java.io.IOException;

public class MainController {
    /**
     * Parent container all game scenes will be in
     */
    public BorderPane mainContainer;

    /**
     * Initialize mainContainer in SceneManager and open title screen
     */
    @FXML
    public void initialize() {
        SceneManager.setMainContainer(mainContainer);
        switchScene("title.fxml");
    }

    /**
     * Open new scene into mainContainer from fxml file, replacing old scene
     * @param scenePath scene file with .fxml extension
     */
    @FXML
    public void switchScene(String scenePath) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(scenePath));
            Parent subView = loader.load();

            mainContainer.setCenter(subView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
