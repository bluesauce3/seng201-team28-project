package nz.ac.uclive.seng201_project;

/**
 * Fish have higher <code>stamina</code> than other adventurers because of their suitability to the sea.
 * They have lower <code>perception</code> because they are fairly dull.
 */
public class Fish extends Adventurer {

    public Fish(String name, double stamina, double perception, int hiringCost, int pay) {
        super(name, stamina, perception, hiringCost, pay);
    }
}
