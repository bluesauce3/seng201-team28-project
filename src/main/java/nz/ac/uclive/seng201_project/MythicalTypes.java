package nz.ac.uclive.seng201_project;

import java.io.IOException;
import java.util.List;

public class MythicalTypes {
    public static List<AdventurerStats> types;

    public MythicalTypes() throws IOException {
        types = GameManager.loadAdventurerType("mythicals.json");
    }
}
