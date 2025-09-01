public class TestProduct
{
	public static void main(String args[])
	{
		System.out.println("=== Online Store Management System ===\n");
		
		OnlineStore olsr = new OnlineStore(5);
		Product el1 = new Electronic(12542, "Fan", 4500.00, 25, "Panasonic");
		Product cl1 = new Clothing(15245, "T-Shirt", 2500.00, 20, "Medium");  // Fixed typo: "Median" to "Medium"
		Product b1 = new Books(53641, "Oliver Twist", 1000.00, 30, "Charles Dickens");  // Fixed author name
		
		System.out.println("Adding products to inventory...");
		olsr.addProduct(el1);
		olsr.addProduct(cl1);
		olsr.addProduct(b1);
		
		System.out.println("\nInitial inventory:");
		olsr.displayInventory();
		
		System.out.println("\nUpdating T-Shirt quantity...");
		olsr.updateQuantity(15245, 15);
		
		System.out.println("\nSearching for 'Fan'...");
		olsr.searchProductByName("Fan");
		
		System.out.println("\nUpdated inventory:");
		olsr.displayInventory();
		
		System.out.println("\nCalculating total inventory value...");
		olsr.calculateTotalValue();
		
		// Additional test cases
		System.out.println("\n=== Additional Tests ===");
		System.out.println("Searching for non-existent product...");
		olsr.searchProductByName("Laptop");
		
		System.out.println("\nTrying to update non-existent product...");
		olsr.updateQuantity(99999, 10);
	}
}