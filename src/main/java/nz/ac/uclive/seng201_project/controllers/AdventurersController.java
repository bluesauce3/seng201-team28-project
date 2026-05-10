package nz.ac.uclive.seng201_project.controllers;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.AdventurerTypes;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.ShopManager;

public class AdventurersController {
    @FXML
    private HBox active;
    @FXML
    private HBox bench;

    @FXML
    public void initialize() {
        List<Node> activeAdventurerCardNodes = active.getChildren();
        List<Adventurer> activeAdventurers = GameManager.getActiveAdventurers();
        for (int i = 0; i < activeAdventurerCardNodes.size(); i++) {
            if (i < activeAdventurers.size()) {
                activeAdventurers.get(i).setAdventurerCard((VBox) activeAdventurerCardNodes.get(i));
            } else {
                Adventurer.setBlankAdventurerCard((VBox) activeAdventurerCardNodes.get(i));
            }
        }
        List<Node> benchAdventurerCardNodes = bench.getChildren();
        List<Adventurer> benchAdventurers = GameManager.getAdventurers()
                .stream()
                .filter(p -> !activeAdventurers.contains(p))
                .toList();
        for (int i = 0; i < benchAdventurerCardNodes.size(); i++) {
            if (i < benchAdventurers.size()) {
                benchAdventurers.get(i).setAdventurerCard((VBox) benchAdventurerCardNodes.get(i));
            } else {
                Adventurer.setBlankAdventurerCard((VBox) benchAdventurerCardNodes.get(i));
            }
        }
    }

    @FXML
    public void adventurerClicked(MouseEvent event) {
        ShopManager.setInventoryState("attach");
        VBox adventurer = (VBox) event.getSource();
        Label name = (Label) adventurer.getChildren().get(2);
        Adventurer selectedAdventurer = AdventurerTypes.getAdventurerByName(name.getText().replace("Name: ", ""));
        ShopManager.setSelectedAdventurer(selectedAdventurer);
        SceneManager.showOverlay("inventory.fxml");
    }

    @FXML
    public void onClose() {
        SceneManager.hideOverlay();
    }
}
