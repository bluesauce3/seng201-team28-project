package nz.ac.uclive.seng201_project.controllers;

import javafx.event.*;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

import java.util.Objects;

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
        String buttonID = ((Button) event.getSource()).getId();
        if (Objects.equals(buttonID, "easyButton")) {
            GameManager.setDifficulty(Difficulty.EASY);
            normalButton.setSelected(false);
            hardButton.setSelected(false);
        } else if (Objects.equals(buttonID, "normalButton")) {
            GameManager.setDifficulty(Difficulty.MEDIUM);
            easyButton.setSelected(false);
            hardButton.setSelected(false);
        } else if (Objects.equals(buttonID, "hardButton")) {
            GameManager.setDifficulty(Difficulty.HARD);
            easyButton.setSelected(false);
            normalButton.setSelected(false);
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
        double trackX = track.getBoundsInParent().getMinX();

        double transX = (value - middle) * trackWidth / range;

        numExpeditionsLabel.setTranslateX(transX);
    }

    public void proceed() {
        SceneManager.switchView("startingAdventurer.fxml");
    }

}
