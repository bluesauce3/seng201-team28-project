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

    @FXML
    public void initialize() {
        refreshGoldLabel();
        loadAdventurerCards();
    }

    private void refreshGoldLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    @FXML void loadAdventurerCards() {
        boolean hideButtons = HomeScreenManager.getLastScreen().equals("fromInventory");
        List<Node> activeAdventurerCardNodes = active.getChildren();
        List<Adventurer> activeAdventurers = GameManager.getActiveAdventurers();
        for (int i = 0; i < activeAdventurerCardNodes.size(); i++) {
            if (i < activeAdventurers.size()) {
                activeAdventurers.get(i).setAdventurerCard((VBox) activeAdventurerCardNodes.get(i));
                if (hideButtons) {
                    ((VBox) activeAdventurerCardNodes.get(i)).getChildren().getLast().setVisible(false);
                }
            } else {
                Adventurer.setBlankAdventurerCard((VBox) activeAdventurerCardNodes.get(i));
            }
        }
        List<Node> benchAdventurerCardNodes = bench.getChildren();
        List<Adventurer> benchAdventurers = GameManager.getAdventurers()
                .stream()
                .filter(p -> !activeAdventurers.contains(p))
                .toList();
        for (int i = 0; i < benchAdventurerCardNodes.size(); i++) {
            if (i < benchAdventurers.size()) {
                benchAdventurers.get(i).setAdventurerCard((VBox) benchAdventurerCardNodes.get(i));
            } else {
                Adventurer.setBlankAdventurerCard((VBox) benchAdventurerCardNodes.get(i));
            }
        }
    }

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
                        .insertItem(clickedItem, HomeScreenManager.getSelectedAttachedItemIndex());
                selectedAdventurer
                        .insertItem(temp_item, itemIndex);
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
                selectedAdventurer.insertItem(removedItem);
                removeItemButton.setVisible(false);
                itemAlreadyClicked = false;
            } else if (!itemAlreadyClicked) {
                // toggle/select adventurer based on screen use
                if (Objects.equals(HomeScreenManager.getLastScreen(), "fromInventory")) {
                    if (selectedAdventurer == null) {
                        return;
                    }
                    selectedAdventurer.insertItem(HomeScreenManager.getSelectedItem());
                    GameManager.removeFromInventory(HomeScreenManager.getSelectedItem());
                    SceneManager.hideAllOverlays();
                    SceneManager.showOverlay("inventory.fxml");
                    HomeScreenManager.setLastScreen("fromHomeScreen");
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

    @FXML
    public void onClose() {
        SceneManager.hideAllOverlays();

        if  (HomeScreenManager.getLastScreen().equals("fromInventory")) {
            HomeScreenManager.setLastScreen("fromHomeScreen");
            SceneManager.showOverlay("inventory.fxml");
        }
    }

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
        Adventurer.setBlankAdventurerCard(adventurerVbox);
    }

    private Adventurer findGuildAdventurerByName(String name) {
        return GameManager.getAdventurers().stream()
                .filter(adventurer -> Objects.equals(adventurer.getName(), name))
                .findFirst()
                .orElse(null);
    }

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
