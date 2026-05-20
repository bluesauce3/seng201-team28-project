package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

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
        adventurer.insertItem(ItemTypes.getItemByName("Jandals"));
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

}