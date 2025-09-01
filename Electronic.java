public class Electronic extends Product
{
	private String brand;
	
	public Electronic(int id,String name,double price,int quantity,String brand)
	{
		super(id,name,price,quantity);
		this.brand=brand;
	}
	public String getBrand()
	{
		return this.brand;
	}
	@Override
	public String displayInfo()
	{
		return (super.displayInfo()+"\n"+"Electronic Brand : "+getBrand());
	}
	
}