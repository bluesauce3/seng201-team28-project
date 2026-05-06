package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import nz.ac.uclive.seng201_project.SceneManager;

public class    InventoryController {

    @FXML private ListView<String> inventoryListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private TextArea itemDescArea;

    @FXML
    public void initialize() {
        // TODO: populate from player's actual inventory
        inventoryListView.getItems().addAll(
            "Health Potion x2",
            "Iron Shield",
            "Speed Boots"
        );

        inventoryListView.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, selected) -> {
                if (selected != null) {
                    itemNameLabel.setText(selected);
                    itemTypeLabel.setText("Type: Consumable");   // TODO: use real item type
                    itemDescArea.setText("(Description placeholder for " + selected + ")");
                }
            }
        );
    }

    @FXML
    public void onUse() {
        String selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        // TODO: apply item effect, remove from inventory
    }

    @FXML
    public void onDrop() {
        String selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        // TODO: remove item from inventory
        inventoryListView.getItems().remove(selected);
    }

    @FXML
    public void onClose() {
        SceneManager.hideOverlay();
    }
}
