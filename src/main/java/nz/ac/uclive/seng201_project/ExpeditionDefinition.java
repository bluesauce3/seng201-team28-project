package nz.ac.uclive.seng201_project;

import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data model for a single expedition definition loaded from JSON.
 */
public class ExpeditionDefinition {
    public String id;
    public String name;
    public String introText;
    public String description;
    public String backgroundImage;
    public String startNodeId;
    public int minimumEvents = 5;
    public double payMultiplier = 1.0;
    public List<ExpeditionNode> nodes = new ArrayList<>();

    private transient Map<String, ExpeditionNode> nodeById;

    public void indexNodes() {
        nodeById = new HashMap<>();
        for (ExpeditionNode node : nodes) {
            if (node != null && node.id != null) {
                nodeById.put(node.id, node);
            }
        }
    }

    public ExpeditionNode getNode(String nodeId) {
        if (nodeById == null) {
            indexNodes();
        }
        return nodeById.get(nodeId);
    }

    public static class ExpeditionNode {
        public String id;
        public String text;
        public String backgroundImage;
        public boolean endExpedition;
        public List<ExpeditionOption> options = new ArrayList<>();
    }

    public static class ExpeditionOption {
        public String id;
        public String text;
        public String nextNodeId;
        public double staminaCost = 1.0;

        // Set baseSuccessChance < 0 for choices that do not require a success roll.
        public double baseSuccessChance = -1.0;
        public String stat = "Perception";
        public double statWeight = 6.0;
        public int minChance = 5;
        public int maxChance = 95;

        public ExpeditionOutcome success = new ExpeditionOutcome();
        public ExpeditionOutcome failure = new ExpeditionOutcome();
    }

    public static class ExpeditionOutcome {
        public String resultText = "";
        public int goldChange = 0;
        public double staminaChange = 0.0;
        public String nextNodeId;
        public boolean endExpedition = false;
    }
}
