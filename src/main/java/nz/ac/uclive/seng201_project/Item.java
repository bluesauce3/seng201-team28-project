package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.List;
import java.util.Objects;

public class Item extends Entity{

    private String name;
    private double cost;
    private List<String> stat;
    private List<String> operation;
    private List<Double> effect;

    @JsonIgnore
    private String imagePath;

    public static final Item BLANK = new Item("Blank", 0.0,null, null, null);

    public Item() {}

    public Item(
            String name,
            double cost,
            List<String> stat,
            List<String> operation,
            List<Double> effect
    ) {
        this.setName(name);
        this.setCost(cost);
        this.setStat(stat);
        this.setOperation(operation);
        this.setEffect(effect);
        imagePath = "file:src/main/resources/Images/" + name.toLowerCase().replaceAll(" ", "") + ".png";
    }

    public Item(Item other) {
        this.setName(other.getName());
        this.setCost(other.getCost());
        this.setStat(other.getStat());
        this.setOperation(other.getOperation());
        this.setEffect(other.getEffect());
        this.imagePath = other.imagePath;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return (int) Math.round(cost);
    }

    @Override
    public void setCard(Node itemImageViewNode) {
        ImageView itemImageView = (ImageView) itemImageViewNode;
        showItem(itemImageView);
        itemImageView.setImage(new Image(getImagePath()));
        itemImageView.setPickOnBounds(true);
    }

    public static void hideItem(Node itemImageView) {
        itemImageView.setVisible(false);
        itemImageView.setDisable(true);
    }
    public static void showItem(Node itemImageView) {
        itemImageView.setVisible(true);
        itemImageView.setDisable(false);
    }

    /**
     * Apply item effects
     */
    public void attach(Adventurer adventurer) {

        for (int i = 0; i < getStat().size(); i++) {

            String currentStat = getStat().get(i);
            String currentOperation = getOperation().get(i);
            double currentEffect = getEffect().get(i);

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

        for (int i = 0; i < getStat().size(); i++) {

            String currentStat = getStat().get(i);
            String currentOperation = getOperation().get(i);
            double currentEffect = getEffect().get(i);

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

    public String getImagePath() {
        if (imagePath == null) {
            imagePath = "file:src/main/resources/Images/" + getName().toLowerCase().replaceAll(" ", "") + ".png";
        }
        return imagePath;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getCost(double cost) {
        return (int) cost;
    }

    public List<String> getStat() {
        return stat;
    }

    public void setStat(List<String> stat) {
        this.stat = stat;
    }

    public List<String> getOperation() {
        return operation;
    }

    public void setOperation(List<String> operation) {
        this.operation = operation;
    }

    public List<Double> getEffect() {
        return effect;
    }

    public void setEffect(List<Double> effect) {
        this.effect = effect;
    }
}