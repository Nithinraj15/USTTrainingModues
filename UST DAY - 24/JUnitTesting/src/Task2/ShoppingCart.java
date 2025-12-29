package Task2;

import java.util.List;
import java.util.ArrayList;

public class ShoppingCart {
	private List<String> items;
	private double totalPrice;
	public ShoppingCart(){
		items = new ArrayList<>();
		totalPrice = 0.0;
	}
	public void addItem(String itemName, double price) {
		items.add(itemName);
		totalPrice += price;
	}
	public void removeItem(String itemName, double price) {
		if(items.contains(itemName)) {
			items.remove(itemName);
			totalPrice -= price;
		}
	}
	public int getItemCount() {
		return items.size();
	}
	public double getTotalPrice() {
		return totalPrice;
	}
}
//	public static void main(String[] args) {
//        ShoppingCart cart = new ShoppingCart();
//
//        cart.addItem("Laptop", 1000.00);
//        cart.addItem("Mouse", 25.50);
//        cart.addItem("Keyboard", 50.00);
//
//        System.out.println("Total Price: " + cart.getTotalPrice());
//        System.out.println("Item Count: " + cart.getItemCount());
//
//        cart.removeItem("Mouse", 25.50);
//
//        System.out.println("Total Price after removal: " + cart.getTotalPrice());
//        System.out.println("Item Count after removal: " + cart.getItemCount());
//	}


