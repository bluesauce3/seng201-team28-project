package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeScreenManager {

    private static final List<Integer> shopItemIndexes = new ArrayList<Integer>();
    private static final List<Integer> shopAdventurerIndexes = new ArrayList<Integer>();
    public static final Map<String, Integer> purchasedItemsAndAdventurers = new HashMap<>();

    private static String lastScreen = null;
    private static Adventurer selectedAdventurer;
    private static Item selectedItem;

    private static String inventoryState;

    private static Adventurer adventurerToAttachTo;

    private static Adventurer selectedAttachedItemAdventurer = null;
    private static int selectedAttachedItemIndex = 404;

    private static List<String> addBackToUnpurchased =  new ArrayList<>();

    public static int getPurchased(String itemName) {
        return purchasedItemsAndAdventurers.getOrDefault(itemName, 0);
    }

    public static void addPurchase(String name) {
        purchasedItemsAndAdventurers.put(name, getPurchased(name) + 1);
    }
    public static void removePurchase(String name) {
        addBackToUnpurchased.add(name);
    }
    public static void addRemovedBackToPurchasable() {
        for (String name : addBackToUnpurchased) {
            purchasedItemsAndAdventurers.remove(name);
        }
    }

    public static List<Integer> getShopItemIndexes() {
        return shopItemIndexes;
    }
    public static List<Integer> getShopAdventurerIndexes() {
        return shopAdventurerIndexes;
    }

    public static void addShopItemIndex(int itemIndex) {
        shopItemIndexes.add(itemIndex);
    }

    public static void addShopAdventurerIndex(int adventurerIndex) {shopAdventurerIndexes.add(adventurerIndex);}

    public static void clearShopStock() {
        shopItemIndexes.clear();
        shopAdventurerIndexes.clear();
    }

    public static void setInventoryState(String inventoryState) {
        HomeScreenManager.inventoryState = inventoryState;
    }

    public static void setLastScreen(String lastScreen) {
        HomeScreenManager.lastScreen = lastScreen;
    }
    public static String getLastScreen() {
        return lastScreen;
    }
    public static void setSelectedAdventurer(Adventurer selectedAdventurer) {
        HomeScreenManager.selectedAdventurer = selectedAdventurer;
    }
    public static Adventurer getSelectedAdventurer() {
        return selectedAdventurer;
    }
    public static Item getSelectedItem() {return selectedItem;}
    public static void setSelectedItem(Item selectedItem) {
        HomeScreenManager.selectedItem = selectedItem;}

    public static void setAdventurerToAttachTo(Adventurer adventurerToAttachTo) {
        HomeScreenManager.adventurerToAttachTo = adventurerToAttachTo;
    }

    public static Adventurer getSelectedAttachedItemAdventurer() {
        return selectedAttachedItemAdventurer;
    }

    public static void setSelectedAttachedItemAdventurer(Adventurer selectedAttachedItemAdventurer) {
        HomeScreenManager.selectedAttachedItemAdventurer = selectedAttachedItemAdventurer;
    }

    public static int getSelectedAttachedItemIndex() {
        return selectedAttachedItemIndex;
    }

    public static void setSelectedAttachedItemIndex(int selectedAttachedItemIndex) {
        HomeScreenManager.selectedAttachedItemIndex = selectedAttachedItemIndex;
    }

    public static void resetSessionState() {
        lastScreen = null;
        selectedAdventurer = null;
        selectedItem = null;
        adventurerToAttachTo = null;
        selectedAttachedItemAdventurer = null;
        selectedAttachedItemIndex = 404;
        purchasedItemsAndAdventurers.clear();
        shopItemIndexes.clear();
        shopAdventurerIndexes.clear();
        addBackToUnpurchased.clear();
    }

    public static Adventurer getAdventurerToAttachTo() {
        return adventurerToAttachTo;
    }
}
