package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * A class to hold the different types of adventurers that can be hired.
 * Methods to get them by name or randomly. 
 * The adventurers are loaded from JSON files in the resources folder.
 */
public class AdventurerTypes {
    public static final List<Adventurer> types = new ArrayList<>();

    static {
        try {
            types.addAll(loadAdventurerType("humans"));
            types.addAll(loadAdventurerType("fishes"));
            types.addAll(loadAdventurerType("mythicals"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Loads adventurers from JSON.
     * @param json the name of the JSON file.
     * @return a list of adventurers loaded from JSON.
     * @throws IOException if an I/O error occurs.
     */
    public static List<Adventurer> loadAdventurerType(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        List<AdventurerStats> adventurerStats = mapper.readValue(

                GameManager.class.getResourceAsStream("/jsons/" + json + ".json"),
                new TypeReference<List<AdventurerStats>>() {
                }
        );
        adventurerStats.forEach(a -> a.setType(json));
        return adventurerStats.stream()
                .map(Adventurer::new)
                .toList();
    }

    /**
     * Gets an adventurer by name.
     * @param name the name of the adventurer to get.
     * @return a new {@code Adventurer} instance with the name.
     * @throws Error if no adventurer is found.
     */
    public static Adventurer getAdventurerByName(String name) {
        for (Adventurer adventurer : types) {
            if (Objects.equals(adventurer.getName(), name)) {
                return new Adventurer(adventurer);
            }
        }
        throw new Error("Adventurer not found by name: " + name);
    }

    /**
     * Gets a random adventurer.
     * @param rand the random number.
     * @return a new {@code Adventurer} instance with a random adventurer.
     */
    public static Adventurer getRandomAdventurer(Random rand) {
        return new Adventurer(types.get(rand.nextInt(types.size())));
    }

    /**
     * Gets a random adventurer.
     * @return a new {@code Adventurer} instance with a random adventurer.
     */
    public static Adventurer getRandomAdventurer() {
        Random rand = new Random();
        return getRandomAdventurer(rand);
    }
}