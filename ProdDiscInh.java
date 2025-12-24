import java.util.Scanner;
class Product
{
	String name;
	double price;
	
	Product(String name, double price)
	{
		this.name = name;
		this.price = price;
	}
	double getFinalPrice()
	{
		return 0.0;
	}
}

class Electronics extends Product
{
	Electronics(String name, double price)
	{
		super(name, price);
	}
	double getFinalPrice()
	{
		double discount;
		if(price > 20000)
		{
			discount = price*0.18;
		}
		else
		{
			discount = price*0.10;
		}
		return price - discount;
	}
}

class Clothing extends Product
{
	double discount;
	boolean seasonalSale;
	Clothing(String name, double price, boolean seasonalSale)
	{
		super(name, price);
		this.seasonalSale = seasonalSale;
	}
	double getFinalPrice()
	{
		if(seasonalSale)
		{
			discount = price * 0.30;
		}
		else
		{
			discount = price * 0.05;
		}
		return price - discount;
	}
}

class Groceries extends Product
{
	boolean member;
	Groceries(String name, double price, boolean member)
	{
		super(name, price);
		this.member = member;
	}
	
	double getFinalPrice()
	{
		double discount;
		if(member)
		{
			discount = price * 0.03;
		}
		else
		{
			discount = 0.0;
		}
		return price - discount;
	}
}

public class ProdDiscInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		Product[] p = new Product[15];
		
		for(int i=0; i<15; i++)
		{
			System.out.println("ENter 1-Electronics 2-Clothing 3-Groceries ");
			int choice = sc.nextInt();
			
			System.out.println("ENter name :");
			String name = sc.next();
			
			System.out.println("Enter Price :");
			double price = sc.nextDouble();
			
			if(choice == 1)
			{
				p[i] = new Electronics(name, price);
			}
			else if(choice == 2)
			{
				System.out.println("Sale is seasonalSale ? (true/false) :");
				boolean seasonalSale = sc.nextBoolean();
				
				p[i] = new Clothing(name, price, seasonalSale);
			}
			else
			{
				System.out.println("is member ? (true/false) :");
				boolean member = sc.nextBoolean();
				
				p[i] = new Groceries(name, price, member);
			}
		}
		
		Product minItem = p[0];
		double minFinalPrice = p[0].getFinalPrice();
		double totalBill = 0 ;
		
		for(int i=0; i<15; i++)
		{
			totalBill += p[i].getFinalPrice();
			
			double currentFinalPrice = p[i].getFinalPrice();
			if(currentFinalPrice < minFinalPrice)
			{
				minFinalPrice = currentFinalPrice;
				minItem = p[i];
			}
		}
		System.out.println("----------------------");
		System.out.println("Details of Item with Minimum Final Price :");
		System.out.println("Name : "+minItem.name+"   Price : "+minItem.price+"   Final Price : "+minItem.getFinalPrice());
		System.out.println("**********************");
		System.out.println("Total Bill for all Items : "+totalBill);
		System.out.println("######################");
		System.out.println("Items where discount given > 1000 :");
		for(int i=0; i<15; i++)
		{
			if(p[i].getFinalPrice() - p[i].price > 1000)
			{
				System.out.println("Name : "+p[i].name+"  Price : "+p[i].price+" Final Price : "+p[i].getFinalPrice());
			}
		}
	}
}