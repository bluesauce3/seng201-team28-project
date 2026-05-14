package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import nz.ac.uclive.seng201_project.SceneManager;

public class AttachedItemSelectionController {
    @FXML private Label itemNameLabel;
    @FXML private Label itemTypeLabel;
    @FXML private ImageView itemImage;
    @FXML private Button rearrangeButton;
    @FXML private Button removeButton;

    @FXML
    public void initialize() {

    }

    @FXML
    public void onRearrange(ActionEvent event) {}

    @FXML
    public void onRemove(ActionEvent event) {}

    @FXML
    public void onClose(ActionEvent event) {
        SceneManager.hideOverlay();
    }
}
