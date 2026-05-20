package nz.ac.uclive.seng201_project.controllers;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.HomeScreenManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

public class HomeScreenController {
    @FXML
    private Label guildTitleLabel;
    @FXML
    private Label goldLabel;
    @FXML
    private Label expeditionProgressLabel;
    @FXML
    private Label noPartyErrorLabel;

    @FXML
    public void initialize() {
        if (GameManager.getDifficulty() == null) {
            //for testing, if skipping difficulty screen
            GameManager.setDifficulty(Difficulty.MEDIUM);
            GameManager.setNumExpeditions(5);
            GameManager.setCurrency(75);
        }
        refreshGoldLabel();
        String guildName = GameManager.getGuildName();
        if (guildName == null || guildName.isBlank()) {
            guildTitleLabel.setText("Adventure Guild");
            return;
        }
        guildTitleLabel.setText(guildName + " Guild Hall");
    }

    @FXML
    public void refreshGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
        if (expeditionProgressLabel != null) {
            expeditionProgressLabel.setText("Expeditions Completed: "
                    + GameManager.getCompletedExpeditionProgressText());
        }
    }

    @FXML
    public void onStartAdventure() {
        if (GameManager.getActiveAdventurers().isEmpty()) {
            noPartyErrorLabel.setVisible(true);
            noPartyErrorLabel.setManaged(true);
            PauseTransition pause = new PauseTransition(Duration.seconds(3));
            pause.setOnFinished(e -> {
                noPartyErrorLabel.setVisible(false);
                noPartyErrorLabel.setManaged(false);
            });
            pause.play();
            return;
        }
        SceneManager.switchView("expeditionSelection.fxml");
    }

    @FXML
    public void onShop() {
        SceneManager.switchView("shop.fxml");
    }

    @FXML
    public void onInventory() {
        HomeScreenManager.setLastScreen("fromHomeScreen");
        SceneManager.showOverlay("inventory.fxml");
    }

    @FXML
    public void quitConfirm() {
        SceneManager.showOverlay("quitConfirm.fxml");
    }

    public void onAdventurers() {
        HomeScreenManager.setLastScreen("fromHomeScreen");
        SceneManager.showOverlay("adventurers.fxml");
    }

    @FXML
    public void onForfeit() {
        SceneManager.showOverlay("forfeitConfirm.fxml");
    }
}
