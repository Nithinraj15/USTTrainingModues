package map;

import java.util.HashMap;
import java.util.Map;

public class Product1 {
	String productName;
	double productPrice;
	public static void main(String args[]) {
		HashMap <String, Double> map = new HashMap<>();
		map.put("Laptop", 1200.00);
		map.put("mouse", 25.50);
		map.put("Keyboard", 75.00);
		map.put("Calculator", 124.78);
		map.put("Printer", 2000.99);
		for(Map.Entry<String, Double> mapen : map.entrySet()) {
			System.out.println("Product: " + mapen.getKey() + ", Price: $" + mapen.getValue());
		}
	}
}
