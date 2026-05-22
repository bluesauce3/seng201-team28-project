package nz.ac.uclive.seng201_project.controllers;

import java.util.Random;

import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Arc;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.ExpeditionGameplayManager;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the spinner overlay used for random chance rolls.
 */
public class SpinnerController {

    @FXML private StackPane root;
    @FXML private Group wheel;
    @FXML private Arc successArc;
    @FXML private Arc failureArc;
    @FXML private Button continueRollButton;
    @FXML private Label chanceLabel;

    private final Random rand = new Random();

    /**
     * Hides the spinner for later use
     */
    @FXML
    public void initialize() {
        continueRollButton.setVisible(false);

        Platform.runLater(this::spin);
    }

    /**
     * Sets up the wheel parameters so wheel can be rolled with given {@code successAngle}
     * @param successAngle the angle representing the success chance
     */
    private void setupWheel(double successAngle) {
        successArc.setStartAngle(90);
        successArc.setLength(360);
        failureArc.setStartAngle(90);
        chanceLabel.setText((int)(successAngle / 3.6) + "%");
        failureArc.setLength((360 - successAngle));
    }

    /**
     * Visualy spins the wheel (win/loss already determined)
     */
    private void spin() {

        double chance = ExpeditionGameplayManager.pendingChance;
        //Converts to degrees
        double successAngle = chance * 3.6;
        setupWheel(successAngle);
        boolean success = ExpeditionGameplayManager.pendingSuccess;

        double targetAngle = success
                ?  (360 - successAngle) + successAngle * rand.nextDouble()
                : rand.nextDouble() * (360 - successAngle);

        double rotations = (rand.nextInt(3) + 10) * 360;

        double finalAngle = rotations + targetAngle;

        RotateTransition rt = new RotateTransition(Duration.seconds(2.5), wheel);
        rt.setByAngle(finalAngle);

        rt.setOnFinished(e -> {
            continueRollButton.setVisible(true);
        });

        rt.play();
        continueRollButton.setOnAction(e -> {
            SceneManager.hideOverlay();
            ExpeditionGameplayManager.controller.onContinueAfterRoll();
        });
    }

    /**
     * Hides the overlay
     */
    @FXML
    public void onContinue() {
        SceneManager.hideOverlay();
    }
}