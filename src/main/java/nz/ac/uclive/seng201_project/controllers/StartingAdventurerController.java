package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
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

    private final List<AdventurerStats> usedAdventurers = new ArrayList<>();
    private final Random rand = new Random();

    @FXML
    public void initialize() {

        adventurers = List.of(adventurer1, adventurer2, adventurer3);
        resetBorders();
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
                CornerRadii.EMPTY,
                new BorderWidths(2)
        )));
        VBox text = (VBox) adventurer.getChildren().get(1);
        Label name = (Label) text.getChildren().getFirst();
        selectedAdventurer = new Adventurer(name.getText().replace("Name: ", ""));
    }

    private void resetBorders() {
        for (VBox adventurerBox : adventurers) {
            adventurerBox.setBorder(new Border(new BorderStroke(
                            Color.WHITE,
                            BorderStrokeStyle.SOLID,
                            CornerRadii.EMPTY,
                            new BorderWidths(1)
                    )));
        }
    }

}
