package nz.ac.uclive.seng201_project;

import java.util.Objects;

public abstract class Item {
    /**
     * Name of the item
     */
    private final String name;
    /**
     * Cost of the item when purchased from the shop
     */
    private final int cost;
    /**
     * Stat on the adventurer to be affected by this item
     */
    private String stat;
    /**
     * String representation of operation to be done to stat
     */
    private String operation;
    /**
     * Coefficient or constant to impact the adventurer's stat
     */
    private Number effect;
    /**
     * Description of the item
     */
    private String description;

    Item(String name, int cost, String stat, String operation, Number effect, String description) {
        this.name = name;
        this.cost = cost;
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    /**
     * Determines the effect of the item when used
     * @param adventurer
     */
    public void use(Adventurer adventurer) {
        if (Objects.equals(operation, "+")) {
            adventurer.setStat(stat, (double) adventurer.getStat(stat) + (double) effect);
        } else if (Objects.equals(operation, "*")) {
            adventurer.setStat(stat, (double) adventurer.getStat(stat) * (double) effect);
        }
    }

    public void remove(Adventurer adventurer) {
        if (Objects.equals(operation, "+")) {
            adventurer.setStat(stat, (double) adventurer.getStat(stat) - (double) effect);
        } else if (Objects.equals(operation, "*")) {
            adventurer.setStat(stat, (double) adventurer.getStat(stat) / (double) effect);
        }
    }
}
