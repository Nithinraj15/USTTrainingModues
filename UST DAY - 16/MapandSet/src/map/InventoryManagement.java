package map;

import java.util.HashMap;
import java.util.Map;

class InventoryManagement {
	private static Map<String,Integer> inventory = new HashMap<>();
	public static void addItem(String itemName, int quantity) {
		inventory.put(itemName, inventory.getOrDefault(itemName, 0) + quantity);
		System.out.println("Added " + quantity + " of item " + itemName + " to the inventory");
	}
	public static int getItemQuantity(String itemName) {
        return inventory.getOrDefault(itemName, -1);  // -1 means item not found
    }
	public static void UpdateitemQuantity(String itemName,int newQuantity) {
		if(inventory.containsKey(itemName)) {
			inventory.put(itemName, newQuantity);
			System.out.println("The item " + itemName + " is updated with new Quantity " + newQuantity);
		}
	}
	public static void displayInventory() {
	    if (inventory.isEmpty()) {
	        System.out.println("Your inventory is empty.");
	    } else {
	        System.out.println("Your current inventory is: ");
	        // Debug: Check if the map is populated
	        System.out.println("Inventory size: " + inventory.size());
	        
	        // Iterating and printing item names and quantities
	        for (Map.Entry<String, Integer> it : inventory.entrySet()) {
	            System.out.println(it.getKey() + ": " + it.getValue());
	        }
	    }
	}
	public static void main(String args[]) { 
		addItem("Apples", 10);
		addItem("Bananas", 5);
		addItem("Oranges", 8);
		
		int grapesQuantity = getItemQuantity("Grapes");
        if (grapesQuantity != -1) {
            System.out.println("Quantity of Grapes: " + grapesQuantity);
        } else {
            System.out.println("Grapes not found in inventory.");
        }
		
		UpdateitemQuantity("Apples",15);
		UpdateitemQuantity("Bananas",3);
	
		
		displayInventory();
		
	}
}
	
