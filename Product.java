

public abstract class Product 
{
private String name;
private double price;
private String category;

public Product(String name, double price, String category)
{
	if(price <=0)
	{
		System.err.println("Price cant be negative buddy ");
		System.exit(0);
	}
	this.name = name;
	this.price = price;
	this.category = category;
}
public abstract void applyDiscount(double percentage);
public abstract double calculateTax();


public void setPrice(double price)
{
	this.price = price;
}


public double getPrice()
{
	return price;
}

public String toString()
{
	return " The products Name is "+this.name+" the price is "+price+" and the category is "+category;
}

}
