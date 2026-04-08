package nz.ac.uclive.seng201_project;

import java.util.*;

public class Guild {
    /**
     * All Adventurers currently in the guild
     */
    private List<Adventurer> adventurers;
    /**
     * Name of the guild
     */
    private String name;

    public Guild(List<Adventurer> adventurers, String name) {
        this.adventurers = adventurers;
        this.name = name;
    }
}
