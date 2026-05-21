package nz.ac.uclive.seng201_project.controllers;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;
import nz.ac.uclive.seng201_project.enums.Difficulty;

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

    //TODO: move into fmxl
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
    }

    // TODO: move into fxml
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

    //TODO: move into fxml
    private void buildAdventurerCards() {
        for (Adventurer adv : GameManager.getLastParty()) {

            VBox card = new VBox(7);
            card.setAlignment(Pos.TOP_CENTER);
            card.setPrefWidth(165);
            card.setMaxWidth(165);
            card.setStyle(
                "-fx-background-color: #111d2b;" +
                "-fx-background-radius: 14;" +
                "-fx-padding: 12 10 12 10;"
            );
            card.setBorder(new Border(new BorderStroke(
                Color.ORANGE,
                BorderStrokeStyle.DASHED,
                new CornerRadii(14),
                new BorderWidths(3)
            )));

            // Portrait
            try {
                Image img = new Image(adv.getImagePath());
                ImageView iv = new ImageView(img);
                iv.setFitWidth(90);
                iv.setFitHeight(90);
                iv.setPreserveRatio(true);
                card.getChildren().add(iv);
            } catch (Exception ignored) {}

            // Name with lock emoji
            Label nameLabel = new Label("\uD83D\uDD12 " + adv.getName());
            nameLabel.setWrapText(true);
            nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold; -fx-text-fill: white;");
            card.getChildren().add(nameLabel);
            
            adventurerCardsBox.getChildren().add(card);
        }
    }

    @FXML
    public void onReturnHome() {
        if (GameManager.hasCompletedAllExpeditions()) {
            SceneManager.switchView("gameOver.fxml");
        } else {
            SceneManager.switchView("homeScreen.fxml");
        }
    }
}
