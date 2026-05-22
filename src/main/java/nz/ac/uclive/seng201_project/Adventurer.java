package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * An adventurer the player can have in their <code>Guild</code> to go on expeditions.
 * Each has a name and different stats that will affect their impact on the expedition.
 * Can hold an <code>Item</code> which can affect the adventurer
 */
public class Adventurer extends Entity {

    private final String type;
    /**
     * Adventurer stats and costs are stored in this map
     * @Stamina How far an adventurer can explore during an expedition.
     * @Perception How likely an adventurer is to find certain items or gold during an expedition.
     * @Strength How strong the adventurer is.
     * @Agility How agile the adventurer is.
     * @HiringCost How much an adventurer costs to hire (paid the first
     * time they join the 'team', this cost is waived for the starting adventurers).
     * @Pay How much an adventurer must be paid per expedition.
     */
    private final Map<String, Double> stats = new HashMap<>();
    private final Map<String, Double> baseStats = new HashMap<>();
    /**
     * Item currently attached to adventurer - if no item attached, return null
     */
    private final List<Item> items = new ArrayList<>();
    private String imagePath;
    private boolean locked = false;

    public static Adventurer BLANK = new Adventurer("", "None", -1, -1, -1, -1, -1, -1);

    private final Map<String, Map<String, String>> typeMap = Map.of(
            "Fish", Map.of(
                    "color", "linear-gradient(to bottom, #4ECF97, #0F6649)"
            ),
            "Human", Map.of(
                    "color", "linear-gradient(to bottom, #23C0DB, #0F6270)"
            ),
            "Mythical", Map.of(
                    "color", "linear-gradient(to bottom, #4230FF, #180F85)"
            ),
            "None", Map.of(
                    "color", "rgba(255,255,255,0.05)"
            )
    );

    /**
     * Constructor for Adventurer.
     * @param name the name of the adventurer
     * @param type the type of the adventurer
     * @param stamina the stamina of the adventurer
     * @param perception the perception of the adventurer
     * @param strength the strength of the adventurer
     * @param agility the agility of the adventurer
     * @param hiringCost the cost to hire the adventurer
     * @param pay the pay required for the adventurer per expedition
     */
    public Adventurer(String name, String type, double stamina, double perception, double strength, double agility, double hiringCost, double pay) {
        this.setName(name);
        this.type = type;

        stats.put("Stamina", stamina);
        stats.put("Perception", perception);
        stats.put("Strength", strength);
        stats.put("Agility", agility);
        stats.put("Hiring Cost", hiringCost);
        stats.put("Pay", pay);

        baseStats.putAll(stats);

        //make items list of length 3
        items.add(null);
        items.add(null);
        items.add(null);

        imagePath = "file:src/main/resources/Images/" + name.toLowerCase().replaceAll(" ", "") + ".png";
    }

    /**
     * Constructor for Adventurer using AdventurerStats.
     * @param adventurerStats the AdventurerStats object.
     */
    public Adventurer(AdventurerStats adventurerStats) {
        this(
                adventurerStats.name,
                adventurerStats.type,
                adventurerStats.stamina,
                adventurerStats.perception,
                adventurerStats.strength,
                adventurerStats.agility,
                adventurerStats.hiringCost,
                adventurerStats.pay
        );
    }

    /**
     * Constructor for Adventurer using another Adventurer.
     * @param other the Adventurer object to copy.
     */
    public Adventurer(Adventurer other) {
        this(
                other.getName(),
                other.type,
                other.stats.get("Stamina"),
                other.stats.get("Perception"),
                other.stats.get("Strength"),
                other.stats.get("Agility"),
                other.stats.get("Hiring Cost"),
                other.stats.get("Pay")
        );
    }

    /**
     * Attaches an item to the adventurer.
     * @param item the item to attach.
     */
    public void attachItem(Item item) {
        if (item == null) {
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i) == null) {
                items.set(i, item);
                recalculateStats();
                return;
            }
        }
        System.err.println("ITEMS FULL");
    }

    /**
     * Attaches an item to the adventurer at an index.
     * @param item the item to attach.
     * @param index the index of where the item should go.
     * @return the item that was at that index.
     */
    public Item attachItem(Item item, int index) {
        if (item == null || index < 0 || index >= items.size()) {
            return null;
        }
        Item currentItem = items.get(index);
        items.set(index, item);
        recalculateStats();
        return currentItem;
    }

    public List<Item> getItems() {
        return items;
    }

    /**
     * Removes an item from the adventurer at an index.
     * @param index the index of the item to remove.
     * @return the item that was removed.
     */
    public Item removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        Item item = items.get(index);
        if (item != null) {
            items.set(index, null);
            recalculateStats();
        }
        return item;
    }

    /**
     * Recalculates the adventurer's stats based on attached items.
     */
    private void recalculateStats() {
        stats.clear();
        stats.putAll(baseStats);
        for (Item item : items) {
            if (item != null) {
                item.attach(this);
            }
        }
    }

    /**
     * Gets the value of a stat.
     * @param stat the name of the stat.
     * @return the value of the stat.
     */
    public double getStat(String stat) {
        return stats.get(stat);
    }

    /**
     * Sets the value of a stat.
     * @param stat the name of the stat.
     * @param newValue the new value of the stat.
     */
    public void setStat(String stat, double newValue) {
        stats.replace(stat, newValue);
    }

    /**
     * Sets the adventurer card in the shop.
     * @param adventurerVBox the VBox of the adventurer card.
     */
    @Override
    public void setCard(Node adventurerVBox) {
        VBox adventurer = (VBox) adventurerVBox;
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImageView = (ImageView) children.getFirst();
        HBox itemImagesHBox = (HBox) children.get(1);
        children.getLast().setVisible(true);
        //format the adventurer card
        String cardColor = typeMap.get(type).get("color");
        adventurer.setStyle(
                        "-fx-background-color: " + cardColor + ";" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 18;"
        );
        resetBorder(adventurer);
        setImagesAndStats(children, adventurerImageView, itemImagesHBox);
        if (locked) {
            setRestingBorder(adventurer);
            Label nameLabel = (Label) children.get(2);
            nameLabel.setText("\uD83D\uDD12 " + nameLabel.getText());
        }
    }

    /**
     * Resets the border of the adventurer.
     * @param adventurerBox the VBox of the adventurer.
     */
    public static void resetBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.rgb(79, 194, 247),
                BorderStrokeStyle.SOLID,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
    }

    /**
     * Sets the border of the adventurer when selected.
     * @param adventurerBox the VBox of the adventurer.
     */
    public static void setSelectedBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.YELLOW,
                BorderStrokeStyle.SOLID,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
    }

    /**
    * Sets the border of the adventurer when resting.
    * @param adventurerBox the VBox of the adventurer.
    */
    public static void setRestingBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.ORANGE,
                BorderStrokeStyle.DASHED,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
    }

    /**
     * Sets the border of the adventurer to blank.
     * @param adventurerBox the VBox of the adventurer.
     */
    public static void setBlankBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.TRANSPARENT,
                BorderStrokeStyle.SOLID,
                new CornerRadii(0),
                new BorderWidths(0)
        )));
    }

    /**
     * Sets the images and stats of the adventurer card.
     * @param children the children of the adventurer VBox.
     * @param adventurerImageView the ImageView of the adventurer.
     * @param itemImageViews the HBox containing the item ImageViews.
     */
    private void setImagesAndStats(List<Node> children, ImageView adventurerImageView, HBox itemImageViews) {
        adventurerImageView.setImage(new Image(imagePath));
        boolean noItems = true;
        for (int i = 0; i < items.size(); i++) {
            Node itemImageView = itemImageViews.getChildren().get(i);
            Item item = items.get(i);
            if (item != null) {
                item.setCard(itemImageView);
                noItems = false;
            } else {
                Item.hideItem(itemImageView);
            }
        }
        if (noItems) {
            itemImageViews.setVisible(false);
        } else {
            itemImageViews.setVisible(true);
            itemImageViews.setStyle(
                    "-fx-background-color: #ffffff49; " +
                            "-fx-background-radius: 8;");
            itemImageViews.setMaxWidth(100);
        }
        Label nameLabel = (Label) children.get(2);
        nameLabel.setText(getName());

        setStatLabel(children, "Stamina", stats.get("Stamina"));
        setStatLabel(children, "Perception", stats.get("Perception"));
        setStatLabel(children, "Strength", stats.get("Strength"));
        setStatLabel(children, "Agility", stats.get("Agility"));
        setStatLabel(children, "Hiring Cost", stats.get("Hiring Cost"));
        setStatLabel(children, "Pay", stats.get("Pay"));
    }


    /**
     * Sets the value of a stat label on the adventurer card.
     * @param children the children of the adventurer VBox.
     * @param statName the name of the stat.
     * @param value the value of the stat.
     */
    private void setStatLabel(List<Node> children, String statName, Double value) {
        if (value == null) {
            return;
        }
        String prefix = statName + ":";
        for (Node child : children) {
            if (child instanceof Label label && label.getText() != null && label.getText().startsWith(prefix)) {
                label.setText(statName + ": " + String.format("%.1f", value));
                return;
            }
        }
    }

    /**
     * Sets the adventurer card to blank.
     * @param adventurerVBox the VBox of the adventurer card.
     */
    public static void setBlankCard(Node adventurerVBox) {
        VBox adventurer = (VBox) adventurerVBox;
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImage = (ImageView) children.getFirst();
        HBox itemImages = (HBox) children.get(1);
        //format the adventurer card
        adventurer.setStyle("-fx-background-color: rgba(255,255,255,0.05)");
        itemImages.setVisible(false);
        adventurerImage.setImage(new Image(Item.BLANK.getImagePath()));
        for (Node itemImage : itemImages.getChildren()) {
            Item.hideItem((ImageView) itemImage);
        }
        for (int j=2; j<children.size(); j++) {
            Node child = children.get(j);
            if (child instanceof Label) {
                Label stat = (Label) children.get(j);
                stat.setText("");
            } else if (child instanceof HBox) {
                child.setVisible(false);
            }

        }
        setBlankBorder(adventurer);
    }

    public String getImagePath() {
        return imagePath;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    /**
     * Resets the effects on the items.
     * @param adventurerVbox the VBox of the adventurer card.
     */
    public static void resetEffects(VBox adventurerVbox) {
        HBox items = (HBox) adventurerVbox.getChildren().get(1);
        for (Node item : items.getChildren()) {
            item.setEffect(null);
        }
    }

    /**
     * Changes visual of selected item in the adventurer card.
     * @param adventurerVbox the VBox of the adventurer card.
     * @param selectedItemIndex the index of the selected item.
     */
    public static void setSelectedItemEffect(VBox adventurerVbox, int selectedItemIndex) {
        HBox items = (HBox) adventurerVbox.getChildren().get(1);
        items.getChildren()
                .get(selectedItemIndex)
                .setEffect(new DropShadow(BlurType.ONE_PASS_BOX, Color.BLACK, 2, 10, 0, 0));
    }

    @Override
    public String toString() {
        return "Adventurer: " + getName();
    }

    public String getType() {
        return type;
    }

    @Override
    public int getCost() {
        return (int) getStat("Hiring Cost");
    }

    /**
     * Changes the base adventurer stats
     * @param stat the stat to change
     * @param change the amount to change the stat by
     */
    public void changeAdventurersBaseStats(String stat, double change) {
        baseStats.replace(stat, baseStats.get(stat) + change < 0 ? 0 : baseStats.get(stat) + change);
        recalculateStats();
    }
}