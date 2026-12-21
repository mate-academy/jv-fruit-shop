package core.basesyntax.db;

import java.util.HashMap;
import java.util.Map;

public class Storage {
    private static final Map<String, Integer> FRUITS = new HashMap<>();

    public static int getQuantity(String fruit) {
        if (fruit == null) {
            throw new RuntimeException("Fruit can't be null");
        }
        return FRUITS.getOrDefault(fruit, 0);
    }

    public static void setQuantity(String fruit, int quantity) {
        if (fruit == null || fruit.isBlank()) {
            throw new RuntimeException("Invalid fruit name");
        }
        if (quantity < 0) {
            throw new RuntimeException("Quantity can't be negative: " + quantity);
        }
        FRUITS.put(fruit, quantity);
    }

    public static Map<String, Integer> getFruits() {
        return Map.copyOf(FRUITS);
    }

}
