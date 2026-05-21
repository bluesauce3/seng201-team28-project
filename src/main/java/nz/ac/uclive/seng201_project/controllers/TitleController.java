package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.MainApplication;
import nz.ac.uclive.seng201_project.SceneManager;
import javafx.scene.image.*;
import javafx.scene.layout.*;

public class TitleController {
    @FXML
    public Button playButton;
    @FXML
    private ImageView backgroundImageView;
    @FXML
    private Text titleText;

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
