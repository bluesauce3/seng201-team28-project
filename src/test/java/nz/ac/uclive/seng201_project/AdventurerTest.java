package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AdventurerTest {

    @Test
    void shouldAttachItemFirstAvailableSlot1() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item = new Item("Test Item", 0.0, List.of(), List.of(), List.of());
        adventurer.insertItem(item);
        assertSame(adventurer.getItems().getFirst(), item);
    }
    @Test
    void shouldAttachItemFirstAvailableSlot2() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item1 = new Item("Test Item 1", 0.0, List.of(), List.of(), List.of());
        Item item2 = new Item("Test Item 2", 0.0, List.of(), List.of(), List.of());
        adventurer.insertItem(item1);
        adventurer.insertItem(item2);
        assertSame(adventurer.getItems().get(1), item2);
    }
    @Test
    void shouldAttachItemToIndexedSlot1() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item1 = new Item("Test Item 1", 0.0, List.of(), List.of(), List.of());
        adventurer.insertItem(item1, 0);
        assertSame(adventurer.getItems().getFirst(), item1);
    }
    @Test
    void shouldAttachItemToIndexedSlot3() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item1 = new Item("Test Item 1", 0.0, List.of(), List.of(), List.of());
        Item item2 = new Item("Test Item 2", 0.0, List.of(), List.of(), List.of());
        adventurer.insertItem(item1, 1);
        assertSame(item1, adventurer.insertItem(item2, 1));
    }
    @Test
    void shouldRemoveItemFromIndexedSlot1() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item1 = new Item("Test Item 1", 0.0, List.of(), List.of(), List.of());
        adventurer.insertItem(item1, 0);
        assertSame(item1, adventurer.removeItem(0));
    }
    @Test
    void shouldRemoveItemFromIndexedSlot2() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        Item item1 = new Item("Test Item 1", 0.0, List.of(), List.of(), List.of());
        assertNull(adventurer.removeItem(0));
    }
    @Test
    void shouldReturnFormattedAdventurerName() {
        Adventurer adventurer = new Adventurer(AdventurerTypes.getAdventurerByName("Man"));
        assertEquals("Man Adventurer", adventurer.toString());
    }
}