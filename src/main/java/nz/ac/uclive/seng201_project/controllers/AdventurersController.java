package nz.ac.uclive.seng201_project.controllers;

import java.util.List;
import java.util.Objects;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.HomeScreenManager;
import nz.ac.uclive.seng201_project.Item;
import nz.ac.uclive.seng201_project.SceneManager;
/**
 * Controller for the adventurers screen.
 */
public class AdventurersController {
    @FXML
    private Label goldLabel;
    @FXML
    private HBox active;
    @FXML
    private HBox bench;

    @FXML
    private Button removeItemButton;
    @FXML
    private Label sellErrorLabel;

    private boolean itemAlreadyClicked = false;
    private boolean itemJustClicked = false;
    private String itemClickedName;

    /**
     * Loads adventurer cards and sets up the gold label.
     */
    @FXML
    public void initialize() {
        refreshGoldLabel();
        loadAdventurerCards();
    }

    /**
     * Refreshes the gold text on screen
     */
    private void refreshGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    /**
     * Loads adventurer cards.
     */
    @FXML void loadAdventurerCards() {
        boolean hideButtons = HomeScreenManager.getLastScreen().equals("fromInventory");
        List<Node> activeAdventurerCardNodes = active.getChildren();
        List<Adventurer> activeAdventurers = GameManager.getActiveAdventurers();
        for (int i = 0; i < activeAdventurerCardNodes.size(); i++) {
            if (i < activeAdventurers.size()) {
                activeAdventurers.get(i).setCard((VBox) activeAdventurerCardNodes.get(i));
                if (hideButtons) {
                    ((VBox) activeAdventurerCardNodes.get(i)).getChildren().getLast().setVisible(false);
                }
            } else {
                Adventurer.setBlankCard((VBox) activeAdventurerCardNodes.get(i));
            }
        }
        List<Node> benchAdventurerCardNodes = bench.getChildren();
        List<Adventurer> benchAdventurers = GameManager.getAdventurers()
                .stream()
                .filter(p -> !activeAdventurers.contains(p))
                .toList();
        for (int i = 0; i < benchAdventurerCardNodes.size(); i++) {
            if (i < benchAdventurers.size()) {
                benchAdventurers.get(i).setCard((VBox) benchAdventurerCardNodes.get(i));
                if (hideButtons) {
                    ((VBox) activeAdventurerCardNodes.get(i)).getChildren().getLast().setVisible(false);
                }
            } else {
                Adventurer.setBlankCard((VBox) benchAdventurerCardNodes.get(i));
            }
        }
    }

    /**
     * When the attach button is clicked it opens the inventory to select an item.
     * @param event the event triggered by attach button
     */
    @FXML
    public void onAttach(ActionEvent event) {
        Button button = (Button) event.getSource();
        VBox adventurer = (VBox) button.getParent().getParent();
        Label name = (Label) adventurer.getChildren().get(2);
        Adventurer selectedAdventurer = findGuildAdventurerByName(name.getText().replace("\uD83D\uDD12 ", "").replace("Name: ", ""));
        if (selectedAdventurer == null) {
            return;
        }
        HomeScreenManager.setSelectedAdventurer(selectedAdventurer);
        HomeScreenManager.setLastScreen("fromAdventurers");
        SceneManager.showOverlay("inventory.fxml");
    }

    /**
     * When an attached item is clicked, it can then be swpped with another item or removed.
     * @param event the mouse event triggered by clicking an attached item
     */
    @FXML
    public void onAttachedItemClick(MouseEvent event) {
        itemJustClicked = true;
        removeItemButton.setVisible(true);
        ImageView itemImage =  (ImageView) event.getSource();
        String url = itemImage.getImage().getUrl();
        if (url.equals("file:src/main/resources/Images/blank.png")) {return;}
        itemClickedName = url
                .replace("file:src/main/resources/Images/", "")
                .replace(".png", "");
    }

    /**
     * When an adventurer card is clicked, depending in where it came from it will either attatch an item, swap an item, or transfer the adventurer to a different party.
     * @param event the mouse event triggered by clicking an adventurer card
     */
    public void onCardClick(MouseEvent event) {
        System.out.println("item just clicked: " + itemJustClicked);
        System.out.println("item already clicked: " + itemAlreadyClicked);
        VBox adventurerVbox = (VBox) event.getSource();
        Label name = (Label) adventurerVbox.getChildren().get(2);
        if (name.getText().isEmpty()) {return;}
        Adventurer selectedAdventurer = findGuildAdventurerByName(name.getText().replace("\uD83D\uDD12 ", "").replace("Name: ", ""));

        // if item clicked, figure out which of the adventurers items it was
        // doesn't swap the adventurer like it normally does
        if (itemJustClicked) {
            Item clickedItem = null;
            List<Item> thisCardItems = selectedAdventurer.getItems();
            int itemIndex = 505;
            for (int i = 0; i < thisCardItems.size(); i++) {
                if (thisCardItems.get(i) == null) {
                    continue;
                } else if (thisCardItems.get(i).getName().replace(" ", "").toLowerCase().equals(itemClickedName)) {
                    clickedItem = thisCardItems.get(i);
                    itemIndex = i;
                }
            }
            if (itemAlreadyClicked) {
                // swap items between adventurers
                Adventurer.resetEffects(adventurerVbox);
                Item temp_item = HomeScreenManager
                        .getSelectedAttachedItemAdventurer()
                        .getItems()
                        .get(HomeScreenManager.getSelectedAttachedItemIndex());
                HomeScreenManager.getSelectedAttachedItemAdventurer()
                        .attachItem(clickedItem, HomeScreenManager.getSelectedAttachedItemIndex());
                selectedAdventurer
                        .attachItem(temp_item, itemIndex);
                HomeScreenManager.setSelectedAttachedItemIndex(404);
                loadAdventurerCards();
                removeItemButton.setVisible(false);
                itemAlreadyClicked = false;
            } else if (!itemAlreadyClicked) {
                // select item
                HomeScreenManager.setSelectedAttachedItemIndex(itemIndex);
                HomeScreenManager.setSelectedAttachedItemAdventurer(selectedAdventurer);
                Adventurer.setSelectedItemEffect(adventurerVbox, itemIndex);
                removeItemButton.setVisible(true);
                itemAlreadyClicked = true;
            }
            itemJustClicked = false;
        } else if (!itemJustClicked) {
            if (itemAlreadyClicked) {
                // swap that item to this adventurer
                Item removedItem = HomeScreenManager.getSelectedAttachedItemAdventurer().removeItem(HomeScreenManager.getSelectedAttachedItemIndex());
                selectedAdventurer.attachItem(removedItem);
                removeItemButton.setVisible(false);
                itemAlreadyClicked = false;
            } else if (!itemAlreadyClicked) {
                // toggle/select adventurer based on screen use
                if (Objects.equals(HomeScreenManager.getLastScreen(), "fromInventory")) {
                    if (selectedAdventurer == null) {
                        return;
                    }
                    if (selectedAdventurer.attachItem(HomeScreenManager.getSelectedItem())) {
                        GameManager.removeFromInventory(HomeScreenManager.getSelectedItem());
                        SceneManager.hideAllOverlays();
                        SceneManager.showOverlay("inventory.fxml");
                        HomeScreenManager.setLastScreen("fromHomeScreen");
                    }
                } else if (Objects.equals(HomeScreenManager.getLastScreen(), "fromHomeScreen")) {
                    boolean swapped = GameManager.swapAdventurer(selectedAdventurer);
                    if (!swapped && selectedAdventurer.isLocked()) {
                        sellErrorLabel.setText("\u26A0 This adventurer is resting — they can't rejoin until after the next expedition.");
                        sellErrorLabel.setVisible(true);
                        sellErrorLabel.setManaged(true);
                        PauseTransition pause = new PauseTransition(Duration.seconds(3));
                        pause.setOnFinished(e -> {
                            sellErrorLabel.setVisible(false);
                            sellErrorLabel.setManaged(false);
                            sellErrorLabel.setText("\u26A0 Can't sell \u2014 the active party must keep at least one adventurer.");
                        });
                        pause.play();
                    }
                    loadAdventurerCards();
                }
            }
            Adventurer.resetEffects(adventurerVbox);
            HomeScreenManager.setSelectedAttachedItemIndex(404);
            loadAdventurerCards();
        }

    }

    /**
     * returns to the last open screen.
     */
    @FXML
    public void onClose() {
        SceneManager.hideAllOverlays();

        if  (HomeScreenManager.getLastScreen().equals("fromInventory")) {
            HomeScreenManager.setLastScreen("fromHomeScreen");
            SceneManager.showOverlay("inventory.fxml");
        }
    }

    /**
     * Tries to sell the adventurer.
     * @param event the event triggered by clicking the sell button.
     */
    @FXML
    public void onSell(ActionEvent event) {
        Button sellButton = (Button) event.getSource();
        VBox adventurerVbox = (VBox) sellButton.getParent().getParent();
        Label name = (Label) adventurerVbox.getChildren().get(2);
        Adventurer adventurer = findGuildAdventurerByName(name.getText().replace("\uD83D\uDD12 ", "").replace("Name: ", ""));
        if (adventurer == null) {
            return;
        }
        HomeScreenManager.removePurchase(adventurer.getName());
        boolean sold = GameManager.sellAdventurerFromGuild(adventurer);
        if (!sold) {
            sellErrorLabel.setVisible(true);
            sellErrorLabel.setManaged(true);
            PauseTransition pause = new PauseTransition(Duration.seconds(3));
            pause.setOnFinished(e -> {
                sellErrorLabel.setVisible(false);
                sellErrorLabel.setManaged(false);
            });
            pause.play();
            return;
        }
        refreshGoldLabel();
        Adventurer.setBlankCard(adventurerVbox);
    }

    /**
     * Finds an adventurer in the guild by their name.
     * @param name the name of the adventurer to find.
     * @return the adventurer with the name.
     */
    private Adventurer findGuildAdventurerByName(String name) {
        return GameManager.getAdventurers().stream()
                .filter(adventurer -> Objects.equals(adventurer.getName(), name))
                .findFirst()
                .orElse(null);
    }

    /**
     * When the remove item button is clicked, it removes the item from the adventurer and adds it back to the inventory.
     * @param event
     */
    @FXML
    public void onRemoveItem(ActionEvent event) {
        Item removedItem = HomeScreenManager.getSelectedAttachedItemAdventurer().removeItem(HomeScreenManager.getSelectedAttachedItemIndex());
        GameManager.addItemToInventory(removedItem);
        loadAdventurerCards();
        removeItemButton.setVisible(false);
        itemAlreadyClicked = false;
        itemJustClicked = false;
    }
}
