package nz.ac.uclive.seng201_project;

import java.util.HashMap;
import java.util.Map;

/**
 * An adventurer the player can have in their <code>Guild</code> to go on expeditions.
 * Each has a name and different stats that will affect their impact on the expedition.
 * Can hold an <code>Item</code> which can affect the adventurer
 */
public class Adventurer {
    /**
     * A name so adventurers can easily be told apart.
     */
    private String name;
    /**
     * Adventurer stats and costs are stored in this map
     * @Stamina How far an adventurer can explore during an expedition.
     * @Perception How likely an adventurer is to find certain items or gold during an expedition.
     * @HiringCost How much an adventurer costs to hire (paid the first
     * time they join the 'team', this cost is waived for the starting adventurers).
     * @Pay How much an adventurer must be paid per expedition.
     */
    private final Map<String, Number> stats = new HashMap<>();
    /**
     * AttachableItem currently attached to adventurer - if no item attached, return null
     */
    private AttachableItem attachedItem;

    public Adventurer(String name, double stamina, double perception, int hiringCost, int pay) {
        this.name = name;

        stats.put("Stamina", stamina);
        stats.put("Perception", perception);
        stats.put("Hiring Cost", hiringCost);
        stats.put("Pay", pay);

        this.attachedItem = null;
    }

    public Adventurer(AdventurerStats adventurerStats) {
        this(
                adventurerStats.name,
                adventurerStats.stamina,
                adventurerStats.perception,
                adventurerStats.hiringCost,
                adventurerStats.pay
        );
    }

    public Adventurer(String name) {
        //Used when clicking on Adventurer card
        this(AdventurerTypes.getAdventurerByName(name));
    }

    public void setAttachedItem(AttachableItem attachedItem) {
        removeAttachedItem();
        this.attachedItem = attachedItem;
        attachedItem.use(this);
    }

    public void removeAttachedItem() {
        if (attachedItem != null) {
            attachedItem.remove(this);
        }
        attachedItem = null;
    }

    public Number getStat(String stat) {
        return stats.get(stat);
    }

    public void setStat(String stat, Number newValue) {
        stats.replace(stat, newValue);
    }

    @Override
    public String toString() {
        return name + " Adventurer";
    }
}