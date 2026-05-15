package nz.ac.uclive.seng201_project;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An adventurer the player can have in their <code>Guild</code> to go on expeditions.
 * Each has a name and different stats that will affect their impact on the expedition.
 * Can hold an <code>Item</code> which can affect the adventurer
 */
public class Adventurer {
    /**
     * A name so adventurers can easily be told apart.
     */
    private String name;
    private String type;
    /**
     * Adventurer stats and costs are stored in this map
     * @Stamina How far an adventurer can explore during an expedition.
     * @Perception How likely an adventurer is to find certain items or gold during an expedition.
     * @HiringCost How much an adventurer costs to hire (paid the first
     * time they join the 'team', this cost is waived for the starting adventurers).
     * @Pay How much an adventurer must be paid per expedition.
     */
    private final Map<String, Number> stats = new HashMap<String, Number>();
    /**
     * Item currently attached to adventurer - if no item attached, return null
     */
    private List<Item> items = new ArrayList<Item>();

    private final Map<String, Map<String, String>> typeMap = Map.of(
            "Fish", Map.of(
                    "color", "linear-gradient(to bottom, #4ECF97, #0F6649)"
            ),
            "Human", Map.of(
                    "color", "linear-gradient(to bottom, #23C0DB, #0F6270)"
            ),
            "Mythical", Map.of(
                    "color", "linear-gradient(to bottom, #4230FF, #180F85)"
            )
    );

    public Adventurer(String name, String type, double stamina, double perception, int hiringCost, int pay) {
        this.name = name;
        this.type = type;

        stats.put("Stamina", stamina);
        stats.put("Perception", perception);
        stats.put("Hiring Cost", hiringCost);
        stats.put("Pay", pay);

        //make items list of length 3
        items.add(null);
        items.add(null);
        items.add(null);
    }

    public Adventurer(AdventurerStats adventurerStats) {
        this(
                adventurerStats.name,
                adventurerStats.type,
                adventurerStats.stamina,
                adventurerStats.perception,
                adventurerStats.hiringCost,
                adventurerStats.pay
        );
    }

    public Adventurer(Adventurer other) {
        this(
                other.name,
                other.type,
                other.stats.get("Stamina").doubleValue(),
                other.stats.get("Perception").doubleValue(),
                other.stats.get("Hiring Cost").intValue(),
                other.stats.get("Pay").intValue()
        );
    }

    public void setItem(Item item) {
        if (item == null) {
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i) == null) {
                items.set(i, item);
                item.attach(this);
                return;
            }
        }
        System.err.println("ITEMS FULL");
    }

    public void setItem(Item item, int index) {
        if (item == null || index < 0 || index >= items.size()) {
            return;
        }
        Item currentItem = items.get(index);
        if (currentItem != null) {
            currentItem.remove(this);
        }
        items.set(index, item);
        item.attach(this);
    }

    public List<Item> getItems() {
        return items;
    }

    public Item removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        Item item = items.get(index);
        if (item != null) {
            item.remove(this);
            items.set(index, null);
        }
        return item;
    }

    public Number getStat(String stat) {
        return stats.get(stat);
    }

    public void setStat(String stat, Number newValue) {
        stats.replace(stat, newValue);
    }

    public void setAdventurerCard(VBox adventurer) {
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImage = (ImageView) children.getFirst();
        HBox itemImages = (HBox) children.get(1);
        children.getLast().setVisible(true);
        //format the adventurer card
        String cardColor = typeMap.get(type).get("color");
        adventurer.setStyle(
                        "-fx-background-color: " + cardColor + ";" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 18;"
        );
        resetBorder(adventurer);
        setImagesAndStats(children, adventurerImage, itemImages);
    }

    public static void resetBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.rgb(79, 194, 247),
                BorderStrokeStyle.SOLID,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
    }

    public static void setSelectedBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.YELLOW,
                BorderStrokeStyle.SOLID,
                new CornerRadii(14),
                new BorderWidths(3)
        )));
    }
    public static void setBlankBorder(VBox adventurerBox) {
        adventurerBox.setBorder(new Border(new BorderStroke(
                Color.TRANSPARENT,
                BorderStrokeStyle.SOLID,
                new CornerRadii(0),
                new BorderWidths(0)
        )));
    }

    private void setImagesAndStats(List<Node> children, ImageView adventurerImage, HBox itemImages) {
        String adventurerFilename = name.toLowerCase().replaceAll(" ", "") + ".png";
        adventurerImage.setImage(new Image("file:src/main/resources/Images/" + adventurerFilename));
        boolean noItems = true;
        for (int i = 0; i < items.size(); i++) {
            String itemFilename;
            if (items.get(i) != null) {
                itemFilename = items.get(i).getName().toLowerCase().replaceAll(" ", "") + ".png";
                noItems = false;
            } else {
                itemFilename = "blank.png";
            }

            ImageView itemImage = (ImageView) itemImages.getChildren().get(i);
            itemImage.setImage(new Image("file:src/main/resources/Images/" + itemFilename));
        }
        if (noItems) {
            itemImages.setStyle("-fx-background-color: transparent;");
        } else {
            itemImages.setStyle(
                    "-fx-background-color: #ffffff49; " +
                            "-fx-background-radius: 8;");
            itemImages.setMaxWidth(100);
        }
        List<Node> statLabels = children.subList(2, 7);
        List<Object> statValues = List.of(
                name,
                stats.get("Stamina"),
                stats.get("Perception"),
                stats.get("Hiring Cost"),
                stats.get("Pay"));
        List<String> statNames = List.of(
                "",
                "Stamina: ",
                "Perception: ",
                "Hiring Cost: ",
                "Pay: "
        );
        for (int j=0; j<statLabels.size(); j++) {
            Label stat = (Label) statLabels.get(j);
            stat.setText(statNames.get(j) + statValues.get(j).toString());
        }
    }

    public static void setBlankAdventurerCard(VBox adventurer) {
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImage = (ImageView) children.getFirst();
        HBox itemImages = (HBox) children.get(1);
        //format the adventurer card
        adventurer.setStyle("-fx-background-color: rgba(255,255,255,0.05)");
        itemImages.setStyle("-fx-background-color: transparent;");
        Image blank = new Image("file:src/main/resources/Images/" + "blank.png");
        adventurerImage.setImage(blank);
        for (Node itemImage : itemImages.getChildren()) {
            ((ImageView)itemImage).setImage(new Image("file:src/main/resources/Images/blank.png"));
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

    @Override
    public String toString() {
        return name + " Adventurer";
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public static void resetEffects(VBox adventurerVbox) {
        HBox items = (HBox) adventurerVbox.getChildren().get(1);
        for (Node item : items.getChildren()) {
            item.setEffect(null);
        }
    }

    public static void setSelectedEffect(VBox adventurerVbox, int selectedItemIndex) {
        HBox items = (HBox) adventurerVbox.getChildren().get(1);
        items.getChildren()
                .get(selectedItemIndex)
                .setEffect(new DropShadow(BlurType.ONE_PASS_BOX, Color.BLACK, 2, 10, 0, 0));
    }
}