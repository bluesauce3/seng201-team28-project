package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

/**
 * Controller for the name selection screen.
 */
public class NameSelectionController {
    @FXML private StackPane nameSelection;
    @FXML private TextField nameTextField;
    @FXML private Button selectButton;
    @FXML private Text errorText;

    /**
     * Checks that guild name is valid, then sets name and move to difficulty selection screen
     */
    @FXML
    public void selectGuildName() {
        String chosenName = nameTextField.getText();
        if (chosenName.length() <= 15 && chosenName.length() >= 3) {
            GameManager.setGuildName(chosenName);
            SceneManager.switchView("diffSelection.fxml");
        } else {
            errorText.setVisible(true);
        }
    }
}
