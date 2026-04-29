package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import nz.ac.uclive.seng201_project.enums.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;

public class GameManager {
    private static Difficulty difficulty;
    private static int numExpeditions;
    private static GameState gameState;
    private static String guildName;
    private static List<Adventurer> AllAdventurers;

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

    public static void initialiseAdventurerTypes() throws IOException {
        new FishTypes();
        new HumanTypes();
        new MythicalTypes();
    }

    public static List<AdventurerStats> loadAdventurerType(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(

                GameManager.class.getResourceAsStream("/jsons/" + json),
                new TypeReference<List<AdventurerStats>>() {}   
        );
    }
}
