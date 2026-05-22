package nz.ac.uclive.seng201_project;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * A class to hold the different types of items that can be bought in the shop.
 */
public class ItemTypes {

    public static final List<Item> types;
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        try {
            types = mapper.readValue(
            GameManager.class.getResourceAsStream("/jsons/items.json"),
                                new TypeReference<List<Item>>() {}
                        );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get an item by its name.
     * @param name the name of the item to get.
     * @return a new {@code Item} instance with the name.
     */
    public static Item getItemByName(String name) {
        for (Item item : types) {
            if (Objects.equals(item.getName(), name)) {
                return new Item(item);
            }
        }
        throw new Error("Item not found by name!!!");
    }

    /**
     * Get a random item.
     * @return a new {@code Item} instance with a random item.
     */
    public static Item getRandomItem() {
        Random rand = new Random();
        return new Item(types.get(rand.nextInt(types.size())));
    }
}
