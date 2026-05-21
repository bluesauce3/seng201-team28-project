package nz.ac.uclive.seng201_project.controllers;

import java.util.Random;

import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Arc;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.ExpeditionGameplayManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class SpinnerController {

    @FXML private StackPane root;
    @FXML private Group wheel;
    @FXML private Arc successArc;
    @FXML private Arc failureArc;
    @FXML private Button continueRollButton;

    private final Random rand = new Random();

    @FXML
    public void initialize() {
        continueRollButton.setVisible(false);

        Platform.runLater(this::spin);
    }

    private void setupWheel(double chance) {
        double clampedChance = Math.max(0, Math.min(100, chance));
        double successSweep = clampedChance * 3.6;
        successArc.setStartAngle(90);
        successArc.setLength(360);
        failureArc.setStartAngle(90 - successSweep);
        System.out.println("Chance: " + chance + "%, Success Sweep: " + successSweep + " degrees");
        failureArc.setLength((360 - successSweep));
    }

    private void spin() {

        double chance = ExpeditionGameplayManager.pendingChance;
        setupWheel(chance);
        boolean success = ExpeditionGameplayManager.pendingSuccess;

        double successAngle = chance * 3.6;

        double targetAngle = success
                ? rand.nextDouble() * successAngle
                : successAngle + rand.nextDouble() * (360 - successAngle);

        double rotations = (rand.nextInt(3) + 4) * 360;

        double finalAngle = rotations + (360 - targetAngle);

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

    @FXML
    public void onContinue() {
        SceneManager.hideOverlay();
    }
}