package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class GameManagerTest {

    @BeforeEach
    void resetGameManager() {
        GameManager.setCurrency(0);
        GameManager.getAdventurers().clear();
        GameManager.getActiveAdventurers().clear();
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
        for (int i = 0; i < 4; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertEquals(adventurer1, GameManager.getActiveAdventurers().getLast());
        assertEquals(adventurer1, GameManager.getAdventurers().getLast());
    }
    @Test
    void shouldAddAdventurerToBenchIfNoSpace() {
        for (int i = 0; i < 5; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer1));
        assertTrue(GameManager.getAdventurers().contains(adventurer1));
    }
    @Test
    void shouldNotAddAdventurerToGuildIfNoSpace() {
        for (int i = 0; i < 10; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        GameManager.addAdventurerToGuild(adventurer1);
        assertFalse(GameManager.getActiveAdventurers().contains(adventurer1));
        assertFalse(GameManager.getAdventurers().contains(adventurer1));
    }
    @Test
    void shouldReturnTrueIfAdventurerAdded1() {
        Adventurer adventurer1 = AdventurerTypes.getAdventurerByName("FishMan");
        assertTrue(GameManager.addAdventurerToGuild(adventurer1));
    }
    @Test
    void shouldReturnTrueIfAdventurerAdded2() {
        for (int i = 0; i < 9; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        assertTrue(GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("FishMan")));
    }
    @Test
    void shouldReturnFalseIfAdventurerNotAdded() {
        for (int i = 0; i < 10; i++) {
            GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("Man"));
        }
        assertFalse(GameManager.addAdventurerToGuild(AdventurerTypes.getAdventurerByName("FishMan")));
    }
}