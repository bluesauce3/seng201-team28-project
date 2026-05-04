package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import nz.ac.uclive.seng201_project.enums.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.naming.SizeLimitExceededException;
import java.io.IOException;
import java.util.List;

public class GameManager {
    private static Difficulty difficulty;
    private static int numExpeditions;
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
    public static void setNumExpeditions(int numExpeditions) { GameManager.numExpeditions = numExpeditions;
    }

    public static void addAdventurerToGuild(Adventurer adventurer) {
        guild.addAdventurer(adventurer);
    }

}
