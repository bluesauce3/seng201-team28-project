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

    /**
     * Sets up the home screen
     */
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

    /**
     * Refreshes the gold and expedition progress
     */
    @FXML
    public void refreshGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
        if (expeditionProgressLabel != null) {
            expeditionProgressLabel.setText("Expeditions Completed: "
                    + GameManager.getCompletedExpeditionProgressText());
        }
    }

    /**
     * If the party is valid then proceeds to expedition selection
     */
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

    /**
     * Opens the shop
     */
    @FXML
    public void onShop() {
        SceneManager.switchView("shop.fxml");
    }

    /**
     * 
     * opens the inventory
     */
    @FXML
    public void onInventory() {
        HomeScreenManager.setLastScreen("fromHomeScreen");
        SceneManager.showOverlay("inventory.fxml");
    }

    /**
     * Shows the quit confirmation overlay
     */
    @FXML
    public void quitConfirm() {
        SceneManager.showOverlay("quitConfirm.fxml");
    }

    /**
     * Opens the adventurers overlay
     */
    public void onAdventurers() {
        HomeScreenManager.setLastScreen("fromHomeScreen");
        SceneManager.showOverlay("adventurers.fxml");
    }

    /**
     * Opens the forfeit confirmation overlay
     */
    @FXML
    public void onForfeit() {
        SceneManager.showOverlay("forfeitConfirm.fxml");
    }
}
