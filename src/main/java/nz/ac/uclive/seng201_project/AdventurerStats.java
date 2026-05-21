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
        switch (json) {
            case "fishes" -> this.type = "Fish";
            case "humans" -> this.type = "Human";
            case "mythicals" -> this.type = "Mythical";
        }
    }
}
