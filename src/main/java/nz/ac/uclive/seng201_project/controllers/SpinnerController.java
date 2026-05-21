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

    private void setupWheel(double successAngle) {
        successArc.setStartAngle(90);
        successArc.setLength(360);
        failureArc.setStartAngle(90 - successAngle);
        System.out.println("Chance: " + (successAngle / 3.6) + "%, Success Sweep: " + successAngle + " degrees");
        failureArc.setLength((360 - successAngle));
    }

    private void spin() {

        double chance = ExpeditionGameplayManager.pendingChance;
        //Converts to degrees
        double successAngle = chance * 3.6;
        setupWheel(successAngle);
        boolean success = ExpeditionGameplayManager.pendingSuccess;

        double targetAngle = success
                ? rand.nextDouble() * successAngle
                : successAngle + rand.nextDouble() * (360 - successAngle);

        double rotations = (rand.nextInt(3) + 4) * 360;

        double finalAngle = rotations + (360 - targetAngle) + 180;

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