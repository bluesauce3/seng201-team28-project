package nz.ac.uclive.seng201_project.controllers;

import java.util.Objects;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.ShopManager;

public class InventoryController {

    @FXML private ListView<Item> inventoryListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private Button attachButton;
    @FXML private Button sellButton;
    @FXML private Label title;
    @FXML private ImageView adventurerImage;
    @FXML private ImageView itemImage;

    @FXML
    public void initialize() {
        loadInventoryItems();
        if (Objects.equals(ShopManager.getInventoryState(), "fromHomeScreen")) {
            sellButton.setVisible(true);
            title.setText("\uD83C\uDF92 INVENTORY");
            adventurerImage.setImage(new Image("file:src/main/resources/Images/blank.png"));
        } else if (Objects.equals(ShopManager.getInventoryState(), "fromAdventurers")) {
            attachButton.setVisible(true);
            sellButton.setVisible(false);
            title.setText("SELECT ITEM FOR " + ShopManager.getSelectedAdventurer().getName().toUpperCase());
            adventurerImage.setImage(new Image("file:src/main/resources/Images/" + ShopManager.getSelectedAdventurer().getName().toLowerCase().replaceAll(" ", "") + ".png"));
        } else {
            System.err.println("no inventory state!!!");
        }
    }

    private void loadInventoryItems() {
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
        itemTypeLabel.setText("Type: Attachable");
        itemImage.setImage(new Image("file:src/main/resources/Images/" + selected.getName().toLowerCase().replaceAll(" ", "") + ".png"));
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
        if (selected == null) return;
        if (ShopManager.getInventoryState().equals("fromAdventurers")) {
            ShopManager.getSelectedAdventurer().setItem(selected);
            GameManager.removeFromInventory(selected);
            onClose();
        } else if (ShopManager.getInventoryState().equals("fromHomeScreen")) {
            ShopManager.setSelectedItem(selected);
            SceneManager.showOverlay("adventurers.fxml");
        }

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
