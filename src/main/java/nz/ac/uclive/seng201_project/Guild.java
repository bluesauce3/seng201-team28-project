package nz.ac.uclive.seng201_project;

import java.util.*;

public class Guild {
    /**
     * All Adventurers currently in the guild
     */
    private final List<Adventurer> adventurers;
    private final List<Adventurer> activeAdventurers;
    /**
     * Name of the guild
     */
    private String name;

    public Guild() {
        this.name = null;
        this.adventurers = new ArrayList<Adventurer>();
        this.activeAdventurers = new ArrayList<Adventurer>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addAdventurer(Adventurer adventurer) {
        if (adventurers.size() < 10) {
            adventurers.add(adventurer);
            if (activeAdventurers.size() < 5) {
                activeAdventurers.add(adventurer);
            }
        }
    }

    public List<Adventurer> getActiveAdventurers() {
        return activeAdventurers;
    }

    public List<Adventurer> getAdventurers() {
        return adventurers;
    }

    @Override
    public String toString() {
        return "All Adventurers: " + adventurers.toString() +
                "\nActive Adventurers: " + activeAdventurers.toString();
    }
}
