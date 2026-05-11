package nz.ac.uclive.seng201_project;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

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
    private Item item;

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

        this.item = null;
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

    public void setItem(Item item) {
        removeItem();
        this.item = item;
        item.attach(this);
    }

    public void removeItem() {
        if (item != null) {item.remove(this);}
        item = null;
    }

    public Number getStat(String stat) {
        System.err.println(stat);
        return stats.get(stat);
    }

    public void setStat(String stat, Number newValue) {
        stats.replace(stat, newValue);
    }

    public void setAdventurerCard(VBox adventurer) {
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImage = (ImageView) children.getFirst();
        ImageView itemImage = (ImageView) children.get(1);
        //format the adventurer card
        String cardColor = typeMap.get(type).get("color");
        adventurer.setStyle(
                        "-fx-background-color: " + cardColor + ";" +
                        "-fx-background-radius: 14;" +
                        "-fx-padding: 18;"
        );
        resetBorder(adventurer);
        setImagesAndStats(children, adventurerImage, itemImage);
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

    private void setImagesAndStats(List<Node> children, ImageView adventurerImage, ImageView itemImage) {
        String adventurerFilename = name.toLowerCase().replaceAll(" ", "") + ".png";
        String itemFilename;
        if (item != null) {
            itemFilename = item.getName().toLowerCase().replaceAll(" ", "") + ".png";
        } else {itemFilename = "blank.png";}
        adventurerImage.setImage(new Image("file:src/main/resources/Images/" + adventurerFilename));
        itemImage.setImage(new Image("file:src/main/resources/Images/" + itemFilename));
        List<Node> statLabels = children.subList(2, 7);
        List<Object> statValues = List.of(
                name,
                stats.get("Stamina"),
                stats.get("Perception"),
                stats.get("Hiring Cost"),
                stats.get("Pay"));
        for (int j=0; j<statLabels.size(); j++) {
            Label stat = (Label) statLabels.get(j);
            stat.setText(stat.getText() + statValues.get(j).toString());
        }
    }

    public static void setBlankAdventurerCard(VBox adventurer) {
        List<Node> children = adventurer.getChildren();
        ImageView adventurerImage = (ImageView) children.getFirst();
        ImageView itemImage = (ImageView) children.get(1);
        //format the adventurer card
        adventurer.setStyle("-fx-background-color: rgba(255,255,255,0.05)");
        Image blank = new Image("file:src/main/resources/Images/" + "blank.png");
        adventurerImage.setImage(blank);
        itemImage.setImage(blank);
        for (int j=2; j<children.size(); j++) {
            Node child = children.get(j);
            if (child instanceof Label) {
                Label stat = (Label) children.get(j);
                stat.setText("");
            } else if (child instanceof HBox) {
                child.setVisible(false);
            }

        }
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
}