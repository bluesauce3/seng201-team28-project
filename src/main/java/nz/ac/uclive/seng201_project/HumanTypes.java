package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.util.List;

public class HumanTypes {
    public static List<AdventurerStats> types;

    public HumanTypes() throws IOException {
        types = GameManager.loadAdventurerType("humans.json");
    }
}
