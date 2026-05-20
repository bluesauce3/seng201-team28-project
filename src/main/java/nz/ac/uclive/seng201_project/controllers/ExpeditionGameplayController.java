package nz.ac.uclive.seng201_project.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javafx.animation.RotateTransition;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Arc;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import nz.ac.uclive.seng201_project.Adventurer;
import nz.ac.uclive.seng201_project.ExpeditionDefinition;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.GameManager.GameOverType;
import nz.ac.uclive.seng201_project.HomeScreenManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class ExpeditionGameplayController {
    @FXML private ImageView backgroundImageView;
    @FXML private Label expeditionProgressLabel;
    @FXML private Label goldLabel;
    @FXML private Label chanceLabel;
    @FXML private Label rollLabel;
    @FXML private Label promptLabel;
    @FXML private Label resultLabel;
    @FXML private TilePane optionsGrid;
    @FXML private VBox adventurerCardsBox;
    @FXML private StackPane wheelOverlay;
    @FXML private Button continueRollButton;
    @FXML private Button returnHomeButton;
    @FXML private Group chanceRingGroup;
    @FXML private Arc successArc;
    @FXML private Arc failureArc;

    private final Random random = new Random();

    private ExpeditionDefinition currentExpedition;
    private ExpeditionDefinition.ExpeditionNode currentNode;

    private final List<Adventurer> party = new ArrayList<>();
    private final Map<Adventurer, Double> adventurerStamina = new LinkedHashMap<>();
    private final Map<Adventurer, Double> initialAdventurerStamina = new LinkedHashMap<>();
    private int startingGold;
    private int totalChoices = 0;
    private int wonChoices = 0;
    private boolean pendingSuccess = false;
    private Adventurer selectedAdventurer;
    private boolean expeditionLocked;
    private boolean expeditionEnded;
    private boolean awaitingContinue;

    private ExpeditionDefinition.ExpeditionOption pendingOption;
    private ExpeditionDefinition.ExpeditionOutcome pendingOutcome;
    private Adventurer pendingActingAdventurer;
    private double pendingChance;
    private int pendingRoll;
    private String expeditionProgressText;

    @FXML
    public void initialize() {
        bindBackgroundToParent();
        configureOptionsGridSizing();
        loadParty();
        refreshCurrencyLabel();
        expeditionProgressText = GameManager.getCurrentExpeditionProgressText();
        refreshProgressLabel();

        promptLabel.setText("Preparing expedition...");
        resultLabel.setText("Your whole active party goes on the expedition.");
        resetSpinUi();
        continueRollButton.setVisible(false);
        returnHomeButton.setVisible(false);
        returnHomeButton.setManaged(false);
        wheelOverlay.setVisible(false);
        wheelOverlay.setManaged(false);

        ExpeditionDefinition selectedExpedition = GameManager.getSelectedExpedition();
        if (selectedExpedition == null) {
            promptLabel.setText("No expedition selected.");
            resultLabel.setText("Return home and pick a contract first.");
            returnHomeButton.setVisible(true);
            returnHomeButton.setManaged(true);
            expeditionEnded = true;
            return;
        }

        startExpedition(selectedExpedition);
    }

    private void configureOptionsGridSizing() {
        optionsGrid.widthProperty().addListener((obs, oldWidth, newWidth) -> updateOptionTileWidth());
        updateOptionTileWidth();
    }

    private void updateOptionTileWidth() {
        double contentWidth = optionsGrid.getWidth() - 8;
        if (contentWidth <= 0) {
            return;
        }

        int columns = Math.max(1, optionsGrid.getPrefColumns());
        double totalGap = optionsGrid.getHgap() * (columns - 1);
        double tileWidth = (contentWidth - totalGap) / columns;
        if (tileWidth > 0) {
            optionsGrid.setPrefTileWidth(tileWidth);
        }
    }

    private void bindBackgroundToParent() {
        Parent parent = backgroundImageView.getParent();
        if (parent != null) {
            backgroundImageView.fitWidthProperty().bind(parent.layoutBoundsProperty().map(bounds -> bounds.getWidth()));
            backgroundImageView.fitHeightProperty().bind(parent.layoutBoundsProperty().map(bounds -> bounds.getHeight()));
        }
    }

    private void loadParty() {
        party.clear();
        adventurerStamina.clear();
        initialAdventurerStamina.clear();
        for (Adventurer adventurer : GameManager.getActiveAdventurers()) {
            party.add(adventurer);
            adventurerStamina.put(adventurer, adventurer.getStat("Stamina"));
            initialAdventurerStamina.put(adventurer, adventurer.getStat("Stamina"));
        }
        selectedAdventurer = party.stream().filter(this::isUsable).findFirst().orElse(null);
        refreshAdventurerCards();
    }

    private void startExpedition(ExpeditionDefinition expedition) {
        if (expeditionLocked) {
            return;
        }
        if (party.isEmpty()) {
            expeditionEnded = true;
            returnHomeButton.setVisible(true);
            returnHomeButton.setManaged(true);
            promptLabel.setText("No Active Adventurers");
            resultLabel.setText("You need at least one active adventurer before starting an expedition.");
            return;
        }

        currentExpedition = expedition;
        expeditionLocked = true;
        expeditionEnded = false;
        startingGold = GameManager.getCurrency();
        totalChoices = 0;
        wonChoices = 0;
        setBackgroundImage(expedition.backgroundImage);

        promptLabel.setText(expedition.introText == null ? "" : expedition.introText);
        resultLabel.setText("Contract accepted. You are committed until this expedition ends.");

        refreshCurrencyLabel();
        refreshAdventurerCards();

        currentNode = expedition.getNode(expedition.startNodeId);
        if (currentNode == null) {
            optionsGrid.getChildren().clear();
            resultLabel.setText("Expedition data error: start node not found.");
            return;
        }
        renderNode(currentNode);
    }

    private void applyExpeditionPay() {
        if (currentExpedition == null) {
            return;
        }
        double payMultiplier = currentExpedition.payMultiplier <= 0 ? 1.0 : currentExpedition.payMultiplier;
        int basePay = Math.round((float) GameManager.getActiveAdventurers().stream()
                .mapToDouble(a -> a.getStat("Pay"))
                .sum());
        int totalPay = (int) Math.ceil(basePay * payMultiplier);
        GameManager.changeCurrency(-totalPay);
        resultLabel.setText("Expedition wages paid: -" + totalPay + " gold.");
    }

    private void renderNode(ExpeditionDefinition.ExpeditionNode node) {
        optionsGrid.getChildren().clear();
        setBackgroundImage(node.backgroundImage);
        promptLabel.setText(node.text == null ? "" : node.text);

        if (node.endExpedition || node.options == null || node.options.isEmpty()) {
            endExpedition("This expedition path has ended.");
            return;
        }

        resetSpinUi();
        refreshAdventurerCards();
        resultLabel.setText("Choose an option and click an adventurer card below to set who acts.");

        for (ExpeditionDefinition.ExpeditionOption option : node.options) {
            optionsGrid.getChildren().add(buildOptionRow(option));
        }
    }

    private void onOptionSelected(ExpeditionDefinition.ExpeditionOption option) {
        if (awaitingContinue) {
            resultLabel.setText("Press Continue to apply the spin result first.");
            return;
        }

        Adventurer actingAdventurer = selectedAdventurer;
        if (actingAdventurer == null) {
            resultLabel.setText("Select an adventurer card with remaining stamina first.");
            return;
        }

        double currentStamina = getCurrentStamina(actingAdventurer);
        if (currentStamina == 0) {
            resultLabel.setText(actingAdventurer.getName() + " does not have enough stamina for that action.");
            return;
        }

        if (currentStamina < option.staminaCost) {
            setCurrentStamina(actingAdventurer, 0);
        }else{
            setCurrentStamina(actingAdventurer, currentStamina - option.staminaCost);
        }
        refreshAdventurerCards();

        if (option.baseSuccessChance < 0) {
            applyOutcome(option, option.success, actingAdventurer, false, 0, 0);
            return;
        }

        double chance = calculateChance(option, actingAdventurer);
        int roll = random.nextInt(100) + 1;
        boolean success = roll <= chance;
        pendingSuccess = success;
        ExpeditionDefinition.ExpeditionOutcome outcome = success ? option.success : option.failure;

        wheelOverlay.setVisible(true);
        wheelOverlay.setManaged(true);
        updateChanceRing(chance);

        pendingOption = option;
        pendingOutcome = outcome;
        pendingActingAdventurer = actingAdventurer;
        pendingChance = chance;
        pendingRoll = roll;

        animateWheel(chance, success, () -> {
            awaitingContinue = true;
            continueRollButton.setVisible(true);
            continueRollButton.setManaged(true);
            rollLabel.setText("Roll: " + roll + (success ? " (SUCCESS)" : " (FAILURE)"));
            resultLabel.setText("Spin finished. Press Continue to apply this outcome.");
        });
    }

    private double calculateChance(ExpeditionDefinition.ExpeditionOption option, Adventurer adventurer) {
        double statValue = adventurer.getStat(option.stat);
        double chance = option.baseSuccessChance + (statValue * option.statWeight);
        int completed = GameManager.getCurrExpedition();
        switch (GameManager.getDifficulty()) {
            case EASY -> chance = chance * (1.0 - (0.0075 * completed));
            case MEDIUM -> chance = chance * (1.0 - (0.015 * completed));
            case HARD -> chance = chance * (1.0 - (0.0225 * completed));
        }
        chance = Math.max(option.minChance, chance);
        chance = Math.min(option.maxChance, chance);
        return chance;
    }

    private void animateWheel(double chance, boolean success, Runnable onComplete) {
        chanceLabel.setText("Success Chance: " + Math.round(chance) + "%");
        rollLabel.setText("Roll: spinning...");

        double successSweep = chance * 3.6;
        double targetBandStart = success ? 0.0 : successSweep;
        double targetBandWidth = success ? successSweep : (360.0 - successSweep);
        double targetInBand = targetBandWidth <= 0.0 ? 0.0 : random.nextDouble() * targetBandWidth;
        double targetDegreesFromTop = targetBandStart + targetInBand;

        double alignRotation = (360.0 - targetDegreesFromTop) % 360.0;
        double spinRotation = (random.nextInt(5) + 5) * 360.0 + alignRotation;

        chanceRingGroup.setRotate(0);

        Bounds bounds = chanceRingGroup.getBoundsInParent();
        double pivotX = bounds.getCenterX();
        double pivotY = bounds.getCenterY();
        
        Rotate rotationPivot = new Rotate(0, pivotX, pivotY);
        chanceRingGroup.getTransforms().clear();
        chanceRingGroup.getTransforms().add(rotationPivot);
        
        RotateTransition rotateTransition = new RotateTransition(Duration.seconds(3.2), chanceRingGroup);
        rotateTransition.setByAngle(spinRotation);
        rotateTransition.setOnFinished(event -> onComplete.run());
        rotateTransition.play();
    }

    private void applyOutcome(
            ExpeditionDefinition.ExpeditionOption option,
            ExpeditionDefinition.ExpeditionOutcome outcome,
            Adventurer actingAdventurer,
            boolean rolled,
            double chance,
            int roll
    ) {
        if (outcome == null) {
            outcome = new ExpeditionDefinition.ExpeditionOutcome();
        }

        if (rolled) {
            totalChoices++;
            if (pendingSuccess) wonChoices++;
        }

        GameManager.changeCurrency(outcome.goldChange);
        if (actingAdventurer != null && Math.abs(outcome.staminaChange) > 0.0001) {
            double newStamina = getCurrentStamina(actingAdventurer) + outcome.staminaChange;
            setCurrentStamina(actingAdventurer, newStamina);
        }

        refreshCurrencyLabel();
        refreshAdventurerCards();

        StringBuilder message = new StringBuilder();
        if (rolled) {
            if (actingAdventurer != null) {
                message.append(actingAdventurer.getName()).append(" rolled ");
            } else {
                message.append("Rolled ");
            }
            message.append(roll).append(" vs ").append(Math.round(chance)).append("% chance. ");
        }
        if (outcome.resultText != null && !outcome.resultText.isBlank()) {
            message.append(outcome.resultText).append(" ");
        }
        if (outcome.goldChange != 0) {
            message.append("Gold ").append(outcome.goldChange > 0 ? "+" : "").append(outcome.goldChange).append(". ");
        }
        if (Math.abs(outcome.staminaChange) > 0.0001) {
            message.append("Stamina ").append(outcome.staminaChange > 0 ? "+" : "").append(outcome.staminaChange).append(". ");
        }
        resultLabel.setText(message.toString().trim());

        if (outcome.endExpedition) {
            endExpedition("This route ended your expedition.");
            return;
        }

        if (!hasUsableAdventurer()) {
            endExpedition("All adventurers are exhausted and must retreat.");
            return;
        }

        String nextNodeId = outcome.nextNodeId != null ? outcome.nextNodeId : option.nextNodeId;
        if (nextNodeId == null || nextNodeId.isBlank()) {
            endExpedition("No further path found. Expedition complete.");
            return;
        }

        ExpeditionDefinition.ExpeditionNode next = currentExpedition.getNode(nextNodeId);
        if (next == null) {
            endExpedition("Expedition data error: next node not found.");
            return;
        }

        currentNode = next;
        renderNode(currentNode);
    }

    private void endExpedition(String summary) {
        if (expeditionEnded) {
            return;
        }
        expeditionEnded = true;
        resetSpinUi();

        // Build stamina snapshot for results screen
        String expName = (currentExpedition != null && currentExpedition.name != null)
                ? currentExpedition.name : "Unknown Expedition";
        int goldChange = GameManager.getCurrency() - startingGold;
        int totalGold = GameManager.getCurrency();

        java.util.Map<Adventurer, double[]> staminaSnapshot = new java.util.LinkedHashMap<>();
        for (Adventurer adv : party) {
            double initial = initialAdventurerStamina.getOrDefault(adv, adv.getStat("Stamina"));
            double remaining = Math.max(0, adventurerStamina.getOrDefault(adv, 0.0));
            staminaSnapshot.put(adv, new double[]{remaining, initial});
        }

        // Store result data before party is shuffled by lockPartyAfterExpedition
        GameManager.setLastExpeditionResult(
                expName, summary, goldChange, totalGold,
                wonChoices, totalChoices,
                party, staminaSnapshot);

        GameManager.markExpeditionCompleted();
        GameManager.lockPartyAfterExpedition();
        GameManager.clearSelectedExpedition();
        GameManager.setShopNeedsReplenishing(true);
        GameManager.setExpeditionOffersNeedRefresh(true);
        HomeScreenManager.addRemovedBackToPurchasable();

        if (GameManager.hasCompletedAllExpeditions()) {
            GameManager.setGameOver(
                    GameOverType.VICTORY,
                    "Victory",
                    "You completed all " + GameManager.getNumExpeditions() + " expeditions and led the guild to victory."
            );
        }

        SceneManager.switchView("expeditionResults.fxml");
    }

    private void setBackgroundImage(String backgroundImage) {
        if (backgroundImage == null || backgroundImage.isBlank()) {
            return;
        }

        try (InputStream stream = GameManager.class.getResourceAsStream("/" + backgroundImage)) {
            if (stream == null) {
                return;
            }
            backgroundImageView.setImage(new Image(stream));
        } catch (IOException ignored) {
        }
    }

    private void refreshCurrencyLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    private void refreshProgressLabel() {
        expeditionProgressLabel.setText("Expedition " + expeditionProgressText);
    }

    private HBox buildOptionRow(ExpeditionDefinition.ExpeditionOption option) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setMinHeight(95);
        row.setPrefHeight(95);
        row.setMaxWidth(Double.MAX_VALUE);
        row.setStyle("-fx-background-color: linear-gradient(to bottom, #8b4513, #5b2c0d);"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 10;"
                + "-fx-cursor: hand;");

        Label optionText = new Label(option.text == null ? "" : option.text);
        optionText.setWrapText(true);
        optionText.setStyle("-fx-text-fill: white; -fx-font-size: 14;");
        optionText.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(optionText, Priority.ALWAYS);

        VBox detailsBox = new VBox(4);
        detailsBox.setPrefWidth(210);
        detailsBox.setMaxWidth(210);
        detailsBox.setStyle("-fx-background-color: rgba(255,255,255,0.12); -fx-background-radius: 8; -fx-padding: 6;");

        String chanceText;
        if (option.baseSuccessChance < 0) {
            chanceText = "Success Chance: Guaranteed";
        } else if (selectedAdventurer == null) {
            chanceText = "Success Chance: Select adventurer";
        } else {
            chanceText = "Success Chance: " + Math.round(calculateChance(option, selectedAdventurer)) + "%";
        }
        Label chanceInfo = new Label(chanceText);
        chanceInfo.setWrapText(true);
        chanceInfo.setStyle("-fx-text-fill: #e6f6ff; -fx-font-size: 12; -fx-font-weight: bold;");

        Label costInfo = new Label("Cost: Stamina -" + String.format("%.1f", option.staminaCost));
        costInfo.setWrapText(true);
        costInfo.setStyle("-fx-text-fill: #ffd166; -fx-font-size: 12;");

        Label gainInfo = new Label("Gain: " + summarisePositive(option.success));
        gainInfo.setWrapText(true);
        gainInfo.setStyle("-fx-text-fill: #76ff9a; -fx-font-size: 12;");

        Label lossInfo = new Label("Loss: " + summariseNegative(option.failure));
        lossInfo.setWrapText(true);
        lossInfo.setStyle("-fx-text-fill: #ff8f8f; -fx-font-size: 12;");

        detailsBox.getChildren().addAll(chanceInfo, costInfo, gainInfo, lossInfo);

        row.getChildren().addAll(optionText, detailsBox);
        row.setOnMouseClicked(event -> onOptionSelected(option));
        return row;
    }

    private String summarisePositive(ExpeditionDefinition.ExpeditionOutcome outcome) {
        if (outcome == null) {
            return "None";
        }
        StringBuilder summary = new StringBuilder();
        if (outcome.goldChange > 0) {
            summary.append("Gold +").append(outcome.goldChange).append(" ");
        }
        if (outcome.staminaChange > 0.0001) {
            summary.append("Stamina +").append(String.format("%.1f", outcome.staminaChange)).append(" ");
        }
        if (summary.isEmpty()) {
            summary.append("None");
        }
        return summary.toString().trim();
    }

    private String summariseNegative(ExpeditionDefinition.ExpeditionOutcome outcome) {
        StringBuilder summary = new StringBuilder();
        if (outcome != null) {
            if (outcome.goldChange < 0) {
                summary.append("Gold ").append(outcome.goldChange).append(" ");
            }
            if (outcome.staminaChange < -0.0001) {
                summary.append("Extra Stamina ").append(String.format("%.1f", outcome.staminaChange)).append(" ");
            }
        }
        if (summary.isEmpty()) {
            summary.append("None");
        }
        return summary.toString().trim();
    }

    private void resetSpinUi() {
        wheelOverlay.setVisible(false);
        wheelOverlay.setManaged(false);
        continueRollButton.setVisible(false);
        chanceLabel.setText("Success Chance: -");
        rollLabel.setText("Roll: -");
        awaitingContinue = false;
        pendingOption = null;
        pendingOutcome = null;
        pendingActingAdventurer = null;
        pendingChance = 0;
        pendingRoll = 0;
    }

    private void refreshAdventurerCards() {
        if (adventurerCardsBox == null) {
            return;
        }

        if (selectedAdventurer != null && !isUsable(selectedAdventurer)) {
            selectedAdventurer = party.stream().filter(this::isUsable).findFirst().orElse(null);
        }

        adventurerCardsBox.getChildren().clear();
        for (Adventurer adventurer : party) {
            double currentStamina = getCurrentStamina(adventurer);
            boolean exhausted = currentStamina <= 0.0001;
            boolean selected = adventurer == selectedAdventurer;

                HBox card = new HBox(10);
                card.setAlignment(Pos.CENTER_LEFT);
                card.setPrefWidth(280);
            card.setStyle(cardStyle(selected, exhausted));

            ImageView portrait = new ImageView(loadAdventurerImage(adventurer));
                portrait.setFitHeight(52);
                portrait.setFitWidth(52);
            portrait.setPreserveRatio(true);

                VBox textColumn = new VBox(3);

            Label name = new Label(adventurer.getName());
                name.setStyle("-fx-text-fill: white; -fx-font-size: 13; -fx-font-weight: bold;");

                Label typeAndPerception = new Label("Type: " + adventurer.getType()
                    + "  |  Perception: " + adventurer.getStat("Perception"));
                typeAndPerception.setStyle("-fx-text-fill: #d6e5fa; -fx-font-size: 11;");

                Label stamina = new Label("Stamina: " + String.format("%.1f", currentStamina)
                    + " / " + String.format("%.1f", adventurer.getStat("Stamina")));
            stamina.setStyle(exhausted
                    ? "-fx-text-fill: #ff8f8f; -fx-font-size: 11; -fx-font-weight: bold;"
                    : "-fx-text-fill: #9effa1; -fx-font-size: 11; -fx-font-weight: bold;");

                textColumn.getChildren().addAll(name, typeAndPerception, stamina);

                card.getChildren().addAll(portrait, textColumn);
            card.setOpacity(exhausted ? 0.55 : 1.0);

            card.setOnMouseClicked(event -> {
                if (expeditionEnded || awaitingContinue || exhausted) {
                    return;
                }
                selectedAdventurer = adventurer;
                if (currentNode != null) {
                    renderNode(currentNode);
                } else {
                    refreshAdventurerCards();
                }
            });

            adventurerCardsBox.getChildren().add(card);
        }

        if (selectedAdventurer != null) {
            resultLabel.setText("Selected adventurer: " + selectedAdventurer.getName());
        }
    }

    private String cardStyle(boolean selected, boolean exhausted) {
        String borderColor = selected ? "#ffd700" : exhausted ? "#ff3d3d" : "#4fc2f7";
        String background = exhausted ? "rgba(120,120,120,0.35)" : "rgba(255,255,255,0.08)";
        return "-fx-background-color: " + background + ";"
                + " -fx-border-color: " + borderColor + ";"
                + " -fx-border-width: 2;"
                + " -fx-border-radius: 10;"
                + " -fx-background-radius: 10;"
                + " -fx-padding: 8;"
                + " -fx-cursor: hand;";
    }

    private Image loadAdventurerImage(Adventurer adventurer) {
        String fileName = adventurer.getName().toLowerCase().replaceAll(" ", "") + ".png";
        String fallback = "/Images/blank.png";
        try (InputStream stream = GameManager.class.getResourceAsStream("/Images/" + fileName)) {
            if (stream != null) {
                return new Image(stream);
            }
        } catch (IOException ignored) {
        }

        try (InputStream stream = GameManager.class.getResourceAsStream(fallback)) {
            if (stream != null) {
                return new Image(stream);
            }
        } catch (IOException ignored) {
        }
        return null;
    }

    private double getCurrentStamina(Adventurer adventurer) {
        return adventurerStamina.getOrDefault(adventurer, 0.0);
    }

    private void setCurrentStamina(Adventurer adventurer, double stamina) {
        adventurerStamina.put(adventurer, Math.max(0, stamina));
    }

    private boolean isUsable(Adventurer adventurer) {
        return getCurrentStamina(adventurer) > 0.0001;
    }

    private boolean hasUsableAdventurer() {
        return party.stream().anyMatch(this::isUsable);
    }

    private void updateChanceRing(double chance) {
        double clampedChance = Math.max(0, Math.min(100, chance));
        double successSweep = clampedChance * 3.6;
        successArc.setStartAngle(90);
        successArc.setLength(-successSweep);
        failureArc.setStartAngle(90 - successSweep);
        failureArc.setLength(-(360 - successSweep));
    }

    @FXML
    public void onContinueAfterRoll() {
        if (!awaitingContinue || pendingOption == null || pendingOutcome == null) {
            return;
        }

        awaitingContinue = false;
        continueRollButton.setVisible(false);

        applyOutcome(
            pendingOption,
            pendingOutcome,
            pendingActingAdventurer,
            true,
            pendingChance,
            pendingRoll
        );

        pendingOption = null;
        pendingOutcome = null;
        pendingActingAdventurer = null;
        pendingChance = 0;
        pendingRoll = 0;
    }

    @FXML
    public void onReturnHome() {
        if (!expeditionEnded) {
            resultLabel.setText("You cannot leave until the selected expedition is finished.");
            return;
        }
        SceneManager.switchView("homeScreen.fxml");
    }
}
