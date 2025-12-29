package Task2;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class ShoppingCartTest {
	private ShoppingCart cart;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
		
	}

	@Before
	public void setUp() throws Exception {
		cart = new ShoppingCart();
		System.out.println("Setting up a new shopping cart for a test...");
	}

	@After
	public void tearDown() throws Exception {
		System.out.println("Cleaning up shopping cart resources after test...");
	}

//	@SuppressWarnings("deprecation")
	@Test
	public void testAddItem() {
		cart.addItem("Laptop", 1000.00);
        cart.addItem("Mouse", 25.50);
        cart.addItem("Keyboard", 50.00);
        assertEquals("Item count should be 3",3, cart.getItemCount());
        assertEquals("Total price should be 1025.50",1075.50, cart.getTotalPrice(),0.001);
	}

	@Test
	public void testRemoveItem() {
		cart.addItem("Laptop", 1000.00);
        cart.addItem("Mouse", 25.50);
        cart.addItem("Keyboard", 50.00);
		
		cart.removeItem("Mouse", 25.50);
		assertEquals("Item count should be 2 after removal",2,cart.getItemCount());
		assertEquals("Updated total price should be 1025.50",1050.00, cart.getTotalPrice(),0.001);
	}

	 @Test
	    public void testEmptyCartInitially() {
	        assertEquals("Cart should be empty initially", 0, cart.getItemCount());
	        assertEquals("Total price should be 0 initially", 0.0, cart.getTotalPrice(), 0.001);
	    }
}
