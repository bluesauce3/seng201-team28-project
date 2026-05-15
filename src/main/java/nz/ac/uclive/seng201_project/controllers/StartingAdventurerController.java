package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import nz.ac.uclive.seng201_project.*;

import java.util.*;

public class StartingAdventurerController {
    @FXML private HBox threeAdventurers;

    @FXML private VBox adventurer1;
    @FXML private VBox adventurer2;
    @FXML private VBox adventurer3;
    private List<VBox> adventurers;

    @FXML private Button selectButton;
    private Adventurer selectedAdventurer;

    private final List<Adventurer> usedAdventurers = new ArrayList<Adventurer>();
    private final Random rand = new Random();

    @FXML
    public void initialize() {

        adventurers = List.of(adventurer1, adventurer2, adventurer3);
        for (VBox adventurerCard : adventurers) {
            Adventurer adventurer = getUnusedAdventurer();
            adventurer.setAdventurerCard(adventurerCard);
        }
        resetBorders();
    }

    private Adventurer getUnusedAdventurer() {
        int len = AdventurerTypes.types.size();
        Adventurer adventurer = AdventurerTypes.types.get(rand.nextInt(len));
        while (usedAdventurers.contains(adventurer)) {
            adventurer = AdventurerTypes.types.get(rand.nextInt(len));
        }
        usedAdventurers.add(adventurer);
        return adventurer;
    }

    @FXML
    private void selectClicked() {
        if (selectedAdventurer == null) {
            return;
        }
        GameManager.addAdventurerToGuild(new Adventurer(selectedAdventurer));
        HomeScreenManager.addPurchase(selectedAdventurer.getName());
        SceneManager.switchView("homeScreen.fxml");
    }

    @FXML
    private void adventurerClicked(MouseEvent event) {
        VBox adventurer = (VBox) event.getSource();
        resetBorders();
        Adventurer.setSelectedBorder(adventurer);
        Label name = (Label) adventurer.getChildren().get(2);
        selectedAdventurer = AdventurerTypes.getAdventurerByName(name.getText().replace("Name: ", ""));
    }

    private void resetBorders() {
        for (VBox adventurerBox : adventurers) {
            Adventurer.resetBorder(adventurerBox);
        }
    }

}
