package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ExpeditionSelectionManager {

    private static final Random random = new Random();
    private static List<ExpeditionDefinition> offeredExpeditions;
    private static ExpeditionDefinition selectedExpedition;

    public static boolean applyExpeditionPay(ExpeditionDefinition currentExpedition) {
        if (currentExpedition == null) {
            return false;
        }
        double payMultiplier = currentExpedition.payMultiplier <= 0 ? 1.0 : currentExpedition.payMultiplier;
        int basePay = getBaseAdventurerPay();
        int totalPay = (int) Math.ceil(basePay * payMultiplier);
        if (GameManager.getCurrency() < totalPay) {
            return false;
        }
        GameManager.changeCurrency(-totalPay);
        return true;
    }

    public static int getBaseAdventurerPay() {
        return Math.round((float) GameManager.getActiveAdventurers().stream()
                .mapToDouble(a -> a.getStat("Pay"))
                .sum());
    }

    public static void loadThreeRandomExpeditions() {
        List<ExpeditionDefinition> allExpeditions = ExpeditionLoader.loadAllExpeditions();
        if (allExpeditions.isEmpty()) {
            System.err.println("There are no expeditions to load.");
        }
        List<ExpeditionDefinition> pool = new ArrayList<>(allExpeditions);
        Collections.shuffle(pool, random);
        offeredExpeditions = new ArrayList<>(pool.subList(0, Math.min(3, pool.size())));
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
