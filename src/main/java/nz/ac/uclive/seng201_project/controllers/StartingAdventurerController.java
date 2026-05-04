package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.AdventurerStats;
import nz.ac.uclive.seng201_project.AdventurerTypes;
import nz.ac.uclive.seng201_project.SceneManager;

import java.util.*;

public class StartingAdventurerController {
    @FXML private HBox threeAdventurers;

    @FXML private VBox adventurer1;
    @FXML private VBox adventurer2;
    @FXML private VBox adventurer3;

    @FXML private Button selectButton;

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

    private final List<AdventurerStats> usedAdventurers = new ArrayList<>();
    private final Random rand = new Random();

    @FXML
    public void initialize() {

        List<VBox> adventurers = List.of(adventurer1, adventurer2, adventurer3);
        for (VBox adventurer : adventurers) {
            AdventurerStats adventurerStats = getUnusedAdventurer();
            List<Node> children = adventurer.getChildren();
            Pane imagePane = (Pane) children.getFirst();
            ImageView imageView = (ImageView) imagePane.getChildren().getFirst();
            VBox textVBox = (VBox) children.get(1);
            //format the adventurer card
            adventurer.getChildren().getFirst().setStyle(
                    "-fx-background-color: " + typeMap.get(adventurerStats.type).get("color") + ";");
            String filename = adventurerStats.name.toLowerCase().replaceAll(" ", "") + ".png";
            imageView.setImage(new Image("file:src/main/resources/Images/" + filename));
            List<Node> stats = textVBox.getChildren();
            List<Object> statValues = List.of(
                    adventurerStats.name,
                    adventurerStats.stamina,
                    adventurerStats.perception,
                    adventurerStats.hiringCost,
                    adventurerStats.pay);
            for (int j=0;j<stats.size();j++) {
                Label stat = (Label) stats.get(j);
                stat.setText(stat.getText() + statValues.get(j).toString());
            }
        }
    }

    private AdventurerStats getUnusedAdventurer() {
        int len = AdventurerTypes.types.size();
        AdventurerStats adventurerStats = AdventurerTypes.types.get(rand.nextInt(len));
        while (usedAdventurers.contains(adventurerStats)) {
            adventurerStats = AdventurerTypes.types.get(rand.nextInt(len));
        }
        usedAdventurers.add(adventurerStats);
        return adventurerStats;
    }

    @FXML
    private void selectClicked() {
        SceneManager.switchView("homeScreen.fxml");
    }

    @FXML
    private void adventurerClicked(ActionEvent event) {
        VBox adventurer = (VBox) event.getSource();

    }

}
