package nz.ac.uclive.seng201_project;

/**
 * Human adventurers have higher <code>perception</code> than other adventurers because of their superior intelligence.
 * They have lower <code>stamina</code> though, because they are not made for the ocean.
 */
public class Human extends Adventurer {

    public Human(String name, double stamina, double perception, int hiringCost, int pay) {
        super(name, stamina, perception, hiringCost, pay);
    }
}
