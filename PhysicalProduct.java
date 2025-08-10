package com.java.lab.blc.june24;

public class PhysicalProduct extends Product
{
	private double shippingWeight;

	public PhysicalProduct(String name, double price, String category,double shippingWeight) {
		super(name, price, category);
		this.shippingWeight = shippingWeight;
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
		double tax = 8.0;
		double totalTax = getPrice()*tax/100;
		System.out.println("The total tax is "+totalTax);
		return 0;
	}
	public double calculateShippingCost()
	{
		double shippingPrice = shippingWeight*5.0;
//		System.out.println("The Shipping cost is "+shippingPrice);
		return shippingPrice;
	}

	@Override
	public String toString() {
		return "PhysicalProduct [shippingWeight=" + shippingWeight + " The shipping cost is "+calculateShippingCost()+"]"+super.toString();
	}
	
	

}
