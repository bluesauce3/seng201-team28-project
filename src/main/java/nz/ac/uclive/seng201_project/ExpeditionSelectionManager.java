package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A class to manage the selection of expeditions.
 */
public class ExpeditionSelectionManager {

    private static final Random random = new Random();
    private static List<ExpeditionDefinition> offeredExpeditions;
    private static ExpeditionDefinition selectedExpedition;

    /**
     * Applies the pay for the current expedition.
     * @param currentExpedition the expedition to apply pay for
     * @return true if the player can afford the expedition, false otherwise
     */
    public static boolean applyExpeditionPay(ExpeditionDefinition currentExpedition) {
        if (currentExpedition == null) {
            return false;
        }
        int basePay = getBaseAdventurerPay();
        int totalPay = (int) Math.ceil(basePay * currentExpedition.payMultiplier);
        if (GameManager.getCurrency() < totalPay) {
            return false;
        }
        GameManager.changeCurrency(-totalPay);
        return true;
    }

    /**
     * Calculates the base pay for the adventurers based on their stats.
     * @return the total base pay for all active adventurers
     */
    public static int getBaseAdventurerPay() {
        return Math.round((float) GameManager.getActiveAdventurers().stream()
                .mapToDouble(a -> a.getStat("Pay"))
                .sum());
    }

    /**
     * Loads three random expeditions
     */
    public static void loadThreeRandomExpeditions() {
        List<ExpeditionDefinition> allExpeditions = ExpeditionLoader.loadAllExpeditions();
        if (allExpeditions.isEmpty()) {
            System.err.println("There are no expeditions to load.");
        }
        List<ExpeditionDefinition> pool = new ArrayList<>(allExpeditions);
        Collections.shuffle(pool, random);
        offeredExpeditions = new ArrayList<>(pool.subList(0, 3));
        GameManager.setCachedExpeditionOffers(offeredExpeditions);
        GameManager.setExpeditionOffersNeedRefresh(false);
    }

    public static ExpeditionDefinition getSelectedExpedition() {
        return selectedExpedition;
    }

    public static void setSelectedExpedition(ExpeditionDefinition selectedExpedition) {
        ExpeditionSelectionManager.selectedExpedition = selectedExpedition;
    }

    public static List<ExpeditionDefinition> getOfferedExpeditions() {
        return offeredExpeditions;
    }

    public static void setOfferedExpeditions(List<ExpeditionDefinition> offeredExpeditions) {
        ExpeditionSelectionManager.offeredExpeditions = offeredExpeditions;
    }

}
