package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.List;

import nz.ac.uclive.seng201_project.enums.Difficulty;

/**
 * A class to manage the overall game state and variables.
 */
public class GameManager {
    public enum GameOverType {
        VICTORY,
        FORFEIT
    }

    private static Difficulty difficulty = null;
    private static int numExpeditions;
    private static int currExpedition = 0;
    private static int currency;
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

    private static int lastExpeditionToHaveRandomEvent = 0;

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
    /**
     * Sets the currency to a new value. Currency cannot be negative.
     * @param newCurrency the new currency value.
     */
    public static void setCurrency(int newCurrency) {
        if (newCurrency < 0) {
            throw new IllegalArgumentException("Currency cannot be negative! (" + newCurrency + ")");
        }
        currency = newCurrency;
    }
    public static int getCurrency() {
        return currency;
    }

    /**
     * Changes currency by {@code change} (positive or negative).
     * Ensures that currency does not become negative.
     * @param change the amount to change the currency by.
     * @return the new currency value.
     * @throws {@code IllegalArgumentException} if currency becomes negative.
     */
    public static int changeCurrency(int change) {
        if (currency + change < 0) {
            currency = 0;
        } else {
            currency += change;
        }
        return currency;
    }
    /**
     * Sets the total number of expeditions.
     * @param numExpeditions the total number of expeditions.
     * @throws {@code IllegalArgumentException} if the number of expeditions is less than 5 or greater than 15.
     */
    public static void setNumExpeditions(int numExpeditions) {
        if  (numExpeditions < 5) {
            throw new IllegalArgumentException("Number of expeditions cannot be less than 5! (" + numExpeditions + ")");
        } else if (numExpeditions > 15) {
            throw new IllegalArgumentException("Number of expeditions cannot be greater than 15! (" + numExpeditions + ")");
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

    /**
     * Gets the completed expedition progress text ("2/5").
     * @return the completed expedition progress text.
     */
    public static String getCompletedExpeditionProgressText() {
        return currExpedition + "/" + numExpeditions;
    }

    /**
     * Gets the current expedition progress text ("3/5").
     * @return the current expedition progress text.
     */
    public static String getCurrentExpeditionProgressText() {
        return (Math.min(currExpedition + 1, numExpeditions)) + "/" + numExpeditions;
    }

    /**
     * Adds an adventurer to the guild if the guild already has less than 10 adventurers.
     * @param adventurer the adventurer to add to the guild.
     * @return {@code true} if the adventurer was added, {@code false} otherwise.
     */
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
     * Removes adventurer from guild and returns half {@code hiringCost} to player.
     * @param adventurer the adventurer to sell from the guild.
     * @return {@code true} if successfully sold,
     *         {@code false} if only remaining active adventurer.
     * @throws {@code IllegalArgumentException} if the adventurer is not currently in the guild.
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

    /**
     * Swaps the adventurer between active and bench if there is space and not locked.
     * @param adventurer the adventurer to swap.
     * @return {@code true} if adventurer was swapped, {@code false} otherwise.
     */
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
    /**
     * Locks the active party after expedition and unlocks adventurers that are locked.
     * Adventurers that get locked get moved to the bench.
     */
    public static void lockPartyAfterExpedition() {
        for (Adventurer adv : adventurers) {
            adv.setLocked(false);
        }
        List<Adventurer> justParticipated = new ArrayList<>(activeAdventurers);
        for (Adventurer adv : justParticipated) {
            adv.setLocked(true);
        }
        activeAdventurers.removeAll(justParticipated);
        for (Adventurer adv : adventurers) {
            if (!adv.isLocked() && !activeAdventurers.contains(adv) && activeAdventurers.size() < 5) {
                activeAdventurers.add(adv);
            }
        }
    }

    /**
     * Sets the last expedition stats to be used on the end screen.
     * @param name the name of the expedition.
     * @param summary what caused the expedition to end.
     * @param goldChange the amount of gold gained or lost.
     * @param totalGold total amount of gold after the expedition.
     * @param wonChoices number of choices won during the expedition.
     * @param totalChoices total number of choices during the expedition.
     * @param party the active adventurers in the expedition.
     */
    public static void setLastExpeditionResult(
            String name, String summary, int goldChange, int totalGold,
            int wonChoices, int totalChoices,
            List<Adventurer> party) {
        lastExpeditionName = name == null ? "" : name;
        lastExpeditionSummary = summary == null ? "" : summary;
        lastGoldChange = goldChange;
        lastTotalGold = totalGold;
        lastWonChoices = wonChoices;
        lastTotalChoices = totalChoices;
        lastParty = new ArrayList<>(party);
    }

    public static String getLastExpeditionName() { return lastExpeditionName; }
    public static String getLastExpeditionSummary() { return lastExpeditionSummary; }
    public static int getLastGoldChange() { return lastGoldChange; }
    public static int getLastTotalGold() { return lastTotalGold; }
    public static int getLastWonChoices() { return lastWonChoices; }
    public static int getLastTotalChoices() { return lastTotalChoices; }
    public static List<Adventurer> getLastParty() { return lastParty; }

    /**
     * Removes item from inventory.
     * @param item the item to be removed.
     */
    public static void removeFromInventory(Item item) {
        inventory.remove(item);
    }
    public static List<Item> getInventory() {
        return inventory;
    }

    /**
     * Adds item to inventory.
     * @param item the item to be added.
     */
    public static void addItemToInventory(Item item) {
        inventory.add(item);
    }

    public static void setSelectedExpedition(ExpeditionDefinition expedition) {
        selectedExpedition = expedition;
    }
    public static ExpeditionDefinition getSelectedExpedition() {
        return selectedExpedition;
    }

    /**
     * Clears the selected expedition (sets to null).
     */
    public static void clearSelectedExpedition() {
        selectedExpedition = null;
    }

    /**
     * Increases {@code currExpedition} by 1 if it is less than {@code numExpeditions}.
     */
    public static void markExpeditionCompleted() {
        if (currExpedition < numExpeditions) {
            currExpedition++;
        }
    }

    /**
     * Checks if the player has completed all expeditions.
     * @return {@code true} if completed, {@code false} otherwise.
     */
    public static boolean hasCompletedAllExpeditions() {
        return numExpeditions >= 5 && currExpedition >= numExpeditions;
    }

    /**
     * Sets the game over state.
     * @param type the type of game over (victory or forfeit).
     * @param title the title to display.
     * @param message the message to display.
     */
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

    /**
     * Clears the game over state (sets to null).
     */
    public static void clearGameOver() {
        gameOverType = null;
        gameOverTitle = "Game Over";
        gameOverMessage = "Your run has ended.";
    }

    /**
     * Resets all necessary variables for a new game.
     */
    public static void resetGameSession() {
        difficulty = null;
        numExpeditions = 0;
        currExpedition = 0;
        currency = 0;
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
    public static void setLastExpeditionToHaveRandomEvent(int expeditionNumber) {
        lastExpeditionToHaveRandomEvent = expeditionNumber;
    }

    public static int getLastExpeditionToHaveRandomEvent() {
        return lastExpeditionToHaveRandomEvent;
    }

    /**
     * Changes all the active adventurers' base stats.
     * @param stat the stat to change
     * @param change the amount to change the stat by
     */
    public static void changeAllAdventurersBaseStats(String stat, double change) {
        for (Adventurer adv : activeAdventurers) {
             adv.changeAdventurersBaseStats(stat, change);
        }
    }
}
