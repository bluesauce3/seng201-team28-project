package nz.ac.uclive.seng201_project.controllers;

import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Region;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.ExpeditionGameplayManager;
import nz.ac.uclive.seng201_project.SceneManager;

import java.util.Random;

public class SpinnerController {

    @FXML private StackPane root;
    @FXML private Region wheel;
    @FXML private Button continueRollButton;

    private final Random rand = new Random();

    @FXML
    public void initialize() {
        continueRollButton.setVisible(false);

        Platform.runLater(this::spin);
    }

    private void spin() {

        double chance = ExpeditionGameplayManager.pendingChance;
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
            ExpeditionGameplayController.awaitingContinue = true;
        });

        rt.play();
    }

    @FXML
    public void onContinue() {
        SceneManager.hideOverlay();
    }
}