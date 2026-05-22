package nz.ac.uclive.seng201_project.controllers;

import java.util.List;
import java.util.Random;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.AdventurerTypes;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.HomeScreenManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.ItemTypes;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the shop screen.
 */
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

    /**
     * Fills the shop with items and adventures and initialises all of the text.
     * Only changes the shop after an expedition.
     */
    @FXML
    public void initialize() {
        updateGoldLabel();

        if (GameManager.shopNeedsReplenishing()) {
            HomeScreenManager.clearShopStock();
        }
        if (HomeScreenManager.getShopItemIndexes().isEmpty()) {
            while (HomeScreenManager.getShopItemIndexes().size() < 3) {
                int randInt = rand.nextInt(ItemTypes.types.size());
                if (!HomeScreenManager.getShopItemIndexes().contains(randInt)) {
                    HomeScreenManager.addShopItemIndex(randInt);
                }
            }
        }

        loadItem(HomeScreenManager.getShopItemIndexes().get(0), itemImage1, itemName1, itemStats1, itemCost1, buyButton1);
        loadItem(HomeScreenManager.getShopItemIndexes().get(1), itemImage2, itemName2, itemStats2, itemCost2, buyButton2);
        loadItem(HomeScreenManager.getShopItemIndexes().get(2), itemImage3, itemName3, itemStats3, itemCost3, buyButton3);

        if (HomeScreenManager.getShopAdventurerIndexes().isEmpty()) {
            while (HomeScreenManager.getShopAdventurerIndexes().size() < 3) {
                int randInt = rand.nextInt(AdventurerTypes.types.size());
                if (!HomeScreenManager.getShopAdventurerIndexes().contains(randInt)) {
                    HomeScreenManager.addShopAdventurerIndex(randInt);
                }
            }
        }

        if (GameManager.shopNeedsReplenishing()) {
            GameManager.setShopNeedsReplenishing(false);
        }

        List<VBox> adventurerCards = List.of(adventurer1, adventurer2, adventurer3);

        for (int i = 0; i < adventurerCards.size(); i++) {
            Adventurer adventurer = AdventurerTypes.types.get(HomeScreenManager
                    .getShopAdventurerIndexes()
                    .get(i));
            adventurer.setCard(adventurerCards.get(i));
            if (HomeScreenManager.getPurchased(adventurer.getName()) > 0) {
                adventurerCards.get(i).getChildren().getLast().setDisable(true);
            }
        }
    }

    /**
     * Loads item into shop and displays its details
     * @param index the index of the item in the item types list
     * @param imageView the image view to set the item image in
     * @param nameLabel the label to set the item name in
     * @param statsLabel the label to set the item stats in
     * @param costLabel the label to set the item cost in
     * @param buyButton the button to enable or disable based on purchase status
     */
    private void loadItem(
            int index,
            ImageView imageView,
            Label nameLabel,
            Label statsLabel,
            Label costLabel,
            Button buyButton
    ) {
        if (index >= ItemTypes.types.size()) {
            return;
        }

        Item item = ItemTypes.types.get(index);

        nameLabel.setText(item.getName());

        StringBuilder statsText = new StringBuilder();

        for (int i = 0; i < item.getStat().size(); i++) {
            String operation = item.getOperation().get(i);
            double effect = item.getEffect().get(i);
            String stat = item.getStat().get(i);

            statsText.append(operation)
                    .append(effect)
                    .append(" ")
                    .append(capitalize(stat));

            if (i < item.getStat().size() - 1) {
                statsText.append(" | ");
            }
        }

        statsLabel.setText(statsText.toString());

        costLabel.setText(
                "Cost: " + item.getCost() +
                        "g"
        );

        try {
            String imagePath = "/Images/"
                    + item.getName().toLowerCase().replace(" ", "")
                    + ".png";

            imageView.setImage(new Image(
                    GameManager.class.getResourceAsStream(imagePath)
            ));

        } catch (Exception e) {
            System.err.println("Missing image for " + item.getName());
        }
        buyButton.setDisable(HomeScreenManager.getPurchased(item.getName()) > 0);
    }

    /**
     * Buys item in item slot 1
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyItemSlot1(ActionEvent actionEvent) {
        buyItem(0, actionEvent);
    }

    /**
     * Buys item in item slot 2
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyItemSlot2(ActionEvent actionEvent) {
        buyItem(1, actionEvent);
    }

    /**
     * Buys item in item slot 3
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyItemSlot3(ActionEvent actionEvent) {
        buyItem(2, actionEvent);
    }

    /**
     * Buys the item in the {@code index} given.
     * @param index the index of the item slot to buy the item from
     * @param actionEvent the action event
     */
    private void buyItem(int index, ActionEvent actionEvent) {
        int itemIndex = HomeScreenManager.getShopItemIndexes().get(index);
        Button button = (Button) actionEvent.getSource();
        if (itemIndex >= ItemTypes.types.size()) {
            return;
        }

        Item item = ItemTypes.types.get(itemIndex);

        int cost = item.getCost();

        if (GameManager.getCurrency() < cost) {
            return;
        }

        GameManager.changeCurrency(-cost);

        updateGoldLabel();

        button.setDisable(true);
        GameManager.addItemToInventory(item);
        HomeScreenManager.addPurchase(item.getName());
    }

    /**
     * Buys the adventurer in slot 1
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyAdventurerSlot1(ActionEvent actionEvent) {
        hireAdventurer(0, actionEvent);
    }

    /**
     * Buys the adventurer in slot 2
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyAdventurerSlot2(ActionEvent actionEvent) {
        hireAdventurer(1, actionEvent);
    }

    /**
     * Buys the adventurer in slot 3
     * @param actionEvent the click event
     */
    @FXML
    public void onBuyAdventurerSlot3(ActionEvent actionEvent) {
        hireAdventurer(2, actionEvent);
    }

    /**
     * Buys the adventurer in the {@code index} given.
     * @param index the index of the adventurer slot to buy the adventurer from
     * @param actionEvent the action event
     */
    private void hireAdventurer(int index, ActionEvent actionEvent) {
        int adventurerIndex = HomeScreenManager.getShopAdventurerIndexes().get(index);
        Button button = (Button) actionEvent.getSource();
        if (adventurerIndex >= AdventurerTypes.types.size()) {
            return;
        }
        Adventurer template = AdventurerTypes.types.get(adventurerIndex);
        Adventurer adventurer = new Adventurer(
                template.getName(),
                template.getType(),
                template.getStat("Stamina"),
                template.getStat("Perception"),
                template.getStat("Strength"),
                template.getStat("Agility"),
                template.getStat("Hiring Cost"),
                template.getStat("Pay")
        );

        int cost = (int) adventurer.getStat("Hiring Cost");

        if (GameManager.getCurrency() < cost) {
            return;
        }
        if (GameManager.addAdventurerToGuild(adventurer)) {
            GameManager.changeCurrency(-cost);
            updateGoldLabel();
            button.setDisable(true);
            HomeScreenManager.addPurchase(adventurer.getName());
        }

    }

    /**
     * goes back to the home screen
     */
    @FXML
    public void onBack() {
        SceneManager.switchView("homeScreen.fxml");
    }

    /**
     * updates the gold text on screen
     */
    private void updateGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    /**
     * Changes the first letter to uppercase to be displayed on the card nicely
     * @param text the text to capitalize
     * @return the capitalized text
     */
    private String capitalize(String text) {
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

}