package nz.ac.uclive.seng201_project;

enum Difficulty {
    EASY, MEDIUM, HARD
}
enum GameState {
    TITLE, INIT, INTERVAL, EXPEDITION, GAME_OVER
}
public class GameManager {
    private static Difficulty difficulty;

    public static void setDifficulty(Difficulty newDifficulty) {
        difficulty = newDifficulty;
    }

    public static Difficulty getDifficulty() {
        return difficulty;
    }
}
