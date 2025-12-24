import java.util.*;
public class ProductAppInh
{
	public static void main(String[] x)
	{
		Scanner sc = new Scanner(System.in);
		Electronics e = new Electronics(101,"Fan",1400);
		e.display();
		Clothing c = new Clothing(201,"T-Shirt",600);
		c.display();
	}
}
class Product
{
	int id;
	String name;
	int price;
	Product(int id,String name, int price)
	{
		this.id = id ;
		this.name = name ;
		this.price = price ;
	}
	
	double calFinalPrice()
	{
		return price;
	}
	void display() 
	{
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Final Price: " + calFinalPrice());
        System.out.println("----------------------");
    }
}
class Electronics extends Product
{
	Electronics(int id, String name, int price)
	{
		super(id, name, price);
	}
	
	double calFinalPrice()
	{
		return price-(price*0.10);
	}
}
class Clothing extends Product
{	
	Clothing(int id, String name, int price)
	{
		super(id, name, price);
	}
	
	double calFinalPrice()
	{
		return price-(price*0.20);
	}
}