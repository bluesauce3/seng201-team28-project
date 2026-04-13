package nz.ac.uclive.seng201_project;

import nz.ac.uclive.seng201_project.enums.Difficulty;
import nz.ac.uclive.seng201_project.enums.GameState;

public class GameManager {
    private static Difficulty difficulty;
    private static int numExpeditions;
    private static GameState gameState;
    private static String guildName;

    public static void setDifficulty(Difficulty newDifficulty) {
        difficulty = newDifficulty;
    }
    public static Difficulty getDifficulty() {
        return difficulty;
    }

    public static void setGuildName(String guildName) {
        GameManager.guildName = guildName;
    }
    public static String getGuildName() {
        return guildName;
    }

    public static void setNumExpeditions(int numExpeditions) { GameManager.numExpeditions = numExpeditions;
    }
}
