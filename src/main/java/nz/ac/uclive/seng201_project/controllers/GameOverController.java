package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the game over screen.
 */
public class GameOverController {
    @FXML private Label titleLabel;
    @FXML private Label messageLabel;
    @FXML private Label expeditionSummaryLabel;
    @FXML private Label goldSummaryLabel;

    /**
     * Set text on screen
     */
    @FXML
    public void initialize() {
        titleLabel.setText(GameManager.getGameOverTitle());
        messageLabel.setText(GameManager.getGameOverMessage());
        expeditionSummaryLabel.setText("Expeditions: " + GameManager.getCompletedExpeditionProgressText());
        goldSummaryLabel.setText("Final Gold: " + GameManager.getCurrency());
    }

    /**
     * Resets the game and goes to name selection screen
     */
    @FXML
    public void onPlayAgain() {
        GameManager.resetGameSession();
        SceneManager.switchView("nameSelection.fxml");
    }

    /**
     * Exits the game
     */
    @FXML
    public void onExit() {
        SceneManager.stage.close();
    }
}