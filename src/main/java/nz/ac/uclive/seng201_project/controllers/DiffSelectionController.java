package nz.ac.uclive.seng201_project.controllers;

import javafx.event.*;
import javafx.fxml.FXML;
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
            int numExpeditions = Math.toIntExact(Math.round((double) newValue));
            numExpeditionsSlider.setValue(numExpeditions);
            GameManager.setNumExpeditions(numExpeditions);

            numExpeditionsLabel.setTranslateX(calculateLabelPosition(numExpeditionsSlider, numExpeditions));
            numExpeditionsLabel.setText(String.valueOf(numExpeditions));
        });
    }

    double calculateLabelPosition(Slider slider, int value) {
        double average = (slider.getMax() + slider.getMin()) / 2;
        double gap = slider.getWidth() / slider.getMinorTickCount(); //should return an integer
        return (value - average) * gap;
    }

    public void proceed() {
        SceneManager.switchView("startingAdventurer.fxml");
    }

}
