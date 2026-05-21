package nz.ac.uclive.seng201_project;

import nz.ac.uclive.seng201_project.controllers.ExpeditionGameplayController;

public class ExpeditionGameplayManager {

    public static ExpeditionDefinition.ExpeditionOption pendingOption;
    public static ExpeditionDefinition.ExpeditionOutcome pendingOutcome;
    public static ExpeditionGameplayController controller;
    public static Adventurer pendingActingAdventurer;
    public static double pendingChance;
    public static int pendingRoll;
    public static boolean pendingSuccess;

    public static void clear() {
        pendingOption = null;
        pendingOutcome = null;
        pendingActingAdventurer = null;
        pendingChance = 0;
        pendingRoll = 0;
        pendingSuccess = false;
    }
}