package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ItemTest {

    @Test
    void shouldAttachToAdventurer1() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        double initialStamina = adventurer.getStat("Stamina");
        double initialPerception = adventurer.getStat("Perception");
        double initialHiringCost = adventurer.getStat("Hiring Cost");
        double initialPay = adventurer.getStat("Pay");
        Item item = new Item("Test Item", 0.0, List.of(), List.of(), List.of());
        item.attach(adventurer);
        assertEquals(adventurer.getStat("Stamina"), initialStamina);
        assertEquals(adventurer.getStat("Perception"), initialPerception);
        assertEquals(adventurer.getStat("Hiring Cost"), initialHiringCost);
        assertEquals(adventurer.getStat("Pay"), initialPay);
        assertEquals("hi", "bye");
    }
    @Test
    void shouldAttachToAdventurer2() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        double initialStamina = adventurer.getStat("Stamina");
        double initialPerception = adventurer.getStat("Perception");
        double initialHiringCost = adventurer.getStat("Hiring Cost");
        double initialPay = adventurer.getStat("Pay");
        Item item = ItemTypes.getItemByName("Divers Charm");
        item.attach(adventurer);
        assertEquals(adventurer.getStat("Stamina"), initialStamina + 1);
        assertEquals(adventurer.getStat("Perception"), initialPerception + 2);
        assertEquals(adventurer.getStat("Pay"), initialPay - 1);
        assertEquals(adventurer.getStat("Hiring Cost"), initialHiringCost);
    }
    @Test
    void shouldRemoveFromAdventurer1() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        double initialStamina = adventurer.getStat("Stamina");
        double initialPerception = adventurer.getStat("Perception");
        double initialHiringCost = adventurer.getStat("Hiring Cost");
        double initialPay = adventurer.getStat("Pay");
        Item item = ItemTypes.getItemByName("Divers Charm");
        item.attach(adventurer);
        item.remove(adventurer);
        assertEquals(adventurer.getStat("Stamina"), initialStamina);
        assertEquals(adventurer.getStat("Perception"), initialPerception);
        assertEquals(adventurer.getStat("Pay"), initialPay);
        assertEquals(adventurer.getStat("Hiring Cost"), initialHiringCost);
    }
}
