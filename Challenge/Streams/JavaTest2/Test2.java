import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

class Item {
	private String name;
	private double price;

	public Item(String name, double price) {
		this.name = name;
        this.price = price;
	}

	public String getName() {
		return name;
	}

	public double getPrice() {
		return price;
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
        if(this==null||getClass() != o.getClass())return false;
        Item items = (Item) o;
		return Objects.equals(name, items.name);
	}

	@Override
	public int hashCode() {
		
		return Objects.hash(name);
	}
}

public class ShoppingCart {
	private Set<Item> items;

	public ShoppingCart() {
		this.items = new HashSet<>();
	}

	public void addItem(Item item) {
        items.add(item);
	}

	public int getItemCount() {
		int size = items.size();
		return size;
	}
}