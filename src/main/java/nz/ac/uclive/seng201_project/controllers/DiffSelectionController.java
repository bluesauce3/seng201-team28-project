package nz.ac.uclive.seng201_project.controllers;

import java.util.Objects;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

public class DiffSelectionController {
    @FXML private ToggleButton easyButton;
    @FXML private ToggleButton normalButton;
    @FXML private ToggleButton hardButton;
    @FXML private Slider numExpeditionsSlider;
    @FXML private Button selectButton;
    @FXML private Label numExpeditionsLabel;

    /**
     * Swap between selected difficulty based on toggleButton presses
     * @param event event.getSource().getId() used to id button which was pressed
     */
    public void selectDifficulty(ActionEvent event) {
        String buttonID = ((Node) event.getSource()).getId();
        if (Objects.equals(buttonID, "easyButton")) {
            GameManager.setDifficulty(Difficulty.EASY);
            normalButton.setSelected(false);
            hardButton.setSelected(false);
            GameManager.setCurrency(1000);
        } else if (Objects.equals(buttonID, "normalButton")) {
            GameManager.setDifficulty(Difficulty.MEDIUM);
            easyButton.setSelected(false);
            hardButton.setSelected(false);
            GameManager.setCurrency(750);
        } else if (Objects.equals(buttonID, "hardButton")) {
            GameManager.setDifficulty(Difficulty.HARD);
            easyButton.setSelected(false);
            normalButton.setSelected(false);
            GameManager.setCurrency(500);
        }
    }

    public void initialize() {
        numExpeditionsSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            int numExpeditions = (int) Math.round(newValue.doubleValue());
            numExpeditionsSlider.setValue(numExpeditions);
            GameManager.setNumExpeditions(numExpeditions);
            numExpeditionsLabel.setText(String.valueOf(numExpeditions));
            updateLabelPosition();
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
        SceneManager.switchView("startingAdventurer.fxml");
    }

}
