package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.*;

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

    private final Random rand = new Random();

    @FXML
    public void initialize() {
        updateGoldLabel();
        boolean shouldReplenish = GameManager.shopNeedsReplenishing();
        if (GameManager.shopNeedsReplenishing()) {
            ShopManager.clearShopStock();
        }

        if (ShopManager.getShopItemIndexes().isEmpty()) {
            while (ShopManager.getShopItemIndexes().size() < 3) {
                int randInt = rand.nextInt(ShopManager.allItems.size());
                if (!ShopManager.getShopItemIndexes().contains(randInt)) {
                    ShopManager.addShopItemIndex(randInt);
                }
            }
        }

        loadItem(ShopManager.getShopItemIndexes().get(0), itemImage1, itemName1, itemStats1, itemCost1, buyButton1);
        loadItem(ShopManager.getShopItemIndexes().get(1), itemImage2, itemName2, itemStats2, itemCost2, buyButton2);
        loadItem(ShopManager.getShopItemIndexes().get(2), itemImage3, itemName3, itemStats3, itemCost3, buyButton3);

        if (ShopManager.getShopAdventurerIndexes().isEmpty()) {
            while (ShopManager.getShopAdventurerIndexes().size() < 3) {
                int randInt = rand.nextInt(AdventurerTypes.types.size());
                if (!ShopManager.getShopAdventurerIndexes().contains(randInt)) {
                    ShopManager.addShopAdventurerIndex(randInt);
                }
            }
        }

        if (GameManager.shopNeedsReplenishing()) {
            GameManager.setShopNeedsReplenishing(false);
        }

        List<VBox> adventurerCards = List.of(adventurer1, adventurer2, adventurer3);

        for (int i = 0; i < adventurerCards.size(); i++) {
            Adventurer adventurer = AdventurerTypes.types.get(ShopManager
                    .getShopAdventurerIndexes()
                    .get(i));
            adventurer.setAdventurerCard(adventurerCards.get(i));
            if (ShopManager.getPurchased(adventurer.getName()) > 0) {
                adventurerCards.get(i).getChildren().getLast().setDisable(true);
            }
        }
    }

    private void loadItem(
            int index,
            ImageView imageView,
            Label nameLabel,
            Label statsLabel,
            Label costLabel,
            Button buyButton
    ) {
        if (index >= ShopManager.allItems.size()) {
            return;
        }

        Item item = ShopManager.allItems.get(index);

        nameLabel.setText(item.name);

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
        buyButton.setDisable(ShopManager.getPurchased(item.name) > 0);
    }

    @FXML
    public void onBuyItemSlot1(ActionEvent actionEvent) {
        buyItem(0, actionEvent);
    }

    @FXML
    public void onBuyItemSlot2(ActionEvent actionEvent) {
        buyItem(1, actionEvent);
    }

    @FXML
    public void onBuyItemSlot3(ActionEvent actionEvent) {
        buyItem(2, actionEvent);
    }

    private void buyItem(int index, ActionEvent actionEvent) {
        int itemIndex = ShopManager.getShopItemIndexes().get(index);
        Button button = (Button) actionEvent.getSource();
        if (itemIndex >= ShopManager.allItems.size()) {
            return;
        }

        Item item = ShopManager.allItems.get(itemIndex);

        int cost = item.getCostAsInt();

        if (GameManager.getCurrency() < cost) {
            return;
        }

        GameManager.changeCurrency(-cost);

        updateGoldLabel();

        button.setDisable(true);
        GameManager.addItemToInventory(item);
        ShopManager.addPurchase(item.name);
        System.out.println(item.name + ": " + ShopManager.getPurchased(item.name) + " - on buySlot");
    }

    @FXML
    public void onBuyAdventurerSlot1(ActionEvent actionEvent) {
        hireAdventurer(0, actionEvent);
    }

    @FXML
    public void onBuyAdventurerSlot2(ActionEvent actionEvent) {
        hireAdventurer(1, actionEvent);
    }

    @FXML
    public void onBuyAdventurerSlot3(ActionEvent actionEvent) {
        hireAdventurer(2, actionEvent);
    }

    private void hireAdventurer(int index, ActionEvent actionEvent) {
        int adventurerIndex = ShopManager.getShopAdventurerIndexes().get(index);
        Button button = (Button) actionEvent.getSource();
        if (adventurerIndex >= AdventurerTypes.types.size()) {
            return;
        }
        Adventurer template = AdventurerTypes.types.get(adventurerIndex);
        Adventurer adventurer = new Adventurer(
                template.getName(),
                template.getType(),
                template.getStat("Stamina").doubleValue(),
                template.getStat("Perception").doubleValue(),
                template.getStat("Hiring Cost").intValue(),
                template.getStat("Pay").intValue()
        );

        int cost = (int) adventurer.getStat("Hiring Cost");

        if (GameManager.getCurrency() < cost) {
            return;
        }

        GameManager.changeCurrency(-cost);

        updateGoldLabel();

        button.setDisable(true);
        GameManager.addAdventurerToGuild(adventurer);
        ShopManager.addPurchase(adventurer.getName());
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