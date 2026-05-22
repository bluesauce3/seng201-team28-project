package nz.ac.uclive.seng201_project;

import nz.ac.uclive.seng201_project.controllers.ExpeditionGameplayController;

/**
 * A class to hold the pending values for the expedition gameplay screen.
 * Used as a shortcut to pass values
 */
public class ExpeditionGameplayManager {

    public static ExpeditionDefinition.ExpeditionOption pendingOption;
    public static ExpeditionDefinition.ExpeditionOutcome pendingOutcome;
    public static ExpeditionGameplayController controller;
    public static Adventurer pendingActingAdventurer;
    public static double pendingChance;
    public static int pendingRoll;
    public static boolean pendingSuccess;

    /**
     * Clears the pending values.
     */
    public static void clear() {
        pendingOption = null;
        pendingOutcome = null;
        pendingActingAdventurer = null;
        pendingChance = 0;
        pendingRoll = 0;
        pendingSuccess = false;
    }
}