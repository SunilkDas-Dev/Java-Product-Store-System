

public class DigitalProduct extends Product 
{
	private String licenseKey;
	public DigitalProduct(String name, double price, String category, String licenseKey)
	{
		super(name,price,category);
		this.licenseKey=licenseKey;
		
	}
	@Override
	public void applyDiscount(double percentage) 
	{
		double discount =getPrice();
		System.out.println("original price :"+discount);
		discount  = (getPrice()* percentage)/100;
		System.out.println("The discount is "+discount);
		setPrice(this.getPrice()-discount);
		System.out.println(" Updated price :"+this.getPrice());
		
		
	}
	@Override
	public double calculateTax()
	{
		double tax = 5.0;
		double totalTax = getPrice()*tax/100;
		System.out.println("The total tax is "+totalTax);
		return 0;
	}
	@Override
	public String toString() {
		return "DigitalProduct [licenseKey=" + licenseKey + "]"+super.toString();
	}
	
	
	

}
