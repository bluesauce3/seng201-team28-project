package nz.ac.uclive.seng201_project;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class to hold the definition of an expedition.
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

    /**
     * Indexes nodes by ID.
     */
    public void indexNodes() {
        nodeById = new HashMap<>();
        for (ExpeditionNode node : nodes) {
            if (node != null && node.id != null) {
                nodeById.put(node.id, node);
            }
        }
    }

    /**
     * Gets node by ID.
     * @param nodeId the ID of the node.
     * @return the node with that ID.
     */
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
        public double staminaCost = 1.0;
        public String nextNodeId;
        public String typeRequired;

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
