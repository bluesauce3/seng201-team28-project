package nz.ac.uclive.seng201_project;

/**
 * Mythical adventurers have very strong <code>stamina</code> and <code>perception</code>
 * as they are water-dwelling and highly intelligent. However, they require higher
 * <code>hiringCost</code> and <code>pay</code> to join a guild
 */
public class Mythical extends Adventurer {

    public Mythical(String name, double stamina, double perception, int hiringCost, int pay) {
        super(name, stamina, perception, hiringCost, pay);
    }
}
