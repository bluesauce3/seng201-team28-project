package nz.ac.uclive.seng201_project;

import nz.ac.uclive.seng201_project.enums.*;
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
    public static void setGuildName(String guildName) {
        guild.setName(guildName);
    }
    public static String getGuildName() {
        return guild.getName();
    }
    public static String viewGuild() {
        return guild.toString();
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
        guild.addAdventurer(adventurer);
    }

    public static int getPurchased(String itemName) {
        return purchasedCounts.getOrDefault(itemName, 0);
    }

    public static void addPurchase(String itemName) {
        purchasedCounts.put(itemName, getPurchased(itemName) + 1);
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
