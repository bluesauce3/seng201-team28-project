package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import nz.ac.uclive.seng201_project.enums.Difficulty;
import nz.ac.uclive.seng201_project.enums.GameState;

public class GameManager {
    private static Difficulty difficulty = null;
    private static int numExpeditions;
    private static int currExpedition = 0;
    private static int currency;
    private static GameState gameState;
    private static String guildName;
    private static boolean shopNeedsReplenishing = true;
    private static boolean expeditionOffersNeedRefresh = true;
    private static ExpeditionDefinition selectedExpedition;
    private static List<ExpeditionDefinition> cachedExpeditionOffers = new ArrayList<>();
    private static final List<Adventurer> adventurers = new ArrayList<>();
    private static final List<Adventurer> activeAdventurers = new ArrayList<>();
    private static final List<Item> inventory = new ArrayList<>();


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
        currency = Math.max(0, newCurrency);
    }
    public static int getCurrency() {
        return currency;
    }
    public static int changeCurrency(int change) {
        currency = Math.max(0, currency + change);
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

    public static void sellAdventurerFromGuild(Adventurer adventurer) {
        if (!getAdventurers().contains(adventurer)) {
            throw new Error("Adventurer isnt in guild G");
        }
        changeCurrency((int) Math.floor(adventurer.getStat("Hiring Cost") * 0.5));
        for (int i=0; i<3; i++) {
            Item item = adventurer.removeItem(i) ;
            if (item != null) {
                inventory.add(item);
            }
        }
        adventurers.remove(adventurer);
        activeAdventurers.remove(adventurer);
    }

    public static List<Adventurer> getActiveAdventurers() {
        return activeAdventurers;
    }
    public static List<Adventurer> getAdventurers() {
        return adventurers;
    }

    public static void swapAdventurer(Adventurer adventurer) {
        if (getActiveAdventurers().contains(adventurer)) {
            if (adventurers.size() - activeAdventurers.size() < 5) {
                activeAdventurers.remove(adventurer);
            }
        }  else {
            if (activeAdventurers.size() < 5) {
                activeAdventurers.add(adventurer);
            }
        }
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

    public static void setSelectedExpedition(ExpeditionDefinition expedition) {
        selectedExpedition = expedition;
    }
    public static ExpeditionDefinition getSelectedExpedition() {
        return selectedExpedition;
    }

    public static void clearSelectedExpedition() {
        selectedExpedition = null;
    }

    public static void incrementNumExpeditions() {
        GameManager.numExpeditions++;
    }
    public static boolean shopNeedsReplenishing() {
        return shopNeedsReplenishing;
    }

    public static void setShopNeedsReplenishing(boolean value) {
        shopNeedsReplenishing = value;
    }

    public static boolean expeditionOffersNeedRefresh() {
        return expeditionOffersNeedRefresh;
    }

    public static void setExpeditionOffersNeedRefresh(boolean value) {
        expeditionOffersNeedRefresh = value;
    }

    public static List<ExpeditionDefinition> getCachedExpeditionOffers() {
        return new ArrayList<>(cachedExpeditionOffers);
    }

    public static void setCachedExpeditionOffers(List<ExpeditionDefinition> offers) {
        cachedExpeditionOffers = offers == null ? new ArrayList<>() : new ArrayList<>(offers);
    }

}
