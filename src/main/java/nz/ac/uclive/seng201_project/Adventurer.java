package nz.ac.uclive.seng201_project;

public abstract class Adventurer {
    /**
     * A name so adventurers can easily be told apart.
     */
    final private String name;
    /**
     * How far an adventurer can explore during an expedition.
     */
    final private double stamina;
    /**
     * How likely an adventurer is to find certain items or gold during an expedition.
     */
    final private double perception;
    /**
     * How much an adventurer costs to hire (paid the first
     * time they join the 'team', this cost is waived for the starting adventurers).
     */
    final private int hiringCost;
    /**
     * How much an adventurer must be paid per expedition.
     */
    final private int pay;
    /**
     * AttachableItem currently attached to adventurer - if no item attached, return None
     */
    private Item attachedItem;

    public Adventurer(String name, double stamina, double perception, int hiringCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.perception = perception;
        this.hiringCost = hiringCost;
        this.pay = pay;
        this.attachedItem = null;
    }

    public void setAttachedItem(Item attachedItem) {
        this.attachedItem = attachedItem;
    }
}