package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


public class ItemTest {

    static Item item;
    static Adventurer adventurer;
    static Double adventurerStaminaInitial;
    static Double adventurerPerceptionInitial;
    static Double adventurerHiringCostInitial;
    static Double adventurerPayInitial;

    @BeforeAll
    public static void initAdventurerTypes() throws IOException {
        AdventurerTypes.initialiseTypes();
    }

    @BeforeEach
    public void setupItemTests() {
        adventurer = AdventurerTypes.types.getFirst(); // test with man
        adventurerStaminaInitial = adventurer.getStat("Stamina");
        adventurerPerceptionInitial = adventurer.getStat("Perception");
        adventurerHiringCostInitial = adventurer.getStat("Hiring Cost");
        adventurerPayInitial = adventurer.getStat("Pay");
        item = new Item(
                "Item",
                0.0,
                List.of(),
                List.of(),
                List.of()
        );
    }

    @Test
    public void gettersTest() {
        assertEquals("Item", item.getName());
        assertEquals(0, item.getCost()); // should return int 0
    }

    @Test
    public void attachRemoveTest() {
        item.attach(adventurer);
        Double adventurerStaminaFinal = adventurer.getStat("Stamina");
        Double adventurerPerceptionFinal = adventurer.getStat("Perception");
        Double adventurerHiringCostFinal = adventurer.getStat("Hiring Cost");
        Double adventurerPayFinal = adventurer.getStat("Pay");
        assertEquals(adventurerStaminaInitial, adventurerStaminaFinal);
        assertEquals(adventurerPerceptionInitial, adventurerPerceptionFinal);
        assertEquals(adventurerHiringCostInitial, adventurerHiringCostFinal);
        assertEquals(adventurerPayInitial, adventurerPayFinal); // change nothing as item has no effect

        Item effectiveItem = new Item(
                "Effective Item",
                0.0,
                List.of("Stamina", "Perception", "Pay"),
                List.of("*", "+", "-"),
                List.of(1.0, 1.0, 1.0)
        );
        effectiveItem.attach(adventurer);
        adventurerStaminaFinal = adventurer.getStat("Stamina");
        adventurerPerceptionFinal = adventurer.getStat("Perception");
        adventurerHiringCostFinal = adventurer.getStat("Hiring Cost");
        adventurerPayFinal = adventurer.getStat("Pay");
        assertNotEquals(adventurerStaminaInitial, adventurerStaminaFinal);
        assertNotEquals(adventurerPerceptionInitial, adventurerPerceptionFinal);
        assertNotEquals(adventurerHiringCostInitial, adventurerHiringCostFinal); // all regular stats should change as item has been effective
        assertEquals(adventurerPayInitial, adventurerPayFinal); // hiring cost shouldn't change
    }
}
