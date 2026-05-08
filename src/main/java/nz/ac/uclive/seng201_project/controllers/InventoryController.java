package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;

public class InventoryController {

    @FXML private ListView<Item> inventoryListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private TextArea itemDescArea;

    @FXML
    public void initialize() {
        inventoryListView.getItems().setAll(GameManager.getInventory());
        inventoryListView.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(Item item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getName());
            }
        });

        inventoryListView.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, selected) -> {
                if (selected != null) {
                    updateSelectedItemDetails(selected);
                }
            }
        );
    }

    private void updateSelectedItemDetails(Item selected) {
        itemNameLabel.setText(selected.getName());
        itemTypeLabel.setText("Type: Attatchable");
        itemDescArea.setText(selected.getDescription());
    }

    @FXML
    public void onUse() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        // TODO: apply item effect to selected adventurer, remove from inventory
        GameManager.removeFromInventory(selected);
        inventoryListView.getItems().remove(selected);
    }

    @FXML
    public void onDrop() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        GameManager.removeFromInventory(selected);
        inventoryListView.getItems().remove(selected);
    }

    @FXML
    public void onClose() {
        SceneManager.hideOverlay();
    }
}
