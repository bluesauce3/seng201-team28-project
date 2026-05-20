package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.util.Objects;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class AdventurerTypesTest {

    @Test
    void shouldReturnListOfAdventurers() {
        assertEquals(21, AdventurerTypes.types.size());
        assertTrue(AdventurerTypes.types.stream().allMatch(Objects::nonNull));
    }

    @Test
    void shouldReturnAdventurerByName() {
        Adventurer adventurer = AdventurerTypes.getAdventurerByName("Man");
        assertEquals("Man", adventurer.getName());
        assertEquals(5.0, adventurer.getStat("Stamina"));
        assertEquals(5.0, adventurer.getStat("Perception"));
        assertEquals(5.0, adventurer.getStat("Pay"));
        assertEquals(20.0, adventurer.getStat("Hiring Cost"));
    }

    @Test
    void shouldReturnRandomAdventurer() {
        Random rand0 = new Random(0);
        Adventurer adventurer0 = AdventurerTypes.getRandomAdventurer(rand0);
        assertEquals("Jellyfish", adventurer0.getName());

        Random rand1 = new Random(1);
        Adventurer adventurer1 = AdventurerTypes.getRandomAdventurer(rand1);
        assertEquals("Sea Nymph", adventurer1.getName());

        Adventurer adventurer2 = AdventurerTypes.getRandomAdventurer();
        assertNotNull(adventurer2);
    }

}