package nz.ac.uclive.seng201_project.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShopController {

    public VBox adventurer1;
    public VBox adventurer2;
    public VBox adventurer3;
    public ImageView adventurerImage1;
    public ImageView adventurerImage2;
    public ImageView adventurerImage3;
    public Button buyButtonA1;
    public Button buyButtonA2;
    public Button buyButtonA3;

    @FXML private Label goldLabel;

    @FXML private ImageView itemImage1;
    @FXML private ImageView itemImage2;
    @FXML private ImageView itemImage3;

    @FXML private Label itemName1;
    @FXML private Label itemName2;
    @FXML private Label itemName3;

    @FXML private Label itemDesc1;
    @FXML private Label itemDesc2;
    @FXML private Label itemDesc3;

    @FXML private Label itemStats1;
    @FXML private Label itemStats2;
    @FXML private Label itemStats3;

    @FXML private Label itemCost1;
    @FXML private Label itemCost2;
    @FXML private Label itemCost3;

    @FXML private Button buyButton1;
    @FXML private Button buyButton2;
    @FXML private Button buyButton3;

    private List<Item> items;

    @FXML
    public void initialize() {
        updateGoldLabel();

        ObjectMapper mapper = new ObjectMapper();
        try {
            items = mapper.readValue(
                    GameManager.class.getResourceAsStream("/jsons/items.json"),
                    new TypeReference<List<Item>>() {}
            );

            if (GameManager.getShopItemIndexes().size() == 0) {
                Random rand = new Random();
                while (GameManager.getShopItemIndexes().size() < 3) {
                    int randInt = rand.nextInt(items.size());
                    if (!GameManager.getShopItemIndexes().contains(randInt)) {
                        GameManager.addShopItemIndex(randInt);
                    }
                }
            }

            loadSlot(GameManager.getShopItemIndexes().get(0), itemImage1, itemName1, itemDesc1, itemStats1, itemCost1, buyButton1);
            loadSlot(GameManager.getShopItemIndexes().get(1), itemImage2, itemName2, itemDesc2, itemStats2, itemCost2, buyButton2);
            loadSlot(GameManager.getShopItemIndexes().get(2), itemImage3, itemName3, itemDesc3, itemStats3, itemCost3, buyButton3);

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed loading items", e);
        }
    }

    private void loadSlot(
            int index,
            ImageView imageView,
            Label nameLabel,
            Label descLabel,
            Label statsLabel,
            Label costLabel,
            Button buyButton
    ) {
        if (index >= items.size()) {
            return;
        }

        Item item = items.get(index);

        nameLabel.setText(item.name);
        descLabel.setText(item.description);

        StringBuilder statsText = new StringBuilder();

        for (int i = 0; i < item.stat.size(); i++) {
            String operation = item.operation.get(i);
            double effect = item.effect.get(i);
            String stat = item.stat.get(i);

            statsText.append(operation)
                    .append(effect)
                    .append(" ")
                    .append(capitalize(stat));

            if (i < item.stat.size() - 1) {
                statsText.append(" | ");
            }
        }

        statsLabel.setText(statsText.toString());

        costLabel.setText(
                "Cost: " + item.getCostAsInt() +
                        "g"
        );

        try {
            String imagePath = "/Images/"
                    + item.name.toLowerCase().replace(" ", "")
                    + ".png";

            imageView.setImage(new Image(
                    GameManager.class.getResourceAsStream(imagePath)
            ));

        } catch (Exception e) {
            System.out.println("Missing image for " + item.name);
        }
        System.out.println(item.name + ": " + GameManager.getPurchased(item.name) + " - on loadSlot");
        buyButton.setDisable(GameManager.getPurchased(item.name) > 0);
    }

    @FXML
    public void onBuySlot1(ActionEvent actionEvent) {
        buyItem(0, actionEvent);
    }

    @FXML
    public void onBuySlot2(ActionEvent actionEvent) {
        buyItem(1, actionEvent);
    }

    @FXML
    public void onBuySlot3(ActionEvent actionEvent) {
        buyItem(2, actionEvent);
    }

    private void buyItem(int index, ActionEvent actionEvent) {
        int itemIndex = GameManager.getShopItemIndexes().get(index);
        Button button = (Button) actionEvent.getSource();
        if (itemIndex >= items.size()) {
            return;
        }

        Item item = items.get(itemIndex);

        int cost = item.getCostAsInt();

        if (GameManager.getCurrency() < cost) {
            return;
        }

        GameManager.changeCurrency(-cost);

        updateGoldLabel();

//        switch (itemIndex) {
//            case 0 -> loadSlot(0, itemImage1, itemName1, itemDesc1, itemStats1, itemCost1);
//            case 1 -> loadSlot(1, itemImage2, itemName2, itemDesc2, itemStats2, itemCost2);
//            case 2 -> loadSlot(2, itemImage3, itemName3, itemDesc3, itemStats3, itemCost3);
//        }

        button.setDisable(true);
        GameManager.addItemToInventory(item);
        GameManager.addPurchase(item.name);
        System.out.println(item.name + ": " + GameManager.getPurchased(item.name) + " - on buySlot");
    }

    @FXML
    public void onBack() {
        SceneManager.switchView("homeScreen.fxml");
    }

    private void updateGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    private String capitalize(String text) {
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public void adventurerClicked(MouseEvent mouseEvent) {
    }
}