package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class GameManagerTest {

    /**
     * Fills {@code GameManager} with <b>Man</b> adventurers
     * @param size number of adventurers to put in Guild
     * @return last adventurer put into Guild
     */
    Adventurer addAdventurers(int size) {
        for (int i = 0; i < size - 1; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        Adventurer adventurer = AdventurerTypes.getAdventurerByName("Man");
        GameManager.addAdventurerToGuild(adventurer);
        return adventurer;
    }

    Adventurer addAdventurersToBench(int size) {
        if (size > 5) {
            throw new IllegalArgumentException("Number of bench adventurers cannot be greater than 5");
        }
        Adventurer adventurer1 = addAdventurers(size);
        for (Adventurer adventurer : GameManager.getActiveAdventurers()) {
            GameManager.swapAdventurer(adventurer);
        }
        return adventurer1;
    }

    @BeforeEach
    void resetGameManager() {
        GameManager.setCurrency(0);
        GameManager.getAdventurers().clear();
        GameManager.getActiveAdventurers().clear();
        GameManager.getInventory().clear();
        GameManager.setNumExpeditions(5);
    }

    @Test
    void shouldReturnFormattedGuild1() {
        assertEquals("""
                        Guild Name: null\
                        
                        All Adventurers: []\
                        
                        Active Adventurers: []""", GameManager.guildToString());

    }
    @Test
    void shouldReturnFormattedGuild2() {
        GameManager.setGuildName("NAME");
        Adventurer adventurer = AdventurerTypes.getAdventurerByName("Man");
        GameManager.addAdventurerToGuild(adventurer);
        assertEquals("""
                        Guild Name: NAME\
                        
                        All Adventurers: [Adventurer: Man]\
                        
                        Active Adventurers: [Adventurer: Man]""", GameManager.guildToString());

    }

    @Test
    void shouldNotReturnNegativeCurrencySet() {
        assertThrows(IllegalArgumentException.class, () -> {
            GameManager.setCurrency(-1);
        });
    }
    @Test
    void shouldReturnPositiveCurrencySet() {
        GameManager.setCurrency(1);
        assertEquals(1, GameManager.getCurrency());
    }
    @Test
    void shouldNotReturnNegativeCurrencyChange() {
        assertThrows(IllegalArgumentException.class, () -> {
            GameManager.changeCurrency(-1);
        });
    }
    @Test
    void shouldReturnPositiveCurrencyChange() {
        GameManager.changeCurrency(1);
        assertEquals(1, GameManager.getCurrency());
    }
    @Test
    void shouldReturnZeroCurrencyChange() {
        GameManager.changeCurrency(0);
        assertEquals(0, GameManager.getCurrency());
    }

    @Test
    void shouldNotReturnLessThanFiveExpeditionsSet() {
        assertThrows(IllegalArgumentException.class, () -> {
            GameManager.setNumExpeditions(4);
        });
    }
    @Test
    void shouldReturnForGTEFiveExpeditionsSet() {
        GameManager.setNumExpeditions(5);
        assertEquals(5, GameManager.getNumExpeditions());
    }

    @Test
    void shouldReturnNextExpedition() {
        GameManager.setNumExpeditions(5);
        assertEquals(1, GameManager.getUpcomingExpeditionNumber());
    }
    @Test
    void shouldReturnMaxExpedition() {
        GameManager.setNumExpeditions(5);
        GameManager.markExpeditionCompleted();
        GameManager.markExpeditionCompleted();
        GameManager.markExpeditionCompleted();
        GameManager.markExpeditionCompleted(); // completed 4 expeditions
        assertEquals(5, GameManager.getUpcomingExpeditionNumber());
        GameManager.markExpeditionCompleted(); // complete 5 expeditions
        assertEquals(5, GameManager.getUpcomingExpeditionNumber());
    }

    @Test
    void shouldAddAdventurerToActiveIfSpace1() {
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("Man");
        GameManager.addAdventurerToGuild(adventurer1);
        assertEquals(adventurer1, GameManager.getActiveAdventurers().getFirst());
        assertEquals(adventurer1, GameManager.getAdventurers().getFirst());
    }
    @Test
    void shouldAddAdventurerToActiveIfSpace2() {
        addAdventurers(4);
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertEquals(adventurer1, GameManager.getActiveAdventurers().getLast());
        assertEquals(adventurer1, GameManager.getAdventurers().getLast());
    }
    @Test
    void shouldAddAdventurerToBenchIfNoSpace() {
        addAdventurers(5);
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer1));
        assertTrue(GameManager.getAdventurers().contains(adventurer1));
    }
    @Test
    void shouldNotAddAdventurerToGuildIfNoSpace() {
        addAdventurers(10);
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer1));
        assertFalse(GameManager.getAdventurers().contains(adventurer1));
    }
    @Test
    void shouldReturnTrueIfAdventurerAdded() {
        assertTrue(GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("FishMan")));
    }
    @Test
    void shouldReturnFalseIfAdventurerNotAdded() {
        addAdventurers(10);
        assertFalse(GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("FishMan")));
    }

    @Test
    void shouldSellAdventurer() {
        Adventurer adventurer1 = addAdventurers(2);
        assertTrue(GameManager.sellAdventurerFromGuild(adventurer1));
        assertFalse(GameManager.getAdventurers().contains(adventurer1));
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer1));
    }
    @Test
    void shouldNotSellAdventurer() {
        Adventurer adventurer1 = addAdventurers(1);
        assertFalse(GameManager.sellAdventurerFromGuild(adventurer1));
        assertTrue(GameManager.getAdventurers().contains(adventurer1));
        assertTrue(GameManager.getActiveAdventurers().contains(adventurer1));
    }
    @Test
    void shouldNotSellAdventurerError() {
        addAdventurers(10);
        Adventurer adventurer2 = AdventurerTypes.getAdventurerByName("FishMan");
        assertThrows(IllegalArgumentException.class, () -> GameManager.sellAdventurerFromGuild(adventurer2));
    }
    @Test
    void shouldGetGoldFromSellingAdventurer() {
        Adventurer adventurer = addAdventurers(10);
        int initialCurrency = GameManager.getCurrency();
        assertTrue(GameManager.sellAdventurerFromGuild(adventurer));
        assertEquals(
                initialCurrency + (int) Math.floor(adventurer.getStat("Hiring Cost") * 0.5),
                GameManager.getCurrency());
    }
    @Test
    void shouldAddAdventurerItemBackToInventory() {
        Adventurer adventurer = addAdventurers(10);
        assertEquals(0, GameManager.getInventory().size());
        assertTrue(GameManager.sellAdventurerFromGuild(adventurer));
        assertEquals(0, GameManager.getInventory().size());
    }
    @Test
    void shouldAddNoItemBackToInventoryWhenNoneAttached() {
        Adventurer adventurer = addAdventurers(10);
        adventurer.attachItem(ItemTypes.getItemByName("Jandals"));
        assertEquals(0, GameManager.getInventory().size());
        assertTrue(GameManager.sellAdventurerFromGuild(adventurer));
        assertEquals(1, GameManager.getInventory().size());
    }

    @Test
    void shouldSwapAdventurerWhenSpaceInActive() {
        Adventurer adventurer = addAdventurersToBench(1);
        GameManager.swapAdventurer(adventurer);
        assertTrue(GameManager.getActiveAdventurers().contains(adventurer));
        assertTrue(GameManager.getAdventurers().contains(adventurer));
    }
    @Test
    void shouldSwapAdventurerWhenSpaceInBench() {
        Adventurer adventurer = addAdventurers(2);
        GameManager.swapAdventurer(adventurer);
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer));
        assertTrue(GameManager.getAdventurers().contains(adventurer));
    }
    @Test
    void shouldNotSwapAdventurerWhenOnlyActive() {
        Adventurer adventurer = addAdventurers(1);
        GameManager.swapAdventurer(adventurer);
        assertTrue(GameManager.getActiveAdventurers().contains(adventurer));
        assertTrue(GameManager.getAdventurers().contains(adventurer));
    }
//    @Test
//    void shouldWaitForAdventurerToSwapWithSelected() {
//        Adventurer adventurer = addAdventurers(10);
//        GameManager.swapAdventurer(adventurer);
//        assertEquals("THE ADVENTURER TO BE SWAPPED", adventurer);
//    }

    @Test
    void shouldAlwaysLeaveMaxFiveAdventurersActiveAndBench() {
        addAdventurers(10);
        GameManager.lockPartyAfterExpedition();
        assertEquals(5, GameManager.getActiveAdventurers().size());
        assertEquals(10, GameManager.getAdventurers().size());
    }
    @Test
    void shouldLeaveActiveEmptyIfAllExhausted() {
        Adventurer adventurer = addAdventurers(1);
        GameManager.lockPartyAfterExpedition();
        assertEquals(0, GameManager.getActiveAdventurers().size());
        assertTrue(GameManager.getAdventurers().contains(adventurer));
    }
    @Test
    void shouldHaveAllBenchAdventurersLocked() {
        Adventurer adventurer = addAdventurers(1);
        GameManager.lockPartyAfterExpedition();
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer));
        assertTrue(GameManager.getAdventurers().contains(adventurer));
        assertTrue(adventurer.isLocked());
    }

    @Test
    void shouldSetLastExpeditionResult() {
        Adventurer adventurer = addAdventurers(1);
        double[] fullStamina = new double[]{adventurer.getStat("Stamina"), adventurer.getStat("Stamina")};
        GameManager.setLastExpeditionResult(
                "Expedition Name",
                "Expedition Summary",
                10,
                20,
                4,
                5,
                GameManager.getActiveAdventurers(),
                Map.of(GameManager.getActiveAdventurers().getFirst(), fullStamina)
                );
        assertEquals("Expedition Name", GameManager.getLastExpeditionName());
        assertEquals("Expedition Summary", GameManager.getLastExpeditionSummary());
        assertEquals(10, GameManager.getLastGoldChange());
        assertEquals(20, GameManager.getLastTotalGold());
        assertEquals(4, GameManager.getLastWonChoices());
        assertEquals(5, GameManager.getLastTotalChoices());
        assertTrue(GameManager.getLastParty().contains(adventurer));
        assertTrue(GameManager.getLastAdventurerStaminas().containsKey(adventurer));
        assertTrue(Arrays.equals(GameManager.getLastAdventurerStaminas().get(adventurer), fullStamina));
    }
    @Test
    void shouldSetEmptyLastExpeditionResult() {
        GameManager.setLastExpeditionResult(
                null,
                null,
                0,
                0,
                0,
                0,
                List.of(),
                Map.of()
                );
        assertEquals("", GameManager.getLastExpeditionName());
        assertEquals("", GameManager.getLastExpeditionSummary());
        assertEquals(0, GameManager.getLastGoldChange());
        assertEquals(0, GameManager.getLastTotalGold());
        assertEquals(0, GameManager.getLastWonChoices());
        assertEquals(0, GameManager.getLastTotalChoices());
        assertTrue(GameManager.getLastParty().isEmpty());
        assertTrue(GameManager.getLastAdventurerStaminas().isEmpty());
    }

    @Test
    void shouldIncrementExpeditionNumber() {
        assertEquals(0, GameManager.getCurrExpedition());
        GameManager.markExpeditionCompleted();
        assertEquals(1, GameManager.getCurrExpedition());
    }
    @Test
    void shouldNotIncrementExpeditionNumber() {
        for (int i = 0; i < 5; i++) {
            GameManager.markExpeditionCompleted();
        }
        int expeditionNumberInitial = GameManager.getCurrExpedition();
        GameManager.markExpeditionCompleted();
        assertEquals(expeditionNumberInitial, GameManager.getCurrExpedition());
    }

    @Test
    void shouldReturnCompletedAll() {
        for (int i = 0; i < 5; i++) {
            GameManager.markExpeditionCompleted();
        }
        assertTrue(GameManager.hasCompletedAllExpeditions());
    }
    @Test
    void shouldNotReturnCompletedAll() {
        for (int i = 0; i < 4; i++) {
            GameManager.markExpeditionCompleted();
        }
        assertFalse(GameManager.hasCompletedAllExpeditions());
    }

    @Test
    void shouldSetGameOver() {
        GameManager.setGameOver(
                GameManager.GameOverType.VICTORY,
                "YOU WIN",
                "Congratulations!"
        );
        assertEquals(GameManager.GameOverType.VICTORY, GameManager.getGameOverType());
        assertEquals("YOU WIN", GameManager.getGameOverTitle());
        assertEquals("Congratulations!", GameManager.getGameOverMessage());
    }
    @Test
    void shouldSetGameOverWhenBlank() {
        GameManager.setGameOver(
                GameManager.GameOverType.FORFEIT,
                null,
                null
        );
        assertEquals(GameManager.GameOverType.FORFEIT, GameManager.getGameOverType());
        assertEquals("Game Over", GameManager.getGameOverTitle());
        assertEquals("Your run has ended.", GameManager.getGameOverMessage());
    }
    @Test
    void shouldClearGameOver() {
        GameManager.setGameOver(
                GameManager.GameOverType.VICTORY,
                "YOU WIN",
                "Congratulations!"
        );
        GameManager.clearGameOver();
        assertNull(GameManager.getGameOverType());
        assertEquals("Game Over", GameManager.getGameOverTitle());
        assertEquals("Your run has ended.", GameManager.getGameOverMessage());
    }

    @Test
    void shouldResetGameSession() {
        GameManager.resetGameSession();
        assertNull(GameManager.getDifficulty());
        assertEquals(0, GameManager.getNumExpeditions());
        assertEquals(0, GameManager.getCurrExpedition());
        assertEquals(0, GameManager.getCurrency());
        assertNull(GameManager.getGuildName());
        assertTrue(GameManager.shopNeedsReplenishing());
        assertTrue(GameManager.expeditionOffersNeedRefresh());
        assertNull(GameManager.getSelectedExpedition());
        assertTrue(GameManager.getCachedExpeditionOffers().isEmpty());
        assertNull(GameManager.getGameOverType());
        assertEquals("Game Over", GameManager.getGameOverTitle());
        assertEquals("Your run has ended.", GameManager.getGameOverMessage());
        assertTrue(GameManager.getAdventurers().isEmpty());
        assertTrue(GameManager.getActiveAdventurers().isEmpty());
        assertTrue(GameManager.getInventory().isEmpty());
    }





}