package Task2;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class ShoppingCartTests {
    private ShoppingCart cart;
    @BeforeEach
    public void setUp() {
        cart = new ShoppingCart(); 
        System.out.println("Setting up a new shopping cart for a test...");
    }
    @AfterEach
    public void tearDown() {
        System.out.println("Cleaning up shopping cart resources after test...");
    }
    @Test
    public void testAddItem() {
        cart.addItem("Laptop", 1000.00);
        cart.addItem("Mouse", 25.50);
        assertEquals(2, cart.getItemCount(), "Item count should be 2");
        assertEquals(1025.50, cart.getTotalPrice(), "Total price should be 1025.50");
    }

    @Test
    public void testRemoveItem() {
        cart.addItem("Laptop", 1000.00);
        cart.addItem("Mouse", 25.50);
        cart.addItem("Keyboard", 50.00);
        
        cart.removeItem("Mouse", 25.50);
        
        assertEquals(2, cart.getItemCount(), "Item count should be 2 after removal");
        assertEquals(1050.00, cart.getTotalPrice(), "Total price should be 1050.00 after removal");
    }

    @Test
    public void testEmptyCartInitially() {
    	
        assertEquals(0, cart.getItemCount(), "Cart should be empty initially");
        assertEquals(0.0, cart.getTotalPrice(), "Total price should be 0 initially");
    }
}
