package nz.ac.uclive.seng201_project;

import java.util.List;
import java.util.Objects;

public class Item {

    public String name;
    public double cost;
    public List<String> stat;
    public List<String> operation;
    public List<Double> effect;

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
            System.out.println(currentStat);
            String currentOperation = operation.get(i);
            double currentEffect = effect.get(i);

            if (Objects.equals(currentOperation, "+")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat).doubleValue() + currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat).doubleValue() - currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat).doubleValue() * currentEffect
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
                        adventurer.getStat(currentStat).doubleValue() - currentEffect
                );

            } else if (Objects.equals(currentOperation, "-")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat).doubleValue() + currentEffect
                );

            } else if (Objects.equals(currentOperation, "*")) {

                adventurer.setStat(
                        currentStat,
                        adventurer.getStat(currentStat).doubleValue() / currentEffect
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
}