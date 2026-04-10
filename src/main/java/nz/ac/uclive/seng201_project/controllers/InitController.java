package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class InitController {
    @FXML private StackPane nameSelection;
    @FXML private TextField nameTextField;
    @FXML private Button selectButton;
    @FXML private Text errorText;

    @FXML
    public void setStartAdventurer() {

    }
    @FXML
    public void selectGuildName() {
        String chosenName = nameTextField.getText();
        if (chosenName.length() <= 15 && chosenName.length() >= 3) {
            GameManager.setGuildName(chosenName);
        } else {
            errorText.setVisible(true);
        }
    }

    public void loadInitFrame(StackPane initFrame) {

    }
}
