import java.util.HashMap;
import java.util.Map;

public class TestHash {

    public static void main(String[] args) {

        Map<String, Integer> inventory = new HashMap<>();

        inventory.put("Laptop", 150);
        inventory.put("Mouse", 285);
        inventory.put("Keyboard", 350);
        inventory.put("Monitor", 112);

        System.out.println("Present inventory: " + inventory);

        int stockForMouse = inventory.get("Mouse");
        System.out.println("Stock for Mouse: " + stockForMouse);

        inventory.put("Laptop", 10);
        System.out.println("Updated inventory for Laptop: " + inventory.get("Laptop"));

        String productToCheck = "Keyboard";
        if (inventory.containsKey(productToCheck)) {
            System.out.println(productToCheck + " is in the inventory with a stock of " + inventory.get(productToCheck));
        } else {
            System.out.println(productToCheck + " is not in the inventory.");
        }

        inventory.remove("Monitor");
        System.out.println("Inventory after removing Monitor: " + inventory);
        System.out.println("Iterating through all products:");
        for (String product : inventory.keySet()) {
            System.out.println("Product= " + product + ", Stock= " + inventory.get(product));
        }
    }
}
