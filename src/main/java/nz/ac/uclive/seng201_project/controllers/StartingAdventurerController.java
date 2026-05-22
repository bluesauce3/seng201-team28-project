package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import nz.ac.uclive.seng201_project.*;

import java.util.*;

/**
 * Controller for the starting adventurer selection screen.
 */
public class StartingAdventurerController {
    @FXML private HBox threeAdventurers;

    @FXML private VBox adventurer1;
    @FXML private VBox adventurer2;
    @FXML private VBox adventurer3;
    private List<VBox> adventurers;

    @FXML private Button selectButton;
    private Adventurer selectedAdventurer;

    private final List<String> usedAdventurerNames = new ArrayList<String>();
    private final Random rand = new Random();

    /**
     * Fills the boxes with random unused adventurers
     */
    @FXML
    public void initialize() {

        adventurers = List.of(adventurer1, adventurer2, adventurer3);
        for (VBox adventurerCard : adventurers) {
            Adventurer adventurer = getUnusedAdventurer();
            adventurer.setCard(adventurerCard);
        }
        resetBorders();
    }

    /**
     * Gets an unused random adventurer and returns it
     * @return the unused random adventurer
     */
    private Adventurer getUnusedAdventurer() {
        int len = AdventurerTypes.types.size();
        Adventurer adventurer = AdventurerTypes.getRandomAdventurer();
        while (usedAdventurerNames.contains(adventurer.getName())) {
            adventurer = AdventurerTypes.getRandomAdventurer();
        }
        usedAdventurerNames.add(adventurer.getName());
        return adventurer;
    }

    /**
     * Confirms the adventurer selection and proceeds to home screen
     */
    @FXML
    private void selectClicked() {
        if (selectedAdventurer == null) {
            return;
        }
        GameManager.addAdventurerToGuild(selectedAdventurer);
        HomeScreenManager.addPurchase(selectedAdventurer.getName());
        SceneManager.switchView("homeScreen.fxml");
    }

    /**
     * Selects the adventurer when clicked
     * @param event the click event
     */
    @FXML
    private void adventurerClicked(MouseEvent event) {
        VBox adventurer = (VBox) event.getSource();
        resetBorders();
        Adventurer.setSelectedBorder(adventurer);
        Label name = (Label) adventurer.getChildren().get(2);
        selectedAdventurer = AdventurerTypes.getAdventurerByName(name.getText().replace("Name: ", ""));
    }

    /**
     * Resets the boarders to not be selected
     */
    private void resetBorders() {
        for (VBox adventurerBox : adventurers) {
            Adventurer.resetBorder(adventurerBox);
        }
    }

}
