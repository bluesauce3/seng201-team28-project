package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.util.List;

public class FishTypes {
    public static List<AdventurerStats> types;

    public FishTypes() throws IOException {
        types = GameManager.loadAdventurerType("fishes.json");
    }
}
