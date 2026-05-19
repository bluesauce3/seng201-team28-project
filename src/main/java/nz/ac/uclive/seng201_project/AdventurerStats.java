package nz.ac.uclive.seng201_project;

public class AdventurerStats {
    public String name;
    public String type;
    public double stamina;
    public double perception;
    public int hiringCost;
    public int pay;

    @Override
    public String toString() {
        return name +
                ": stamina=" + stamina +
                ", perception=" + perception +
                ", hiringCost=" + hiringCost +
                ", pay=" + pay;
    }

    public void setType(String json) {
        if (json.equals("fishes")) {
            this.type = "Fish";
        } else if (json.equals("humans")) {
            this.type = "Human";
        } else if (json.equals("mythicals")) {
            this.type = "Mythical";
        }
    }
}
