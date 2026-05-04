package nz.ac.uclive.seng201_project.controllers;

import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.event.*;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

import java.util.Objects;

import static nz.ac.uclive.seng201_project.SceneManager.stage;

public class DiffSelectionController {
    @FXML private Button easyButton;
    @FXML private Button normalButton;
    @FXML private Button hardButton;
    @FXML private Slider numExpeditionsSlider;
    @FXML private Button selectButton;
    @FXML private Label numExpeditionsLabel;
    @FXML private Label errorText;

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

    void updateLabelPosition() {
        Node track = numExpeditionsSlider.lookup(".track");
        if (track == null) return;

        double min = numExpeditionsSlider.getMin();
        double max = numExpeditionsSlider.getMax();
        double value = numExpeditionsSlider.getValue();

        double range = max - min;
        double middle = (max + min) / 2;

        double trackWidth = track.getBoundsInParent().getWidth();

        double transX = (value - middle) * trackWidth / range;

        numExpeditionsLabel.setTranslateX(transX);
    }

    public void proceed() {
        System.out.println(GameManager.getDifficulty());
        if (GameManager.getDifficulty() != null) {
            SceneManager.switchView("startingAdventurer.fxml");
        } else {
            errorText.setVisible(true);
        }
    }
}
