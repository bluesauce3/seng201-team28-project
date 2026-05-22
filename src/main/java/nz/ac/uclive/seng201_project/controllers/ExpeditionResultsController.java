package nz.ac.uclive.seng201_project.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

/**
 * Controller for the expedition results screen.
 */
public class ExpeditionResultsController {

    @FXML private Label expeditionNameLabel;
    @FXML private Label summaryLabel;
    @FXML private Label goldChangeLabel;
    @FXML private Label goldTotalLabel;
    @FXML private Label choicesWonLabel;
    @FXML private Label choicesPctLabel;
    @FXML private Label progressLabel;
    @FXML private Label difficultyTitleLabel;
    @FXML private Label difficultyChangeLabel;
    @FXML private Label difficultyRateLabel;
    @FXML private HBox adventurerCardsBox;
    @FXML private Label randomEventTitle;
    @FXML private Label randomEventText; 
    @FXML private Label randomEventEffects;

    /**
     * Initializes the expedition results screen with the results of the last expedition, including gold changes, choice success rates, and difficulty scaling for the next expedition.
     */
    @FXML
    public void initialize() {
        expeditionNameLabel.setText(GameManager.getLastExpeditionName());
        summaryLabel.setText(GameManager.getLastExpeditionSummary());

        // Gold stats
        int goldChange = GameManager.getLastGoldChange();
        String goldSign = goldChange >= 0 ? "+" : "";
        String goldColor = goldChange >= 0 ? "#9effa1" : "#ff6b6b";
        goldChangeLabel.setText(goldSign + goldChange + "g");
        goldChangeLabel.setStyle("-fx-font-size: 42; -fx-font-weight: bold; -fx-text-fill: " + goldColor + ";");
        goldTotalLabel.setText("Total: " + GameManager.getLastTotalGold() + "g");

        // Choices stats
        int won = GameManager.getLastWonChoices();
        int total = GameManager.getLastTotalChoices();
        choicesWonLabel.setText(won + " / " + total);
        if (total > 0) {
            int pct = (int) Math.round(100.0 * won / total);
            choicesPctLabel.setText(pct + "% success");
            String pctColor = pct >= 70 ? "#9effa1" : (pct >= 40 ? "#ffd166" : "#ff8f8f");
            choicesWonLabel.setStyle("-fx-font-size: 42; -fx-font-weight: bold; -fx-text-fill: " + pctColor + ";");
            choicesPctLabel.setStyle("-fx-font-size: 14; -fx-text-fill: " + pctColor + ";");
        } else {
            choicesPctLabel.setText("No dice rolls");
        }

        // Expedition progress (already incremented before switching here)
        progressLabel.setText(GameManager.getCompletedExpeditionProgressText());

        // Difficulty scaling for next expedition
        buildDifficultyPanel();

        buildAdventurerCards();

        rollForRandomEvent();

    }


    /**
     * Rolls for a random event to occur after the expedition
     * after each epedition it gets more likely to happen
     */
    private void rollForRandomEvent(){
        final float BASE_CHANCE = 0.15f;
        int completed = GameManager.getCurrExpedition();
        float chance = BASE_CHANCE * (completed - GameManager.getLastExpeditionToHaveRandomEvent());
        if (Math.random() < chance) {
            GameManager.setLastExpeditionToHaveRandomEvent(completed);
            applyRandomEvent();
        } else {
            randomEventText.setText("Chance for one to occur next expedition: " + (BASE_CHANCE * (completed - GameManager.getLastExpeditionToHaveRandomEvent() + 1) * 100) + "%");
            randomEventEffects.setVisible(false);
        }
    }

    /**
     * applies the a random event by loading from json
     * applies the changes and displays the changes to the player
     */
    private void applyRandomEvent() {
        List<RandEvents> events;
        ObjectMapper mapper = new ObjectMapper();
        try {
            events = mapper.readValue(
            GameManager.class.getResourceAsStream("/jsons/random-events.json"),
                                new TypeReference<List<RandEvents>>() {}
                        );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Random rand = new Random();
        RandEvents event = events.get(rand.nextInt(events.size()));
        randomEventTitle.setText(event.title);
        randomEventText.setText(event.text);
        randomEventEffects.setText("");
        if (event.currencyChange != 0) {
            String sign = event.currencyChange > 0 ? "+" : "";
            randomEventEffects.setText(sign + event.currencyChange + "g");
            GameManager.changeCurrency((int) event.currencyChange);
        }
        if (event.statsChange != 0) {
            String sign = event.statsChange > 0 ? "+" : "";
            String targetStat = (event.statToChange != null && !event.statToChange.isEmpty())
                ? event.statToChange
                : (rand.nextInt(2) > 0 ? "Perception" : "Stamina");
            GameManager.changeAllAdventurersBaseStats(targetStat, event.statsChange);
            randomEventEffects.setText(randomEventEffects.getText() + "\n" + sign + (int)(event.statsChange) + " to " + targetStat + " for all adventurers");
        }
        randomEventEffects.setVisible(true);
    }

    /**
     * Builds the difficulty panel based on the current game state.
     */
    private void buildDifficultyPanel() {
        Difficulty diff = GameManager.getDifficulty();
        int completed = GameManager.getCurrExpedition(); // already incremented

        double ratePerRun;
        switch (diff) {
            case EASY -> ratePerRun = 0.75;
            case MEDIUM -> ratePerRun = 1.50;
            case HARD -> ratePerRun = 2.25;
            default -> ratePerRun = 1.50;
        }

        if (GameManager.hasCompletedAllExpeditions()) {
            difficultyTitleLabel.setText("\u26a1  DIFFICULTY");
            difficultyChangeLabel.setText("DONE");
            difficultyChangeLabel.setStyle("-fx-font-size: 34; -fx-font-weight: bold; -fx-text-fill: #9effa1;");
            difficultyRateLabel.setText("All expeditions cleared!");
        } else {
            double totalPenalty = ratePerRun * completed;
            difficultyChangeLabel.setText(String.format("-%.2f%%", totalPenalty));
            difficultyRateLabel.setText("roll chance penalty next run");
        }
    }

    /**
     * Builds the adventurer cards based on the last party.
     */
    private void buildAdventurerCards() {
        List<VBox> adventurerVBoxes = adventurerCardsBox.getChildren()
                .stream().map(node -> (VBox) node)
                .toList();

        hideAllAdventurers();
        for (int i = 0; i < GameManager.getLastParty().size(); i++) {
            buildAdventurerHBox(GameManager.getLastParty().get(i), adventurerVBoxes.get(i));
        }
    }

    /**
     * Builds the adventurer HBox to show the adventurers image and name.
     * @param adventurer the adventurer to display
     * @param adventurerVBox the VBox container for the adventurer
     */
    private void buildAdventurerHBox(Adventurer adventurer, VBox adventurerVBox) {
        showAdventurer(adventurerVBox);
        ((ImageView) adventurerVBox.getChildren().getFirst()).setImage(new Image(adventurer.getImagePath()));
        ((Label) adventurerVBox.getChildren().getLast()).setText("\uD83D\uDD12 " + adventurer.getName());
    }

    /**
     * Hides all adventurers.
     */
    private void hideAllAdventurers() {
        List<VBox> adventurerVBoxes = adventurerCardsBox.getChildren().stream().map(node -> (VBox) node).toList();
        for (VBox adventurerVBox : adventurerVBoxes) {
            adventurerVBox.setVisible(false);
            adventurerVBox.setManaged(false);
        }
    }

    /**
     * Sets adventurer to visable
     * @param adventurerVBox the VBox container for the adventurer
     */
    private void showAdventurer(VBox adventurerVBox) {
        adventurerVBox.setVisible(true);
        adventurerVBox.setManaged(true);
    }

    /**
     * return the player to the home screen
     */
    @FXML
    public void onReturnHome() {
        if (GameManager.hasCompletedAllExpeditions()) {
            SceneManager.switchView("gameOver.fxml");
        } else {
            SceneManager.switchView("homeScreen.fxml");
        }
    }
}
/**
 * Class that holds the properties of random events.
 */
class RandEvents {
    public String title;
    public String text;
    public double currencyChange;
    public double statsChange;
    public String statToChange;

    public RandEvents() {}

    public RandEvents(String title, String text, double currencyChange, double statsChange, String statToChange) {
        this.title = title;
        this.text = text;
        this.currencyChange = currencyChange;
        this.statsChange = statsChange;
        this.statToChange = statToChange;
    }
}
