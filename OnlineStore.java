public class OnlineStore
{
	private Product[] inventory;
	private int itemCount;
	
	public OnlineStore(int capacity)
	{
		inventory=new Product[capacity];
		itemCount=0;
	}
	
	public void addProduct(Product product)
	{
		if(itemCount < inventory.length)  // Fixed: changed <= to <
		{
			inventory[itemCount]=product;
			itemCount++;
			System.out.println("Product added successfully: " + product.getName());
		}
		else
		{
			System.out.println("Inventory is Full");
		}
	}
	
	public void updateQuantity(int productId, int newQuantity)
	{
		boolean found = false;
		for(int i=0; i<itemCount; i++)
		{
			if(inventory[i].getId() == productId)
			{
				int oldQuantity = inventory[i].getQuantity();
				inventory[i].setQuantity(newQuantity);
				System.out.println("Product ID " + productId + " quantity updated from " + oldQuantity + " to " + newQuantity);
				found = true;
				break;  // Exit loop once found
			}
		}
		if(!found)
		{
			System.out.println("Product with ID " + productId + " not found");
		}
	}
	
	public void searchProductByName(String productName)
	{
		boolean found = false;
		for(int i=0; i<itemCount; i++)
		{
			if(inventory[i].getName().equals(productName))  // Fixed: changed == to .equals()
			{
				System.out.println("Product found:");
				System.out.println(inventory[i].displayInfo());
				found = true;
			}
		}
		if(!found)
		{
			System.out.println("Product '" + productName + "' not found in inventory");
		}
	}
	
	public void displayInventory()
	{
		System.out.println("\n=== INVENTORY ===");
		if(itemCount == 0)
		{
			System.out.println("No products in inventory");
		}
		else
		{
			for(int i=0; i<itemCount; i++)
			{
				System.out.println(inventory[i].displayInfo());
				System.out.println("----------------");
			}
		}
	}
	
	public void calculateTotalValue()
	{
		double totalValue = 0.0;
		for(int i=0; i<itemCount; i++)
		{
			// Fixed: multiply price by quantity to get total value
			totalValue += inventory[i].getPrice() * inventory[i].getQuantity();
		}
		System.out.println("Total Inventory Value: $" + totalValue);
	}
}