package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpeditionSelectionManagerTest {

    private List<ExpeditionDefinition> allExpeditions;

    @BeforeEach
    void resetGameManager() {
        GameManager.setCurrency(0);
        GameManager.getAdventurers().clear();
        GameManager.getActiveAdventurers().clear();
        allExpeditions = ExpeditionLoader.loadAllExpeditions();
    }

    @Test
    void shouldReturnSumOfAdventurerPay() {
        for (int i = 0; i<5; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        assertEquals(25, ExpeditionSelectionManager.getBaseAdventurerPay());
    }
    @Test
    void shouldReturnSumOfAdventurerPayNull() {
        assertEquals(0, ExpeditionSelectionManager.getBaseAdventurerPay());
    }

    @Test
    void shouldReturnFalseOnNullExpedition() {
        assertFalse(ExpeditionSelectionManager.applyExpeditionPay(null));
    }

    @Test
    void shouldReturnFalseOnNotEnoughGold() {
        ExpeditionDefinition expeditionDefinition = allExpeditions.getFirst();
        GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        assertFalse(ExpeditionSelectionManager.applyExpeditionPay(expeditionDefinition));
    }

    @Test
    void shouldReturnTrueOnEnoughGold() {
        ExpeditionDefinition expeditionDefinition = allExpeditions.get(8); // sunken ruins, no extra pay multiplier
        GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        GameManager.changeCurrency(6);
        assertTrue(ExpeditionSelectionManager.applyExpeditionPay(expeditionDefinition));
    }

    @Test
    void shouldReturnThreeExpeditions() {
        ExpeditionSelectionManager.loadThreeRandomExpeditions();
        assertNotNull(GameManager.getCachedExpeditionOffers());
        assertFalse(GameManager.expeditionOffersNeedRefresh());
    }
    @Test
    void shouldReturnUniqueExpeditions() {
        ExpeditionSelectionManager.loadThreeRandomExpeditions();
        assertNotNull(GameManager.getCachedExpeditionOffers().get(0));
        assertNotNull(GameManager.getCachedExpeditionOffers().get(1));
        assertNotNull(GameManager.getCachedExpeditionOffers().get(2));
        assertNotEquals(
                GameManager.getCachedExpeditionOffers().get(0),
                GameManager.getCachedExpeditionOffers().get(1));
        assertNotEquals(
                GameManager.getCachedExpeditionOffers().get(1),
                GameManager.getCachedExpeditionOffers().get(2));
        assertNotEquals(
                GameManager.getCachedExpeditionOffers().get(2),
                GameManager.getCachedExpeditionOffers().get(0));
    }

}