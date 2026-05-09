package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    private final Map<String, Map<String, String>> typeMap = Map.of(
            "Fish", Map.of(
                    "color", "green"
            ),
            "Human", Map.of(
                    "color", "blue"
            ),
            "Mythical", Map.of(
                    "color", "red"
            )
    );

    private final List<Adventurer> usedAdventurers = new ArrayList<Adventurer>();
    private final Random rand = new Random();

    @FXML
    public void initialize() {

        adventurers = List.of(adventurer1, adventurer2, adventurer3);
        resetBorders();
        for (VBox adventurerCard : adventurers) {
            Adventurer adventurer = getUnusedAdventurer();
            adventurer.setAdventurerCard(adventurerCard);
        }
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
        GameManager.addAdventurerToGuild(selectedAdventurer);
        SceneManager.switchView("homeScreen.fxml");
    }

    @FXML
    private void adventurerClicked(MouseEvent event) {
        VBox adventurer = (VBox) event.getSource();
        resetBorders();
        adventurer.setBorder(new Border(new BorderStroke(
                Color.YELLOW,
                BorderStrokeStyle.SOLID,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
        System.out.println(adventurer.getChildren().get(2));
        Label name = (Label) adventurer.getChildren().get(2);
        selectedAdventurer = AdventurerTypes.getAdventurerByName(name.getText().replace("Name: ", ""));
    }

    private void resetBorders() {
        for (VBox adventurerBox : adventurers) {
            adventurerBox.setBorder(new Border(new BorderStroke(
                            Color.WHITE,
                            BorderStrokeStyle.SOLID,
                            new CornerRadii(14),
                            new BorderWidths(3)
                    )));
        }
    }

}
