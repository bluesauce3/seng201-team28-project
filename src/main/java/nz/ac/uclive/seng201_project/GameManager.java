package nz.ac.uclive.seng201_project;

<<<<<<< Updated upstream
import nz.ac.uclive.seng201_project.enums.*;
import java.io.IOException;
=======
import java.io.IOException;

import nz.ac.uclive.seng201_project.enums.Difficulty;
import nz.ac.uclive.seng201_project.enums.GameState;
>>>>>>> Stashed changes

public class GameManager {
    private static Difficulty difficulty;
    private static int numExpeditions;
    private static int currency;
    private static GameState gameState;
    private static final Guild guild = new Guild();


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

}
