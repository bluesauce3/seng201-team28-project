package nz.ac.uclive.seng201_project;

import java.util.Objects;

public class AttachableItem extends Item {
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

    AttachableItem(String name, int cost, String stat, String operation, Number effect) {
        super(name, cost);
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
    }
    /**
     * Called when attached to an adventurer
     * @param adventurer Adventurer the item is attached to
     */
    @Override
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
