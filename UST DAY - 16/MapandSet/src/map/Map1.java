package map;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product id= " + id + ", name= " + name + ", price= " + price;
    }
}

public class Map1 {
    public static void main(String args[]) {
        System.out.println("=========HashMap===========");
        
        // Creating HashMap to store product details by ID
        HashMap<Integer, Product> productCatalog = new HashMap<>();
        productCatalog.put(101, new Product(101, "Cloth", 1340.21));
        productCatalog.put(102, new Product(102, "Stationary", 23.32));
        productCatalog.put(103, new Product(103, "MobilePhones", 14999.90));
        productCatalog.put(104, new Product(104, "Appliances", 24999.90));
        
        System.out.println("The product 101 is available? " + productCatalog.containsKey(101));
        System.out.println("The product 999 is available? " + productCatalog.containsKey(999));

        // Retrieve and print product with ID 101
        Product product101 = productCatalog.get(101);
        System.out.println("Retrieved product with ID 101: " + product101);

        // Remove product with ID 102 and display it
        System.out.println("Removing the product: " + productCatalog.remove(102));

        // Display all products
        for (Map.Entry<Integer, Product> MapEntry : productCatalog.entrySet()) {
            System.out.println(MapEntry.getKey() + " --> " + MapEntry.getValue());
        }

        System.out.println("=========TreeMap===========");

        // Creating TreeMap to store inventory levels
        TreeMap<Integer, Integer> inventoryLevels = new TreeMap<>();
        inventoryLevels.put(101, 5);
        inventoryLevels.put(102, 1);
        inventoryLevels.put(103, 4);
        inventoryLevels.put(104, 2);

        // Example of updating the inventory level
        int productIdToUpdate = 103;  // Product ID to update
        int newQuantity = 10;         // New quantity for the product
        
        // Check if the product ID exists before updating
        if (inventoryLevels.containsKey(productIdToUpdate)) {
            inventoryLevels.put(productIdToUpdate, newQuantity);  // Update the quantity
            System.out.println("Updated quantity of product ID " + productIdToUpdate + " to " + newQuantity);
        } else {
            System.out.println("Product ID " + productIdToUpdate + " not found.");
        }

        // Retrieve and print updated quantity for product ID 103
        System.out.println("The updated quantity of product ID 103 is: " + inventoryLevels.get(103));

        // Display all inventory levels
        for (Map.Entry<Integer, Integer> TreeEntry : inventoryLevels.entrySet()) {
            System.out.println("Id: " + TreeEntry.getKey() + " --> " + "Quantity: " + TreeEntry.getValue());
        }

        // Display the product ID with the lowest and highest key
        System.out.println("The product ID that has the lowest key: " + inventoryLevels.firstKey());
        System.out.println("The product ID that has the highest key: " + inventoryLevels.lastKey());
    }
}
