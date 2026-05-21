package nz.ac.uclive.seng201_project;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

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
        this.name = name;
        this.cost = cost;
        this.stat = stat;
        this.operation = operation;
        this.effect = effect;
        imagePath = "file:src/main/resources/Images/" + name.toLowerCase().replaceAll(" ", "") + ".png";
    }

    public Item(Item other) {
        this.name = other.getName();
        this.cost = other.getCost();
        this.stat = other.getStat();
        this.operation = other.getOperation();
        this.effect = other.getEffect();
        this.imagePath = other.imagePath;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCost() {
        return (int) Math.round(cost);
    }

    /**
     * Sets image in the inventory or shop.
      * @param itemImageViewNode the {@code ImageView} node to set the item card on.
     */
    @Override
    public void setCard(Node itemImageViewNode) {
        ImageView itemImageView = (ImageView) itemImageViewNode;
        showItem(itemImageView);
        itemImageView.setImage(new Image(getImagePath()));
        itemImageView.setPickOnBounds(true);
    }

    /**
     * Hides the item from the inventory or shop.
     * @param itemImageView the {@code ImageView} node to hide the item card on.
     */
    public static void hideItem(Node itemImageView) {
        itemImageView.setVisible(false);
        itemImageView.setDisable(true);
    }
    /**
     * Shows the item in the inventory or shop.
     * @param itemImageView the {@code ImageView} node to show the item card on.
     */
    public static void showItem(Node itemImageView) {
        itemImageView.setVisible(true);
        itemImageView.setDisable(false);
    }

    /**
     * Apply item effects
     * @param adventurer the {@code Adventurer} to apply the item effects to.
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
     * @param adventurer the {@code Adventurer} to remove the item effects from.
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

    @Override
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