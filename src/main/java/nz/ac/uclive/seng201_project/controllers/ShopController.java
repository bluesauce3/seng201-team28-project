package nz.ac.uclive.seng201_project.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShopController {

    @FXML private ListView<ShopItem> itemListView;
    @FXML private Label itemNameLabel;
    @FXML private Label itemDescLabel;
    @FXML private Label itemCostLabel;
    @FXML private Label goldLabel;
    @FXML private Label statusLabel;
    @FXML private Button buyButton;

    private final Map<String, Integer> purchasedCounts = new HashMap<>();

    @FXML
    public void initialize() {
        updateGoldLabel();
        statusLabel.setText("");

        ObjectMapper mapper = new ObjectMapper();
        try {
            List<ShopItem> items = mapper.readValue(
                GameManager.class.getResourceAsStream("/jsons/items.json"),
                new TypeReference<List<ShopItem>>() {}
            );
            itemListView.getItems().setAll(items);
        } catch (IOException e) {
            statusLabel.setText("Could not load shop items.");
            buyButton.setDisable(true);
        }

        itemListView.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, selected) -> {
                if (selected != null) {
                    updateSelectedItemDetails(selected);
                }
            }
        );
    }

    @FXML
    public void onBuy() {
        ShopItem selected = itemListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select an item first.");
            return;
        }

        int purchased = purchasedCounts.getOrDefault(selected.name, 0);
        if (purchased >= selected.maxPurchases) {
            statusLabel.setText("Reached max purchases for " + selected.name + ".");
            buyButton.setDisable(true);
            return;
        }

        int cost = selected.getCostAsInt();
        int currentCurrency = GameManager.getCurrency();
        if (currentCurrency < cost) {
            statusLabel.setText("Not enough gold.");
            return;
        }

        GameManager.changeCurrency(-cost);
        purchasedCounts.put(selected.name, purchased + 1);
        updateGoldLabel();
        updateSelectedItemDetails(selected);

        // TODO: add purchased item to player inventory once inventory model exists
        statusLabel.setText("Bought " + selected.name + ".");
    }

    @FXML
    public void onBack() {
        SceneManager.switchView("homeScreen.fxml");
    }

    private void updateGoldLabel() {
        System.out.println("Gold: " + GameManager.getCurrency());
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    private void updateSelectedItemDetails(ShopItem selected) {
        int purchased = purchasedCounts.getOrDefault(selected.name, 0);
        int remaining = Math.max(0, selected.maxPurchases - purchased);

        itemNameLabel.setText(selected.name);
        itemCostLabel.setText("Cost: " + selected.getCostAsInt() + "g | Remaining: " + remaining + "/" + selected.maxPurchases);
        itemDescLabel.setText(selected.description);
        buyButton.setDisable(remaining <= 0);
    }

    public static class ShopItem {
        public String name;
        public double cost;
        public String[] stat;
        public String[] operation;
        public double[] effect;
        public String description;
        public int maxPurchases;

        public int getCostAsInt() {
            return (int) Math.round(cost);
        }

        @Override
        public String toString() {
            return name + " - " + getCostAsInt() + "g";
        }
    }
}
