package nz.ac.uclive.seng201_project;

public abstract class Item {
    /**
     * Name of the item
     */
    private final String name;
    /**
     * Cost of the item when purchased from the shop
     */
    private final int cost;

    Item(String name, int cost) {
        this.name = name;
        this.cost = cost;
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
    public abstract void use(Adventurer adventurer);
}
