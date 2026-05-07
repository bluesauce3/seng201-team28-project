package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import nz.ac.uclive.seng201_project.enums.Difficulty;
import nz.ac.uclive.seng201_project.enums.GameState;

public class GameManager {
    private static Difficulty difficulty;
    private static int numExpeditions;
    private static int currency;
    private static GameState gameState;
    private static String guildName;
    private static final List<Adventurer> adventurers = new ArrayList<>();
    private static final List<Adventurer> activeAdventurers = new ArrayList<>();
    private static final List<Item> inventory = new ArrayList<>();
    public static final Guild guild = new Guild();
    private static List<Integer> shopItemIndexes = new ArrayList<Integer>();
    private static final Map<String, Integer> purchasedCounts = new HashMap<>();
    private static final List<Item> inventory = new ArrayList<Item>();


    public static void initialise() throws IOException {
        AdventurerTypes.initialiseTypes();
    }

    public static void setDifficulty(Difficulty newDifficulty) {
        difficulty = newDifficulty;
    }
    public static Difficulty getDifficulty() {
        return difficulty;
    }
    public static void setGuildName(String newGuildName) {
        guildName = newGuildName;
    }
    public static String getGuildName() {
        return guildName;
    }
    public static String viewGuild() {
        return "All Adventurers: " + adventurers.toString() +
                "\nActive Adventurers: " + activeAdventurers.toString();
    }
    public static void setCurrency(int newCurrency) {
        currency = newCurrency;
    }
    public static int getCurrency() {
        return currency;
    }
    public static int changeCurrency(int change) {
        currency += change;
        return currency;
    }
    public static void setNumExpeditions(int numExpeditions) { GameManager.numExpeditions = numExpeditions;
    }

    public static void addAdventurerToGuild(Adventurer adventurer) {
        if (adventurers.size() < 10) {
            adventurers.add(adventurer);
            if (activeAdventurers.size() < 5) {
                activeAdventurers.add(adventurer);
            }
        }
    }

    public static List<Adventurer> getActiveAdventurers() {
        return activeAdventurers;
    }

    public static int getPurchased(String itemName) {
        return purchasedCounts.getOrDefault(itemName, 0);
    }

    public static void addPurchase(String itemName) {
        purchasedCounts.put(itemName, getPurchased(itemName) + 1);
    }
    public static List<Adventurer> getAdventurers() {
        return adventurers;
    }

    public static void addToInventory(Item item) {
        inventory.add(item);
    }

    public static void removeFromInventory(Item item) {
        inventory.remove(item);
    }

    public static List<Item> getInventory() {
        return inventory;
    }

    public static void addItemToInventory(Item item) {
        inventory.add(item);
    }

    public static List<Integer> getShopItemIndexes() {
        return shopItemIndexes;
    }

    public static void addShopItemIndex(int itemIndex) {
        shopItemIndexes.add(itemIndex);
    }
}
