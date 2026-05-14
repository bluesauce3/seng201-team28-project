package nz.ac.uclive.seng201_project.controllers;

import java.util.List;
import java.util.Objects;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.*;

public class AdventurersController {
    @FXML
    private HBox active;
    @FXML
    private HBox bench;
    private boolean itemClicked;
    private String itemClickedName;

    @FXML
    public void initialize() {
        loadAdventurerCards();
    }

    @FXML void loadAdventurerCards() {
        boolean hideButtons = ShopManager.getLastScreen().equals("fromInventory");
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
        Adventurer selectedAdventurer = findGuildAdventurerByName(name.getText().replace("Name: ", ""));
        if (selectedAdventurer == null) {
            return;
        }
        ShopManager.setSelectedAdventurer(selectedAdventurer);
        ShopManager.setLastScreen("fromAdventurers");
        SceneManager.showOverlay("inventory.fxml");
    }
    @FXML
    public void onAttachedItemClick(MouseEvent event) {
        ShopManager.setLastScreen("fromAdventurers");
        itemClicked = true;
        ImageView itemImage =  (ImageView) event.getSource();
        String url = itemImage.getImage().getUrl();
        if (url.equals("file:src/main/resources/Images/blank.png")) {return;}
        itemClickedName = url
                .replace("file:src/main/resources/Images/", "")
                .replace(".png", "");
    }

    public void onCardClick(MouseEvent event) {
        VBox adventurerVbox = (VBox) event.getSource();
        Label name = (Label) adventurerVbox.getChildren().get(2);
        if (name.getText().isEmpty()) {return;}
        Adventurer selectedAdventurer = findGuildAdventurerByName(name.getText().replace("Name: ", ""));

        // if item clicked, figure out which of the adventurers items it was, then open overlay
        // doesn't swap the adventurer like it normally does
        if (itemClicked) {
            System.out.println(selectedAdventurer);
            System.out.println(selectedAdventurer.getItems());
            for (Item attachedItem : selectedAdventurer.getItems()) {
                if (attachedItem == null) {
                    continue;
                }
                if (attachedItem.getName().replace(" ", "").toLowerCase().equals(itemClickedName)) {
                    ShopManager.setSelectedItem(attachedItem);
                }
            }
            System.out.println(ShopManager.getLastScreen());
            if (ShopManager.getLastScreen().equals("fromAdventurers")) {
                ShopManager.setLastScreen("fromAdventurers");
                SceneManager.showOverlay("attachedItemSelection.fxml", false);
            } else if (ShopManager.getLastScreen().equals("fromAttachedItem")) {
                //swap the items G
            }
            itemClicked = false;
            return;
        }

        if (Objects.equals(ShopManager.getLastScreen(), "fromInventory")) {
            if (selectedAdventurer == null) {
                return;
            }
            selectedAdventurer.setItem(ShopManager.getSelectedItem());
            GameManager.removeFromInventory(ShopManager.getSelectedItem());
            SceneManager.hideAllOverlays();
            SceneManager.showOverlay("inventory.fxml");
        } else if (Objects.equals(ShopManager.getLastScreen(), "fromHomeScreen")) {
            GameManager.swapAdventurer(selectedAdventurer);
            loadAdventurerCards();
        }
    }

    @FXML
    public void onClose() {
        SceneManager.hideAllOverlays();
        if  (ShopManager.getLastScreen().equals("fromInventory")) {
            SceneManager.showOverlay("inventory.fxml");
        }
    }

    @FXML
    public void onSell(ActionEvent event) {
        Button sellButton = (Button) event.getSource();
        VBox adventurerVbox = (VBox) sellButton.getParent().getParent();
        Label name = (Label) adventurerVbox.getChildren().get(2);
        Adventurer adventurer = findGuildAdventurerByName(name.getText().replace("Name: ", ""));
        if (adventurer == null) {
            return;
        }
        GameManager.sellAdventurerFromGuild(adventurer);
        Adventurer.setBlankAdventurerCard(adventurerVbox);
    }

    private Adventurer findGuildAdventurerByName(String name) {
        return GameManager.getAdventurers().stream()
                .filter(adventurer -> Objects.equals(adventurer.getName(), name))
                .findFirst()
                .orElse(null);
    }

}
