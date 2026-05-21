package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HomeScreenManagerTest {

    @Test
    void shouldAddAndRemoveFromPurchasable() {
        Adventurer adventurer = AdventurerTypes.getAdventurerByName("Man");
        assertEquals(0, HomeScreenManager.getPurchased("Man"));
        HomeScreenManager.addPurchase("Man");
        assertEquals(1, HomeScreenManager.getPurchased("Man"));
        HomeScreenManager.removePurchase("Man");
        HomeScreenManager.addRemovedBackToPurchasable();
        assertEquals(0, HomeScreenManager.getPurchased("Man"));
    }

    @Test
    void shouldResetSessionState() {
        HomeScreenManager.resetSessionState();
        assertNull(HomeScreenManager.getLastScreen());
        assertNull(HomeScreenManager.getSelectedAdventurer());
        assertNull(HomeScreenManager.getSelectedItem());
        assertNull(HomeScreenManager.getAdventurerToAttachTo());
        assertNull(HomeScreenManager.getSelectedAttachedItemAdventurer());
        assertEquals(404, HomeScreenManager.getSelectedAttachedItemIndex());
        assertTrue(HomeScreenManager.purchasedItemsAndAdventurers.isEmpty());
        assertTrue(HomeScreenManager.getShopItemIndexes().isEmpty());
        assertTrue(HomeScreenManager.getShopAdventurerIndexes().isEmpty());
    }

}