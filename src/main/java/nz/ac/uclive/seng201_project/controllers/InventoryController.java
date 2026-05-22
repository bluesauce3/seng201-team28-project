package nz.ac.uclive.seng201_project.controllers;

import java.util.Objects;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.HomeScreenManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the inventory screen.
 */
public class InventoryController {

    @FXML private ListView<Item> inventoryListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private Label itemStatsLabel;
    @FXML private Label goldLabel;
    @FXML private Button attachButton;
    @FXML private Button sellButton;
    @FXML private Label title;
    @FXML private ImageView adventurerImage;
    @FXML private ImageView itemImage;

    /**
     * Depending on the last screen sets up the invemtory with nesessary information.
     */
    @FXML
    public void initialize() {
        refreshGoldLabel();
        loadInventoryItems();
        if (Objects.equals(HomeScreenManager.getLastScreen(), "fromHomeScreen")) {
            sellButton.setVisible(true);
            title.setText("\uD83C\uDF92 INVENTORY");
            adventurerImage.setImage(new Image("file:src/main/resources/Images/blank.png"));
        } else if (Objects.equals(HomeScreenManager.getLastScreen(), "fromAdventurers")) {
            attachButton.setVisible(true);
            sellButton.setVisible(false);
            title.setText("SELECT ITEM FOR " + HomeScreenManager.getSelectedAdventurer().getName().toUpperCase());
            adventurerImage.setImage(new Image("file:src/main/resources/Images/" + HomeScreenManager.getSelectedAdventurer().getName().toLowerCase().replaceAll(" ", "") + ".png"));
        } else {
            System.err.println("no inventory state!!!");
        }
    }

    /**
     * refereshes the gold label on screen
     */
    private void refreshGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    /**
     * Loads the items in the inventory to display in list view
     */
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

    /**
     * Displays the selected item in the area on the right
     * @param selected the item to display
     */
    private void updateSelectedItemDetails(Item selected) {
        itemNameLabel.setText(selected.getName());
        itemTypeLabel.setText("Type: Attachable");
        StringBuilder statsText = new StringBuilder();
        if (selected.getStat() != null) {
            for (int i = 0; i < selected.getStat().size(); i++) {
                String op = selected.getOperation().get(i);
                double eff = selected.getEffect().get(i);
                String stat = selected.getStat().get(i);
                String formatted = (eff == Math.floor(eff)) ? String.valueOf((int) eff) : String.valueOf(eff);
                statsText.append(op).append(formatted).append(" ").append(stat);
                if (i < selected.getStat().size() - 1) statsText.append("  |  ");
            }
        }
        itemStatsLabel.setText(statsText.toString());
        itemImage.setImage(new Image("file:src/main/resources/Images/" + selected.getName().toLowerCase().replaceAll(" ", "") + ".png"));
    }

    /**
     * Clear the selected item area
     */
    private void setBlankItemDetails() {
        itemNameLabel.setText("Select an item");
        itemTypeLabel.setText("");
        itemStatsLabel.setText("");
        itemImage.setImage(new Image("file:src/main/resources/Images/blank.png"));
    }

    /**
     * Attaches the selected item the selected adventurer or opens the adventurer screen.
     */
    @FXML
    public void onAttach() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        if (HomeScreenManager.getLastScreen().equals("fromAdventurers")) {
            HomeScreenManager.getSelectedAdventurer().attachItem(selected);
            GameManager.removeFromInventory(selected);
            if (GameManager.getInventory().isEmpty()) {
                HomeScreenManager.setLastScreen("fromHomeScreen");
                SceneManager.showOverlay("adventurers.fxml");
            } else {
                loadInventoryItems();
                setBlankItemDetails();
            }
        } else if (HomeScreenManager.getLastScreen().equals("fromHomeScreen")) {
            HomeScreenManager.setLastScreen("fromInventory");
            HomeScreenManager.setSelectedItem(selected);
            SceneManager.showOverlay("adventurers.fxml");
        }

    }

    /**
     * Sells the selected item and returns half the amount of gold to the player.
     */
    @FXML
    public void onSell() {
        Item selected = inventoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        GameManager.changeCurrency(selected.getCost() / 2);
        GameManager.removeFromInventory(selected);
        HomeScreenManager.removePurchase(selected.getName());
        loadInventoryItems();
        refreshGoldLabel();
        itemNameLabel.setText("Select an item");
        itemTypeLabel.setText("");
        itemStatsLabel.setText("");
        itemImage.setImage(new Image("file:src/main/resources/Images/blank.png"));
    }

    /**
     * closes the inventory screen
     */
    @FXML
    public void onClose() {
        SceneManager.hideAllOverlays();
        if (HomeScreenManager.getLastScreen().equals("fromAdventurers")) {
            HomeScreenManager.setLastScreen("fromHomeScreen");
            SceneManager.showOverlay("adventurers.fxml");
        }
    }
}
