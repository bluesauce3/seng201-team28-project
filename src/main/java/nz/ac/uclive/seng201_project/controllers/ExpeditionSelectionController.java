package nz.ac.uclive.seng201_project.controllers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.ExpeditionDefinition;
import nz.ac.uclive.seng201_project.ExpeditionLoader;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class ExpeditionSelectionController {
    @FXML private VBox expeditionCard1;
    @FXML private VBox expeditionCard2;
    @FXML private VBox expeditionCard3;
    @FXML private Label goldLabel;
    @FXML private Label adventurerPayLabel;
    @FXML private Label expeditionProgressLabel;
    @FXML private Label statusLabel;
    @FXML private Button startButton;

    private final Random random = new Random();
    private List<VBox> expeditionCards;
    private List<ExpeditionDefinition> offeredExpeditions;
    private ExpeditionDefinition selectedExpedition;

    @FXML
    public void initialize() {
        expeditionCards = List.of(expeditionCard1, expeditionCard2, expeditionCard3);
        refreshCurrencyLabel();
        refreshProgressLabel();
        loadOrReuseExpeditionOffers();
        adventurerPayLabel.setText("Base Adventurer Pay: " + getBaseAdventurerPay());
        if (selectedExpedition == null) {
            statusLabel.setText("Pick one contract. You cannot leave until it ends.");
        }
    }

    private void loadOrReuseExpeditionOffers() {
        List<ExpeditionDefinition> cachedOffers = GameManager.getCachedExpeditionOffers();
        if (!GameManager.expeditionOffersNeedRefresh() && !cachedOffers.isEmpty()) {
            offeredExpeditions = cachedOffers;
            showOfferedExpeditions();
            return;
        }
        loadExpeditionOffers();
    }

    private void refreshCurrencyLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    private void refreshProgressLabel() {
        expeditionProgressLabel.setText("Expedition: " + GameManager.getCurrentExpeditionProgressText());
    }

    private void loadExpeditionOffers() {
        List<ExpeditionDefinition> allExpeditions = ExpeditionLoader.loadAllExpeditions();
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            statusLabel.setText("No expedition files found in /jsons/expeditions.");
            startButton.setDisable(true);
            return;
        }

        List<ExpeditionDefinition> pool = new ArrayList<>(allExpeditions);
        Collections.shuffle(pool, random);
        offeredExpeditions = new ArrayList<>(pool.subList(0, Math.min(3, pool.size())));
        GameManager.setCachedExpeditionOffers(offeredExpeditions);
        GameManager.setExpeditionOffersNeedRefresh(false);
        showOfferedExpeditions();
    }

    private void showOfferedExpeditions() {
        for (int i = 0; i < expeditionCards.size(); i++) {
            VBox card = expeditionCards.get(i);
            if (i < offeredExpeditions.size()) {
                populateCard(card, offeredExpeditions.get(i));
                card.setDisable(false);
                card.setVisible(true);
                card.setManaged(true);
            } else {
                card.setVisible(false);
                card.setManaged(false);
            }
        }

        if (!offeredExpeditions.isEmpty()) {
            selectedExpedition = offeredExpeditions.getFirst();
            resetCardBorders();
            expeditionCards.getFirst().setStyle(expeditionCards.getFirst().getStyle()
                    + "; -fx-border-color: #ffd700; -fx-border-width: 3;");
            statusLabel.setText("Selected: " + selectedExpedition.name + ". Press Start Expedition.");
            startButton.setDisable(false);
        }
    }

    private void populateCard(VBox card, ExpeditionDefinition expedition) {
        card.getChildren().clear();

        Label name = new Label(expedition.name == null ? "Unnamed Expedition" : expedition.name);
        name.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: white;");
        name.setWrapText(true);

        Label desc = new Label(expedition.description == null ? "" : expedition.description);
        desc.setStyle("-fx-font-size: 14; -fx-text-fill: #d4e6f8;");
        desc.setWrapText(true);

        Label events = new Label("Min Events: " + Math.max(5, expedition.minimumEvents));
        events.setStyle("-fx-font-size: 13; -fx-text-fill: #9effa1;");

        double pay = expedition.payMultiplier <= 0 ? 1.0 : expedition.payMultiplier;
        Label payLabel = new Label("Pay Multiplier: x" + String.format("%.2f", pay));
        payLabel.setStyle("-fx-font-size: 13; -fx-text-fill: #ffd166;");

        Label lockIn = new Label("Lock-in contract: no early return.");
        lockIn.setStyle("-fx-font-size: 12; -fx-text-fill: #ffb3b3;");

        card.getChildren().addAll(name, desc, events, payLabel, lockIn);
    }

    @FXML
    @SuppressWarnings("unused")
    private void onExpeditionClicked(MouseEvent event) {
        VBox clickedCard = null;
        Object target = event.getTarget();
        if (target instanceof VBox box && expeditionCards.contains(box)) {
            clickedCard = box;
        } else if (target instanceof Node node) {
            Node current = node;
            while (current != null) {
                if (current instanceof VBox box && expeditionCards.contains(box)) {
                    clickedCard = box;
                    break;
                }
                current = current.getParent();
            }
        }
        if (clickedCard == null) {
            return;
        }

        int index = expeditionCards.indexOf(clickedCard);
        if (index < 0 || offeredExpeditions == null || index >= offeredExpeditions.size()) {
            return;
        }

        selectedExpedition = offeredExpeditions.get(index);
        resetCardBorders();
        clickedCard.setStyle(clickedCard.getStyle() + "; -fx-border-color: #ffd700; -fx-border-width: 3;");
        statusLabel.setText("Selected: " + selectedExpedition.name + ". Press Start Expedition.");
    }

    private void resetCardBorders() {
        for (VBox card : expeditionCards) {
            card.setStyle("-fx-background-color: rgba(255,255,255,0.06);"
                    + " -fx-border-color: #4fc2f7;"
                    + " -fx-border-width: 2;"
                    + " -fx-border-radius: 12;"
                    + " -fx-background-radius: 12;"
                    + " -fx-padding: 16;"
                    + " -fx-cursor: hand;");
        }
    }

    @FXML
    @SuppressWarnings("unused")
    private void onStartExpedition() {
        if (selectedExpedition == null) {
            statusLabel.setText("Select a contract first.");
            return;
        }else if (!applyExpeditionPay(selectedExpedition)){
            statusLabel.setText("Not enough currency to start this expedition. Try selling some items/adventurers, transferring adventurers to the bench, or picking a different expedition.");
            return;
        }
        refreshCurrencyLabel();
        GameManager.setSelectedExpedition(selectedExpedition);
        SceneManager.switchView("expeditionGameplay.fxml");
    }

    private boolean applyExpeditionPay(ExpeditionDefinition currentExpedition) {
        if (currentExpedition == null) {
            return false;
        }
        double payMultiplier = currentExpedition.payMultiplier <= 0 ? 1.0 : currentExpedition.payMultiplier;
        int basePay = getBaseAdventurerPay();
        int totalPay = (int) Math.ceil(basePay * payMultiplier);
        if (GameManager.getCurrency() < totalPay) {
            return false;
        }
        GameManager.changeCurrency(-totalPay);
        return true;
    }

    public int getBaseAdventurerPay() {
        System.out.println(GameManager.getActiveAdventurers());
        return Math.round((float) GameManager.getActiveAdventurers().stream()
                .mapToDouble(a -> a.getStat("Pay"))
                .sum());
    }

    @FXML
    @SuppressWarnings("unused")
    private void onReturnHome() {
        SceneManager.switchView("homeScreen.fxml");
    }
}
