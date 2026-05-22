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

/**
 * Controller for the expedition selection screen.
 */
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
    @FXML private Label expeditionProgressLabel;
    @FXML private Label statusLabel;
    @FXML private Button startButton;

    private List<VBox> expeditionCards;

    /**
     * Loads all expedition cards and displays details
     */
    @FXML
    public void initialize() {
        expeditionCards = List.of(expeditionCard1, expeditionCard2, expeditionCard3);
        refreshCurrencyLabel();
        refreshProgressLabel();
        loadOrReuseExpeditionOffers();
        if (getSelectedExpedition() == null) {
            statusLabel.setText("Pick one contract. You cannot leave until it ends.");
        }
    }

    /**
     * Replenished the expeditions that can be chosen
     */
    private void loadOrReuseExpeditionOffers() {
        List<ExpeditionDefinition> cachedOffers = GameManager.getCachedExpeditionOffers();
        if (!GameManager.expeditionOffersNeedRefresh() && !cachedOffers.isEmpty()) {
            setOfferedExpeditions(cachedOffers);
            showOfferedExpeditions();
            return;
        }
        loadExpeditionOffers();
    }

    /**
     * Refreshes the currency label.
     */
    private void refreshCurrencyLabel() {
        goldLabel.setText("Gold: " + GameManager.getCurrency());
    }

    /**
     * Refreshes the expedition progress label.
     */
    private void refreshProgressLabel() {
        expeditionProgressLabel.setText("Expedition: " + GameManager.getCurrentExpeditionProgressText());
    }

    /**
     * Loads the expedition offers.
     */
    private void loadExpeditionOffers() {
        loadThreeRandomExpeditions();
        showOfferedExpeditions();
    }

    /**
     * Displays the offered expeditions.
     */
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

    /**
     * Fills the expedition card with expedition details.
     * @param card the VBox container for the expedition
     * @param expedition the expedition to display
     */
    @FXML
    private void populateCard(VBox card, ExpeditionDefinition expedition) {
        String name = expedition.name == null ? "Unnamed Expedition" : expedition.name;
        String desc = expedition.description == null ? "" : expedition.description;
        String events = "Min Events: " + Math.max(5, expedition.minimumEvents);
        double payMultiplier = expedition.payMultiplier <= 0 ? 1.0 : expedition.payMultiplier;
        String payLabel = "Cost to Start: " + (int) Math.ceil(getBaseAdventurerPay() * payMultiplier) + "g (This is based on your active adventurers' pay)";

        List<String> labelData = List.of(name, desc, events, payLabel);

        List<Node> labels = card.getChildren();
        for (int i = 0; i < labelData.size(); i++) {
            ((Label) labels.get(i)).setText(labelData.get(i));
        }
    }

    /**
     * Selects the expedition clicked
     * @param event the mouse click event
     */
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

    /**
     * Sets the border of the selected expedition card
     */
    @FXML
    private void setSelectedBorder(VBox clickedCard) {
        clickedCard.setStyle(clickedCard.getStyle() + "; -fx-border-color: #ffd700; -fx-border-width: 3;");
    }

    /**
     * Resets card borders
     */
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

    /**
     * Try load the expedition in {@code expeditionGameplay.fxml}.
     */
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

    /**
     * Returns to the home screen
     */
    @FXML
    @SuppressWarnings("unused")
    private void onReturnHome() {
        SceneManager.switchView("homeScreen.fxml");
    }
}
