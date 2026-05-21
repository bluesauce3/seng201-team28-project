package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import nz.ac.uclive.seng201_project.SceneManager;

import java.awt.*;

public class MainController {
    private static final double BASE_WIDTH = 1920.0;
    private static final double BASE_HEIGHT = 1080.0;

    private static MediaPlayer mediaPlayer;

    @FXML
    private StackPane viewport;

    @FXML
    private StackPane scaledRoot;

    /**
     * Parent container all game scenes will be in
     */
    @FXML
    private StackPane mainContainer;
    /**
     * Initialize viewport, scale, and mainContainer in SceneManager, initializes music and sfx, and opens title screen
     */
    @FXML
    public void initialize() {
        mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/sounds/background.mp3").toExternalForm()));
        mediaPlayer.play();
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);

        setupScaleHandling();
        SceneManager.setMainContainer(mainContainer);
        SceneManager.switchView("startingAdventurer.fxml");

    }

    private void setupScaleHandling() {
        scaledRoot.setMinSize(BASE_WIDTH, BASE_HEIGHT);
        scaledRoot.setMaxSize(BASE_WIDTH, BASE_HEIGHT);

        viewport.widthProperty().addListener((obs, oldWidth, newWidth) -> applyScale());
        viewport.heightProperty().addListener((obs, oldHeight, newHeight) -> applyScale());
        applyScale();
    }

    private void applyScale() {
        if (viewport.getWidth() <= 0 || viewport.getHeight() <= 0) {
            return;
        }

        double scale = Math.min(viewport.getWidth() / BASE_WIDTH, viewport.getHeight() / BASE_HEIGHT);
        scaledRoot.setScaleX(scale);
        scaledRoot.setScaleY(scale);
    }
}