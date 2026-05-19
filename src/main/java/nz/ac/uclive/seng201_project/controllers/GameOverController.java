package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class GameOverController {
    @FXML private Label titleLabel;
    @FXML private Label messageLabel;
    @FXML private Label expeditionSummaryLabel;
    @FXML private Label goldSummaryLabel;

    @FXML
    public void initialize() {
        titleLabel.setText(GameManager.getGameOverTitle());
        messageLabel.setText(GameManager.getGameOverMessage());
        expeditionSummaryLabel.setText("Expeditions: " + GameManager.getCompletedExpeditionProgressText());
        goldSummaryLabel.setText("Final Gold: " + GameManager.getCurrency());
    }

    @FXML
    public void onPlayAgain() {
        GameManager.resetGameSession();
        SceneManager.switchView("nameSelection.fxml");
    }

    @FXML
    public void onBackToTitle() {
        GameManager.resetGameSession();
        SceneManager.switchView("title.fxml");
    }
}