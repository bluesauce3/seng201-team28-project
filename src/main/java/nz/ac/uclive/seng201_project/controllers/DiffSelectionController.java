package nz.ac.uclive.seng201_project.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.StackPane;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

/**
 * Controller for the difficulty selection screen.
 */
public class DiffSelectionController {
    @FXML private Button easyButton;
    @FXML private Button normalButton;
    @FXML private Button hardButton;
    @FXML private Slider numExpeditionsSlider;
    @FXML private Button selectButton;
    @FXML private Label numExpeditionsLabel;
    @FXML private Label errorText;

    private final int EASYSTARTINGCURRENCY = 100;
    private final int MEDIUMSTARTINGCURRENCY = 75;
    private final int HARDSTARTINGCURRENCY = 50;

    /**
     * Swaps the selected difficulty.
     * @param event the button click event.
     */
    @FXML
    public void selectDifficulty(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        if (clickedButton == easyButton) {
            GameManager.setDifficulty(Difficulty.EASY);
            easyButton.setStyle("-fx-background-color: DarkGray");
            normalButton.setStyle("-fx-background-color: LightGray");
            hardButton.setStyle("-fx-background-color: LightGray");
        } else if (clickedButton == normalButton) {
            GameManager.setDifficulty(Difficulty.MEDIUM);
            easyButton.setStyle("-fx-background-color: LightGray");
            normalButton.setStyle("-fx-background-color: DarkGray");
            hardButton.setStyle("-fx-background-color: LightGray");
        } else if (clickedButton == hardButton) {
            GameManager.setDifficulty(Difficulty.HARD);
            easyButton.setStyle("-fx-background-color: LightGray");
            normalButton.setStyle("-fx-background-color: LightGray");
            hardButton.setStyle("-fx-background-color: DarkGray");
        }
    }

    /**
     * Sets the difficulty to a default and sets the buttons colours.
     * Updates the label showing the number of expeditions selected.
     */
    @FXML
    public void initialize() {
        // Default to Medium so the user can always continue even without an explicit click.
        GameManager.setDifficulty(Difficulty.MEDIUM);
        easyButton.setStyle("-fx-background-color: LightGray");
        normalButton.setStyle("-fx-background-color: DarkGray");
        hardButton.setStyle("-fx-background-color: LightGray");
        errorText.setVisible(false);

        numExpeditionsSlider.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                StackPane thumb = (StackPane) numExpeditionsSlider.lookup(".thumb");
                if (thumb == null) {
                    return;
                }
                Label valueLabel = new Label();
                valueLabel.setStyle("-fx-text-fill: midnightblue; -fx-font-size: 24px; -fx-font-weight: bold;");
                thumb.setMinWidth(55);
                thumb.setPrefWidth(55);
                thumb.setMinHeight(35);
                valueLabel.textProperty().bind(numExpeditionsSlider.valueProperty().asString("%.0f"));
                thumb.getChildren().add(valueLabel);
            }
        });
    }

    /**
     * Goes to the next screen and saves values.
     */
    @FXML
    public void proceed() {
        // Persist expedition count selected on this screen.
        GameManager.setNumExpeditions((int) Math.round(numExpeditionsSlider.getValue()));

        Difficulty difficulty = GameManager.getDifficulty();
        if (difficulty == null) {
            difficulty = Difficulty.MEDIUM;
            GameManager.setDifficulty(difficulty);
        }

        switch (difficulty) {
            case EASY -> GameManager.setCurrency(EASYSTARTINGCURRENCY);
            case MEDIUM -> GameManager.setCurrency(MEDIUMSTARTINGCURRENCY);
            case HARD -> GameManager.setCurrency(HARDSTARTINGCURRENCY);
        }
        SceneManager.switchView("startingAdventurer.fxml");
    }
}
