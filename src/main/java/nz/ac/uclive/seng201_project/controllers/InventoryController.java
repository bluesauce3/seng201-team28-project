package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.ShopManager;

import java.util.Objects;

public class InventoryController {

    @FXML private ListView<Item> inventoryListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private Button attachButton;
    @FXML private Button sellButton;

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
        if (Objects.equals(ShopManager.getInventoryState(), "sell")) {
            attachButton.setVisible(false);
            sellButton.setVisible(true);
        } else if (Objects.equals(ShopManager.getInventoryState(), "attach")) {
            attachButton.setVisible(true);
            sellButton.setVisible(false);
        } else {
            System.out.println("no inventory state");
        }
    }

    private void updateSelectedItemDetails(Item selected) {
        itemNameLabel.setText(selected.getName());
        itemTypeLabel.setText("Type: Attachable");
    }

    @FXML
    public void onUse() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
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
    public void onAttach() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        ShopManager.getSelectedAdventurer().setItem(selected);
        System.out.println(GameManager.getInventory());
        GameManager.removeFromInventory(selected);
        System.out.println(GameManager.getInventory());
    }
    @FXML
    public void onSell() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
    }

    @FXML
    public void onClose() {
        SceneManager.hideOverlay();
        if (ShopManager.getInventoryState().equals("attach")) {
            SceneManager.showOverlay("adventurers.fxml");
        }
    }
}
