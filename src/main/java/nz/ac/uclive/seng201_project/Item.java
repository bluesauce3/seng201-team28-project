package nz.ac.uclive.seng201_project;

import java.util.List;
import java.util.Objects;

public class Item {

    public String name;
    public double cost;
    public List<String> stat;
    public List<String> operation;
    public List<Double> effect;
    public String description;

    public Item() {}

    public Item(
            String name,
            double cost,
            List<String> stat,
            List<String> operation,
            List<Double> effect,
            String description
    ) {
        this.name = name;
        this.cost = cost;
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return (int) Math.round(cost);
    }

    public String getDescription() {
        return description;
    }

    /**
     * Apply item effects
     */
    public void use(Adventurer adventurer) {

        for (int i = 0; i < stat.size(); i++) {

            String currentStat = stat.get(i);
            String currentOperation = operation.get(i);
            double currentEffect = effect.get(i);

            if (Objects.equals(currentOperation, "+")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) + currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) - currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) * currentEffect
                );
            }
        }
    }

    /**
     * Remove item effects
     */
    public void remove(Adventurer adventurer) {

        for (int i = 0; i < stat.size(); i++) {

            String currentStat = stat.get(i);
            String currentOperation = operation.get(i);
            double currentEffect = effect.get(i);

            if (Objects.equals(currentOperation, "+")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) - currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) + currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        (double) adventurer.getStat(currentStat) / currentEffect
                );
            }
        }
    }

    public int getCostAsInt() {
        return (int) cost;
    }
}