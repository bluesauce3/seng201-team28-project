package nz.ac.uclive.seng201_project.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShopController {

    @FXML private ListView<Item> itemListView;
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
            List<Item> items = mapper.readValue(
                GameManager.class.getResourceAsStream("/jsons/items.json"),
                new TypeReference<List<Item>>() {}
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
        Item selected = itemListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            statusLabel.setText("Select an item first.");
            return;
        }

        int purchased = purchasedCounts.getOrDefault(selected.getName(), 0);
        if (purchased >= selected.maxPurchases) {
            statusLabel.setText("Reached max purchases for " + selected.getName() + ".");
            buyButton.setDisable(true);
            return;
        }

        int cost = selected.getCost();
        int currentCurrency = GameManager.getCurrency();
        if (currentCurrency < cost) {
            statusLabel.setText("Not enough gold.");
            return;
        }

        GameManager.changeCurrency(-cost);
        purchasedCounts.put(selected.getName(), purchased + 1);
        GameManager.addToInventory(selected);
        updateGoldLabel();
        updateSelectedItemDetails(selected);

        statusLabel.setText("Bought " + selected.getName() + ".");
    }

    @FXML
    public void onBack() {
        SceneManager.switchView("homeScreen.fxml");
    }

    private void updateGoldLabel() {
        System.out.println("Gold: " + GameManager.getCurrency());
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    private void updateSelectedItemDetails(Item selected) {
        int purchased = purchasedCounts.getOrDefault(selected.getName(), 0);
        int remaining = Math.max(0, selected.maxPurchases - purchased);

        itemNameLabel.setText(selected.getName());
        itemCostLabel.setText("Cost: " + selected.getCost() + "g | Remaining: " + remaining + "/" + selected.maxPurchases);
        itemDescLabel.setText(selected.getDescription());
        buyButton.setDisable(remaining <= 0);
    }
}
