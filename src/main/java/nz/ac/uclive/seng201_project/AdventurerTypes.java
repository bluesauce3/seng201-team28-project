package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class AdventurerTypes {
    public static List<Adventurer> types = new ArrayList<Adventurer>();

    static {
        try {
            types.addAll(loadAdventurerType("humans"));
            types.addAll(loadAdventurerType("fishes"));
            types.addAll(loadAdventurerType("mythicals"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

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

    public static Adventurer getAdventurerByName(String name) {
        for (Adventurer adventurer : types) {
            if (Objects.equals(adventurer.getName(), name)) {
                return new Adventurer(adventurer);
            }
        }
        throw new Error("Adventurer not found by name!!!");
    }

    public static Adventurer getRandomAdventurer(Random rand) {
        return new Adventurer(types.get(rand.nextInt(types.size())));
    }

    public static Adventurer getRandomAdventurer() {
        Random rand = new Random();
        return getRandomAdventurer(rand);
    }
}