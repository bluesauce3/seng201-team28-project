package nz.ac.uclive.seng201_project;

/**
 * A class to hold the stats of an adventurer for display purposes.
 */
public class AdventurerStats {
    public String name;
    public String type;
    public double stamina;
    public double perception;
    public double strength;
    public double agility;
    public int hiringCost;
    public int pay;

    @Override
    public String toString() {
        return name +
                ": stamina=" + stamina +
                ", perception=" + perception +
                ", strength=" + strength +
                ", agility=" + agility +
                ", hiringCost=" + hiringCost +
                ", pay=" + pay;
    }

    /**
     * Sets the type of the adventurer based on JSON string.
     * @param json the JSON string with adventurer type.
     */
    public void setType(String json) {
        switch (json) {
            case "fishes" -> this.type = "Fish";
            case "humans" -> this.type = "Human";
            case "mythicals" -> this.type = "Mythical";
        }
    }
}
