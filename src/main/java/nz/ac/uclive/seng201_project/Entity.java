package nz.ac.uclive.seng201_project;

import javafx.scene.Node;

/**
 * An abstract class representing an entity in the game.
 */
public abstract class Entity {

    private String name;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public abstract int getCost();
    public abstract void setCard(Node node);


}
