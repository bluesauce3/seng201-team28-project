package nz.ac.uclive.seng201_project.controllers;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import nz.ac.uclive.seng201_project.ExpeditionDefinition;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.applyExpeditionPay;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.getBaseAdventurerPay;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.getOfferedExpeditions;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.getSelectedExpedition;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.loadThreeRandomExpeditions;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.setOfferedExpeditions;
import static nz.ac.uclive.seng201_project.ExpeditionSelectionManager.setSelectedExpedition;
import nz.ac.uclive.seng201_project.GameManager;
import nz.ac.uclive.seng201_project.SceneManager;

public class ExpeditionSelectionController {
    @FXML private VBox expeditionCard1;
    @FXML private Label expeditionName1;
    @FXML private Label expeditionDesc1;
    @FXML private Label expeditionEvents1;
    @FXML private Label expeditionPay1;

    @FXML private VBox expeditionCard2;
    @FXML private Label expeditionName2;
    @FXML private Label expeditionDesc2;
    @FXML private Label expeditionEvents2;
    @FXML private Label expeditionPay2;

    @FXML private VBox expeditionCard3;
    @FXML private Label expeditionName3;
    @FXML private Label expeditionDesc3;
    @FXML private Label expeditionEvents3;
    @FXML private Label expeditionPay3;

    @FXML private Label goldLabel;
    @FXML private Label adventurerPayLabel;
    @FXML private Label expeditionProgressLabel;
    @FXML private Label statusLabel;
    @FXML private Button startButton;

    private List<VBox> expeditionCards;

    @FXML
    public void initialize() {
        expeditionCards = List.of(expeditionCard1, expeditionCard2, expeditionCard3);
        refreshCurrencyLabel();
        refreshProgressLabel();
        loadOrReuseExpeditionOffers();
        adventurerPayLabel.setText("Base Adventurer Pay: " + getBaseAdventurerPay());
        if (getSelectedExpedition() == null) {
            statusLabel.setText("Pick one contract. You cannot leave until it ends.");
        }
    }

    private void loadOrReuseExpeditionOffers() {
        List<ExpeditionDefinition> cachedOffers = GameManager.getCachedExpeditionOffers();
        if (!GameManager.expeditionOffersNeedRefresh() && !cachedOffers.isEmpty()) {
            setOfferedExpeditions(cachedOffers);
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
        loadThreeRandomExpeditions();
        showOfferedExpeditions();
    }

    @FXML
    private void showOfferedExpeditions() {
        for (int i = 0; i < expeditionCards.size(); i++) {
            VBox card = expeditionCards.get(i);
            if (i < getOfferedExpeditions().size()) {
                populateCard(card, getOfferedExpeditions().get(i));
                card.setDisable(false);
                card.setVisible(true);
                card.setManaged(true);
            } else {
                card.setVisible(false);
                card.setManaged(false);
            }
        }

        if (!getOfferedExpeditions().isEmpty()) {
            setSelectedExpedition(getOfferedExpeditions().getFirst());
            resetCardBorders();
            expeditionCards.getFirst().setStyle(expeditionCards.getFirst().getStyle()
                    + "; -fx-border-color: #ffd700; -fx-border-width: 3;");
            statusLabel.setText("Selected: " + getSelectedExpedition().name + ". Press Start Expedition.");
            startButton.setDisable(false);
        }
    }

    @FXML
    private void populateCard(VBox card, ExpeditionDefinition expedition) {
        String name = expedition.name == null ? "Unnamed Expedition" : expedition.name;
        String desc = expedition.description == null ? "" : expedition.description;
        String events = "Min Events: " + Math.max(5, expedition.minimumEvents);
        double payMultiplier = expedition.payMultiplier <= 0 ? 1.0 : expedition.payMultiplier;
        String payLabel = "Cost to Start: " + String.format(
                "%.0f", getBaseAdventurerPay() * payMultiplier) + "g";

        List<String> labelData = List.of(name, desc, events, payLabel);

        List<Node> labels = card.getChildren();
        for (int i = 0; i < labelData.size(); i++) {
            ((Label) labels.get(i)).setText(labelData.get(i));
        }
    }

    @FXML
    @SuppressWarnings("unused")
    private void onExpeditionClicked(MouseEvent event) {
        System.out.println("Clicked on " + getSelectedExpedition().name);
        VBox clickedCard = null;
        Object target = event.getTarget();
        if (target instanceof VBox box && expeditionCards.contains(box)) { // if label clicked, find parent VBox card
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
        if (index < 0 || getOfferedExpeditions() == null || index >= getOfferedExpeditions().size()) {
            return;
        }

        setSelectedExpedition(getOfferedExpeditions().get(index));
        resetCardBorders();
        setSelectedBorder(clickedCard);
        statusLabel.setText("Selected: " + getSelectedExpedition().name + ". Press Start Expedition.");
    }

    @FXML
    private void setSelectedBorder(VBox clickedCard) {
        clickedCard.setStyle(clickedCard.getStyle() + "; -fx-border-color: #ffd700; -fx-border-width: 3;");
    }

    @FXML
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
        if (getSelectedExpedition() == null) {
            statusLabel.setText("Select a contract first.");
            return;
        }else if (!applyExpeditionPay(getSelectedExpedition())){
            statusLabel.setText("Not enough currency to start this expedition. Try selling some items/adventurers, transferring adventurers to the bench, or picking a different expedition.");
            return;
        }
        refreshCurrencyLabel();
        GameManager.setSelectedExpedition(getSelectedExpedition());
        SceneManager.switchView("expeditionGameplay.fxml");
    }

    @FXML
    @SuppressWarnings("unused")
    private void onReturnHome() {
        SceneManager.switchView("homeScreen.fxml");
    }
}
