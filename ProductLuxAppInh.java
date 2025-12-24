/* Create base class Product with fields id, name, and basePrice.
LuxuryProduct adds 20% tax.
EssentialProduct adds 5% tax.
 Write a program to print final price using polymorphism.
Explanation:
 Tests inheritance where logic changes depending on product type.*/
 
import java.util.Scanner;
public class ProductLuxAppInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id name and BasePrice for five Products :");
		Product[] p = new Product[5];
		for(int i=0; i<5; i++)
		{
			p[i] = new Product();
			int id = sc.nextInt();
			String name = sc.next();
			double basePrice = sc.nextDouble();
			
			p[i].setValue(id, name, basePrice);
		}
		
		System.out.println("Enter Product id : ");
		int pId = sc.nextInt();
		Product selProduct = null;
		
		for(int i=0; i<p.length; i++)
		{
			if(p[i].id == pId)
			{
				selProduct = p[i];
				break;
			}
		}
		
		if(selProduct == null)
		{
			System.out.println("Product Not Found : ");
			return;
		}
		
		System.out.println("Enter 1 for Luxury and 2 For Essential :");
		int choice = sc.nextInt();
		Product FinalProduct;
		switch(choice)
		{
			case 1 :
				LuxuryProduct lx = new LuxuryProduct();
				lx.setValue(selProduct.id, selProduct.name, selProduct.basePrice);
				FinalProduct = lx ;
				break;
				
			case 2:
				EssentialProduct es = new EssentialProduct();
				es.setValue(selProduct.id, selProduct.name, selProduct.basePrice);
				FinalProduct = es;
				break;
				
			default :
				System.out.println("this is default Case .");
				return;
		}
		
		System.out.println("Selected Product Details : ");
		FinalProduct.display();
		sc.close();
	}
}

class Product
{
	int id ;
	String name;
	double basePrice;
	
	public void setValue(int id, String name, double basePrice)
	{
		this.id = id;
		this.name = name;
		this.basePrice = basePrice;
		
	}
	
	public double calGrossPrice()
	{
		return 0.0;
	}
	
	public void display()
	{
		System.out.println("Product ID : "+ id);
		System.out.println(" Product name : "+ name);
		System.out.println("Base Price : "+basePrice);
		System.out.println("Gross Price : "+calGrossPrice());
		System.out.println();
	}
}

class LuxuryProduct extends Product
{
	public double calGrossPrice()
	{
		return basePrice+(0.20*basePrice);
	}
}

class EssentialProduct extends Product
{
	public double calGrossPrice()
	{
		return basePrice+(0.05*basePrice);
	}
}
