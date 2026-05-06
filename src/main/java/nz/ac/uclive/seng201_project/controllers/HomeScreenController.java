package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class HomeScreenController {
    @FXML
    private Label guildTitleLabel;

    @FXML
    public void initialize() {
        String guildName = GameManager.getGuildName();
        if (guildName == null || guildName.isBlank()) {
            guildTitleLabel.setText("Adventure Guild");
            return;
        }
        guildTitleLabel.setText(guildName + " Guild Hall");
    }

    @FXML
    public void onStartAdventure() {
        SceneManager.switchView("diffSelection.fxml");
    }

    @FXML
    public void onShop() {
        SceneManager.switchView("shop.fxml");
    }

    @FXML
    public void onInventory() {
        SceneManager.showOverlay("inventory.fxml");
    }

    @FXML
    public void quitConfirm() {
        System.out.println("test22323");
        SceneManager.showOverlay("quitConfirm.fxml");
    }

    public void onAdventurers(ActionEvent actionEvent) {
        SceneManager.showOverlay("adventurers.fxml");
    }
}
