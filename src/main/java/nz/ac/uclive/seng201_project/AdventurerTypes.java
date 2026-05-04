package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AdventurerTypes {
    public static List<AdventurerStats> types = new ArrayList<AdventurerStats>();

    public static void initialiseTypes() throws IOException {
        types.addAll(loadAdventurerType("fishes"));
        types.addAll(loadAdventurerType("humans"));
        types.addAll(loadAdventurerType("mythicals"));
    }
    public static List<AdventurerStats> loadAdventurerType(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        List<AdventurerStats> adventurerStats = mapper.readValue(

                GameManager.class.getResourceAsStream("/jsons/" + json + ".json"),
                new TypeReference<List<AdventurerStats>>() {}
        );
        adventurerStats.forEach(a -> a.setType(json));

        return adventurerStats;
    }

    public static AdventurerStats getAdventurerByName(String name) {
        for (AdventurerStats stats : types) {
            if (Objects.equals(stats.name, name)) {
                return stats;
            }
        }
        throw new IllegalArgumentException("Adventurer name doesn't exist");
    }
}
