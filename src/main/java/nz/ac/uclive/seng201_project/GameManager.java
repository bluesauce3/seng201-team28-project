package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import nz.ac.uclive.seng201_project.enums.Difficulty;
import nz.ac.uclive.seng201_project.enums.GameState;

public class GameManager {
    public enum GameOverType {
        VICTORY,
        FORFEIT
    }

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
    private static GameOverType gameOverType;
    private static String gameOverTitle = "Game Over";
    private static String gameOverMessage = "Your run has ended.";
    private static final List<Adventurer> adventurers = new ArrayList<>();
    private static final List<Adventurer> activeAdventurers = new ArrayList<>();
    private static final List<Item> inventory = new ArrayList<>();

    // Last expedition result snapshot
    private static String lastExpeditionName = "";
    private static String lastExpeditionSummary = "";
    private static int lastGoldChange = 0;
    private static int lastTotalGold = 0;
    private static int lastWonChoices = 0;
    private static int lastTotalChoices = 0;
    private static List<Adventurer> lastParty = new ArrayList<>();
    private static Map<Adventurer, double[]> lastAdventurerStaminas = new LinkedHashMap<>();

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

    public static String guildToString() {
        return "Guild Name: " + guildName +
               "\nAll Adventurers: " + adventurers +
               "\nActive Adventurers: " + activeAdventurers;
    }
    public static void setCurrency(int newCurrency) {
        if (newCurrency < 0) {
            throw new IllegalArgumentException("Currency cannot be negative! (" + newCurrency + ")");
        }
        currency = newCurrency;
    }
    public static int getCurrency() {
        return currency;
    }
    public static int changeCurrency(int change) {
        if (currency + change < 0) {
            throw new IllegalArgumentException("Currency cannot become negative! (" + (currency + change) + ")");
        }
        currency += change;
        return currency;
    }
    public static void setNumExpeditions(int numExpeditions) {
        if  (numExpeditions < 5) {
            throw new IllegalArgumentException("Number of expeditions cannot be less than 5! (" + numExpeditions + ")");
        }
        GameManager.numExpeditions = numExpeditions;
        currExpedition = 0;
    }

    public static int getNumExpeditions() {
        return numExpeditions;
    }

    public static int getCurrExpedition() {
        return currExpedition;
    }

    public static int getUpcomingExpeditionNumber() {
        return Math.min(currExpedition + 1, numExpeditions);
    }

    public static String getCompletedExpeditionProgressText() {
        return currExpedition + "/" + numExpeditions;
    }

    public static String getCurrentExpeditionProgressText() {
        return getUpcomingExpeditionNumber() + "/" + numExpeditions;
    }

    public static boolean addAdventurerToGuild(Adventurer adventurer) {
        if (adventurers.size() < 10) {
            adventurers.add(adventurer);
            if (activeAdventurers.size() < 5) {
                activeAdventurers.add(adventurer);
            }
            return true;
        }
        return false;
    }
    /**
     * Removes adventurer from guild and returns half {@code hiringCost} to player
     * @param adventurer to sell from guild
     * @return {@code true} if successfully sold,
     *         {@code false} if only remaining active adventurer
     * @throw {@code Error} if the adventurer is not currently in the guild
     */
    public static boolean sellAdventurerFromGuild(Adventurer adventurer) {
        if (!getAdventurers().contains(adventurer)) {
            throw new IllegalArgumentException("Adventurer is not in Guild");
        }
        if (activeAdventurers.contains(adventurer) && activeAdventurers.size() <= 1) {
            return false;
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
        return true;
    }

    public static List<Adventurer> getActiveAdventurers() {
        return activeAdventurers;
    }
    public static List<Adventurer> getAdventurers() {
        return adventurers;
    }

    public static boolean swapAdventurer(Adventurer adventurer) {
        if (getActiveAdventurers().contains(adventurer)) {
            if (activeAdventurers.size() > 1 && adventurers.size() - activeAdventurers.size() < 5) {
                activeAdventurers.remove(adventurer);
                return true;
            }
        } else {
            if (activeAdventurers.size() < 5 && !adventurer.isLocked()) {
                activeAdventurers.add(adventurer);
                return true;
            }
        }
        return false;
    }

    public static void lockPartyAfterExpedition() {
        // Unlock adventurers who rested during the last expedition
        for (Adventurer adv : adventurers) {
            adv.setLocked(false);
        }
        // Lock all adventurers who just participated
        List<Adventurer> justParticipated = new ArrayList<>(activeAdventurers);
        for (Adventurer adv : justParticipated) {
            adv.setLocked(true);
        }
        // Move them off the active party
        activeAdventurers.removeAll(justParticipated);
        // Move all available (unlocked) bench adventurers into active
        for (Adventurer adv : adventurers) {
            if (!adv.isLocked() && !activeAdventurers.contains(adv) && activeAdventurers.size() < 5) {
                activeAdventurers.add(adv);
            }
        }
    }

    public static void setLastExpeditionResult(
            String name, String summary, int goldChange, int totalGold,
            int wonChoices, int totalChoices,
            List<Adventurer> party, Map<Adventurer, double[]> staminas) {
        lastExpeditionName = name == null ? "" : name;
        lastExpeditionSummary = summary == null ? "" : summary;
        lastGoldChange = goldChange;
        lastTotalGold = totalGold;
        lastWonChoices = wonChoices;
        lastTotalChoices = totalChoices;
        lastParty = new ArrayList<>(party);
        lastAdventurerStaminas = new LinkedHashMap<>(staminas);
    }

    public static String getLastExpeditionName() { return lastExpeditionName; }
    public static String getLastExpeditionSummary() { return lastExpeditionSummary; }
    public static int getLastGoldChange() { return lastGoldChange; }
    public static int getLastTotalGold() { return lastTotalGold; }
    public static int getLastWonChoices() { return lastWonChoices; }
    public static int getLastTotalChoices() { return lastTotalChoices; }
    public static List<Adventurer> getLastParty() { return lastParty; }
    public static Map<Adventurer, double[]> getLastAdventurerStaminas() { return lastAdventurerStaminas; }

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

    public static void markExpeditionCompleted() {
        if (currExpedition < numExpeditions) {
            currExpedition++;
        }
    }

    public static boolean hasCompletedAllExpeditions() {
        return numExpeditions >= 5 && currExpedition >= numExpeditions;
    }

    public static void setGameOver(GameOverType type, String title, String message) {
        gameOverType = type;
        gameOverTitle = title == null || title.isBlank() ? "Game Over" : title;
        gameOverMessage = message == null || message.isBlank() ? "Your run has ended." : message;
    }

    public static GameOverType getGameOverType() {
        return gameOverType;
    }

    public static String getGameOverTitle() {
        return gameOverTitle;
    }

    public static String getGameOverMessage() {
        return gameOverMessage;
    }

    public static void clearGameOver() {
        gameOverType = null;
        gameOverTitle = "Game Over";
        gameOverMessage = "Your run has ended.";
    }

    public static void resetGameSession() {
        difficulty = null;
        numExpeditions = 0;
        currExpedition = 0;
        currency = 0;
        gameState = null;
        guildName = null;
        shopNeedsReplenishing = true;
        expeditionOffersNeedRefresh = true;
        selectedExpedition = null;
        cachedExpeditionOffers = new ArrayList<>();
        clearGameOver();
        adventurers.clear();
        activeAdventurers.clear();
        inventory.clear();
        HomeScreenManager.resetSessionState();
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
