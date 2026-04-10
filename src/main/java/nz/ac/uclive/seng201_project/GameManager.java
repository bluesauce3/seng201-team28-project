package nz.ac.uclive.seng201_project;

import nz.ac.uclive.seng201_project.enums.*;

public class GameManager {
    private static Difficulty difficulty;
    private static GameState gameState;

    public static void setDifficulty(Difficulty newDifficulty) {
        difficulty = newDifficulty;
    }

    public static Difficulty getDifficulty() {
        return difficulty;
    }
}
