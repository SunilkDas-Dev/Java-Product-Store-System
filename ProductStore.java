
import java.util.Scanner;

public class ProductStore 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the product type :");
		
		Product p = null;
		int choice = Integer.parseInt(sc.next());
		
		switch(choice)
		{
		case 1 :
		{
			System.out.println("Enter the product name ");
			sc.nextLine();
			String name = sc.nextLine();
			
			
			System.out.println("Enter the product price :");
			double price = Double.parseDouble(sc.next());
			
			System.out.println("Enter the category :");
			String category= sc.next();
			
			System.out.println("Enter the product license Key :");
			String licenseKey = sc.next();
			
			System.out.println("Enter the discount :");
			double discount = Double.parseDouble(sc.next());
			
			 p = new DigitalProduct(name, price, category, licenseKey);
			 p.applyDiscount(discount);
			 p.calculateTax();
			 System.out.println(p);
		}
		break ;
		case 2 :
		{
			System.out.println("Enter the product name ");
			sc.nextLine();
			String name = sc.nextLine();
			
			
			System.out.println("Enter the product price :");
			double price = Double.parseDouble(sc.next());
			
			System.out.println("Enter the category :");
			String category= sc.next();
			
			System.out.println("Enter the product weight  :");
			double weight = Double.parseDouble(sc.next());
			
			System.out.println("Enter the discount :");
			double discount = Double.parseDouble(sc.next());
			
			 p = new PhysicalProduct(name, price, category, weight);
			 p.applyDiscount(discount);
			 p.calculateTax();
//			 System.out.println("the shipping cost is "+calculateShippingCost());
			 System.out.println(p);
		}
		break ;
		default :
		{
			System.err.println(" Searched product not available....");
			System.err.println(" better luck next Time ");
		}
		
		}
		sc.close();

	}

}
