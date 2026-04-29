package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import nz.ac.uclive.seng201_project.FishTypes;
import nz.ac.uclive.seng201_project.SceneManager;
import javafx.scene.image.*;
import javafx.scene.layout.*;

public class TitleController {
    @FXML
    private ImageView backgroundImageView;

    /**
     * Initialize backgroundImageView to fill screen
     */
    @FXML
    public void initialize() {
        backgroundImageView.fitWidthProperty().bind(((AnchorPane) backgroundImageView.getParent()).widthProperty());
        backgroundImageView.fitHeightProperty().bind(((AnchorPane) backgroundImageView.getParent()).heightProperty());
    }

    /**
     * On press of play button, start game by opening name selection screen
     */
    @FXML
    public void startGame() {
        SceneManager.switchView("nameSelection.fxml");
    }
}
