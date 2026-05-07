package nz.ac.uclive.seng201_project;

import java.util.Objects;

public class Item {
    /**
     * Name of the item
     */
    public String name;
    /**
     * Cost of the item when purchased from the shop
     */
    public double cost;
    /**
     * Stats on the adventurer to be affected by this item
     */
    public String[] stat;
    /**
     * String representation of operations to be done to stats
     */
    public String[] operation;
    /**
     * Coefficients or constants to impact the adventurer's stats
     */
    public double[] effect;
    /**
     * Description of the item
     */
    public String description;
    /**
     * Maximum number of times this item can be purchased
     */
    public int maxPurchases;

    public Item() {
    }

    public Item(String name, double cost, String[] stat, String[] operation, double[] effect, String description, int maxPurchases) {
        this.name = name;
        this.cost = cost;
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
        this.description = description;
        this.maxPurchases = maxPurchases;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return (int) Math.round(cost);
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines the effect of the item when used
     * @param adventurer
     */
    public void use(Adventurer adventurer) {
        for (int i = 0; i < stat.length; i++) {
            if (Objects.equals(operation[i], "+")) {
                adventurer.setStat(stat[i], (double) adventurer.getStat(stat[i]) + effect[i]);
            } else if (Objects.equals(operation[i], "*")) {
                adventurer.setStat(stat[i], (double) adventurer.getStat(stat[i]) * effect[i]);
            }
        }
    }

    public void remove(Adventurer adventurer) {
        for (int i = 0; i < stat.length; i++) {
            if (Objects.equals(operation[i], "+")) {
                adventurer.setStat(stat[i], (double) adventurer.getStat(stat[i]) - effect[i]);
            } else if (Objects.equals(operation[i], "*")) {
                adventurer.setStat(stat[i], (double) adventurer.getStat(stat[i]) / effect[i]);
            }
        }
    }

    @Override
    public String toString() {
        return name + " - " + getCost() + "g";
    }
}
