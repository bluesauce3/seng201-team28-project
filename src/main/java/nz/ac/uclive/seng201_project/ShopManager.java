package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShopManager {

    private static final List<Integer> shopItemIndexes = new ArrayList<Integer>();
    private static final List<Integer> shopAdventurerIndexes = new ArrayList<Integer>();
    private static final Map<String, Integer> purchasedItemsAndAdventurers = new HashMap<>();

    private static ObjectMapper mapper = new ObjectMapper();
    public static final List<Item> allItems;

    private static String lastScreen = null;
    private static Adventurer selectedAdventurer;
    private static Item selectedItem;

    private static String inventoryState;

    private static Adventurer adventurerToAttachTo;

    private static Item selectedAttachedItem;

    static {
        try {
            allItems = mapper.readValue(
            GameManager.class.getResourceAsStream("/jsons/items.json"),
                                new TypeReference<List<Item>>() {}
                        );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int getPurchased(String itemName) {
        return purchasedItemsAndAdventurers.getOrDefault(itemName, 0);
    }

    public static void addPurchase(String name) {
        purchasedItemsAndAdventurers.put(name, getPurchased(name) + 1);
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
        ShopManager.inventoryState = inventoryState;
    }

    public static void setLastScreen(String lastScreen) {
        ShopManager.lastScreen = lastScreen;
    }
    public static String getLastScreen() {
        return lastScreen;
    }
    public static void setSelectedAdventurer(Adventurer selectedAdventurer) {
        ShopManager.selectedAdventurer = selectedAdventurer;
    }
    public static Adventurer getSelectedAdventurer() {
        return selectedAdventurer;
    }
    public static Item getSelectedItem() {return selectedItem;}
    public static void setSelectedItem(Item selectedItem) {
        ShopManager.selectedItem = selectedItem;}

    public static void setAdventurerToAttachTo(Adventurer adventurerToAttachTo) {
        ShopManager.adventurerToAttachTo = adventurerToAttachTo;
    }

    public static Item getSelectedAttachedItem() {
        return selectedAttachedItem;
    }

    public static void setSelectedAttachedItem(Item selectedAttachedItem) {
        ShopManager.selectedAttachedItem = selectedAttachedItem;
    }
}
