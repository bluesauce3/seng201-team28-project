package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Item {

    public String name;
    public double cost;
    public List<String> stat;
    public List<String> operation;
    public List<Double> effect;

    @JsonIgnore
    private Image image;

    public static final Item BLANK = new Item("Blank", 0.0,null, null, null);

    public Item() {}

    public Item(
            String name,
            double cost,
            List<String> stat,
            List<String> operation,
            List<Double> effect
    ) {
        this.name = name;
        this.cost = cost;
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
        image = new Image("file:src/main/resources/Images/" + name.toLowerCase().replaceAll(" ", "") + ".png");
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return (int) Math.round(cost);
    }

    /**
     * Apply item effects
     */
    public void attach(Adventurer adventurer) {

        for (int i = 0; i < stat.size(); i++) {

            String currentStat = formatStatForAdventurer(stat.get(i));
            String currentOperation = operation.get(i);
            double currentEffect = effect.get(i);

            if (Objects.equals(currentOperation, "+")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) + currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) - currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) * currentEffect
                );
            }
        }
    }

    /**
     * Remove item effects
     */
    public void remove(Adventurer adventurer) {

        for (int i = 0; i < stat.size(); i++) {

            String currentStat = formatStatForAdventurer(stat.get(i));
            String currentOperation = operation.get(i);
            double currentEffect = effect.get(i);

            if (Objects.equals(currentOperation, "+")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) - currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) + currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat) / currentEffect
                );
            }
        }
    }

    public int getCostAsInt() {
        return (int) cost;
    }

    public String formatStatForAdventurer(String stat) {
        return Character.toUpperCase(stat.charAt(0)) + stat.substring(1);
    }

    public Image getImage() {
        return image;
    }
}