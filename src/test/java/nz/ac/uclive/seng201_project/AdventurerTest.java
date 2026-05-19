package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AdventurerTest {

    static Item item;
    @BeforeAll
    public static void initAdventurerTypes() throws IOException {
        AdventurerTypes.initialiseTypes();

        // 21 adventurers; seven each, of three different families
        assertEquals(21, AdventurerTypes.types.size());

        for (Object adventurerType : AdventurerTypes.types) {
            assertInstanceOf(Adventurer.class, adventurerType);
        }
    }

    @BeforeEach
    public void initAdventurerAndItem() {
        adventurer = AdventurerTypes.types.getFirst(); // first adventurer should be man
        item = new Item( // blank item
                "Item",
                0.0,
                List.of(),
                List.of(),
                List.of()
        );
    }

    @Test
    public void ConstructorParticularTest() {
        // test loading particular adventurer i.e. "Man"
        assertNotNull(adventurer);
        assertEquals("Man", adventurer.getName());
        assertEquals("Human", adventurer.getType());
        assertEquals(5.0, adventurer.getStat("Stamina"));
        assertEquals(5.0, adventurer.getStat("Perception"));
        assertEquals(5.0, adventurer.getStat("Pay"));
        assertEquals(20.0, adventurer.getStat("Hiring Cost"));
    }

    @Test
    public void AdventurerItemsTest() {
        assertEquals(3, adventurer.getItems().size());

        adventurer.setItem(item);
        assertTrue(adventurer.getItems().contains(item));

        adventurer.setItem(item, 1);
        assertEquals(item, adventurer.getItems().get(1));

        adventurer.removeItem(0);
        adventurer.removeItem(1);
        assertFalse(adventurer.getItems().contains(item));
    }

    @Test
    public void AdventurerStatsTest() {
        adventurer.setStat("Stamina", 10.0);
        assertEquals(10.0, adventurer.getStat("Stamina"));
        adventurer.setStat("Stamina", 5.0);
        assertEquals(5.0, adventurer.getStat("Stamina"));
    }


    static Adventurer adventurer;
}