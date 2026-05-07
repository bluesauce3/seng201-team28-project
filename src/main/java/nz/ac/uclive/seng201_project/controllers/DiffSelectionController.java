package nz.ac.uclive.seng201_project.controllers;

import java.util.Objects;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

public class DiffSelectionController {
    @FXML private Button easyButton;
    @FXML private Button normalButton;
    @FXML private Button hardButton;
    @FXML private Slider numExpeditionsSlider;
    @FXML private Button selectButton;
    @FXML private Label numExpeditionsLabel;
    @FXML private Label errorText;

    private final int EASYSTARTINGCURRENCY = 1000;
    private final int MEDIUMSTARTINGCURRENCY = 750;
    private final int HARDSTARTINGCURRENCY = 500;

    /**
     * Swap between selected difficulty based on toggleButton presses
     * @param event event.getSource().getId() used to id button which was pressed
     */
    public void selectDifficulty(ActionEvent event) {
        String buttonID = ((Button) event.getSource()).getId();
        if (Objects.equals(buttonID, "easyButton")) {
            GameManager.setDifficulty(Difficulty.EASY);
            easyButton.setStyle("-fx-background-color: DarkGray");
            normalButton.setStyle("-fx-background-color: LightGray");
            hardButton.setStyle("-fx-background-color: LightGray");
            System.out.println(GameManager.getDifficulty());
        } else if (Objects.equals(buttonID, "normalButton")) {
            GameManager.setDifficulty(Difficulty.MEDIUM);
            easyButton.setStyle("-fx-background-color: LightGray");
            normalButton.setStyle("-fx-background-color: DarkGray");
            hardButton.setStyle("-fx-background-color: LightGray");
            System.out.println(GameManager.getDifficulty());
        } else if (Objects.equals(buttonID, "hardButton")) {
            GameManager.setDifficulty(Difficulty.HARD);
            easyButton.setStyle("-fx-background-color: LightGray");
            normalButton.setStyle("-fx-background-color: LightGray");
            hardButton.setStyle("-fx-background-color: DarkGray");
            System.out.println(GameManager.getDifficulty());
        }
    }

    public void initialize() {
        numExpeditionsSlider.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                StackPane thumb = (StackPane) numExpeditionsSlider.lookup(".thumb");
                Label valueLabel = new Label();
                valueLabel.setStyle("-fx-text-fill: midnightblue; -fx-font-size: 24px; -fx-font-weight: bold;");
                thumb.setMinWidth(55);
                thumb.setPrefWidth(55);
                thumb.setMinHeight(35);
                valueLabel.textProperty().bind(numExpeditionsSlider.valueProperty().asString("%.0f"));
                thumb.getChildren().add(valueLabel); // Add label to thumb
            }
        });
    }

    public void proceed() {
        System.out.println(GameManager.getDifficulty());
        if (GameManager.getDifficulty() != null) {
            switch (GameManager.getDifficulty()) {
                case EASY -> GameManager.setCurrency(EASYSTARTINGCURRENCY);
                case MEDIUM -> GameManager.setCurrency(MEDIUMSTARTINGCURRENCY);
                case HARD -> GameManager.setCurrency(HARDSTARTINGCURRENCY);
            }
            SceneManager.switchView("startingAdventurer.fxml");
        } else {
            errorText.setVisible(true);
        }
    }
}
