import java.util.Scanner;
class vehical
{
	String brand;
	String model;
	double basePrice;
	
	vehical(String brand, String model, double basePrice)
	{
		this.brand = brand;
		this.model = model;
		this.basePrice = basePrice;
	}
	public double calculatePremium()
	{
		return basePrice * 0.05;
	}
}
class car extends vehical
{
	boolean airbags;
	car(String brand, String model,double basePrice,boolean airbags)
	{
		super(brand, model, basePrice);
		this.airbags = airbags;
	}
	
	public double calculatePremium()
	{
		double premium = super.calculatePremium();
		if(airbags)
		{
			premium += premium*0.12;
		}
		else
		{
			premium += premium*0.05;
		}
		return premium;
	}
}
class bike extends vehical
{
	boolean abs;
	bike(String brand, String model,double basePrice,boolean abs)
	{
		super(brand, model, basePrice);
		this.abs = abs;
	}
	
	public double calculatePremium()
	{
		double premium = super.calculatePremium();
		if(abs)
		{
			premium += premium*0.08;
		}
		else
		{
			premium += premium*0.03;
		}
		return premium;
	}
}

public class VehiPremiumInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		vehical[] v = new vehical[3];
		
		for(int i=0; i<3; i++)
		{
			System.out.println("Enter 1 for car and 2 for bike :");
			int choice = sc.nextInt();
			
			System.out.println("Enter Brand :");
			String brand = sc.next();
			
			System.out.println("Enter Model :");
			String model = sc.next();
			
			System.out.println("Enter Base Price :");
			double basePrice = sc.nextDouble();
			
			if(choice == 1)
			{
				System.out.println("Airbags present in vehical ? (true/false) :");
				boolean airbags = sc.nextBoolean();
				v[i] = new car(brand, model, basePrice, airbags);
			}
			else
			{
				System.out.println("ABS present in vehical ? (true/false)");
				boolean abs = sc.nextBoolean();
				v[i] = new bike(brand, model, basePrice, abs);
			}
		}
		vehical maxVehical = v[0];
		double maxPremium = v[0].calculatePremium();
		
		for(int i=0; i<3; i++)
		{
			double currentPrem = v[i].calculatePremium();
			if(currentPrem > maxPremium)
			{
				maxPremium = currentPrem;
				maxVehical = v[i];
			}
		}
		
		System.out.println();
		System.out.println("-----------------------");
		System.out.println("Vehical with heighest Premium :");
		System.out.println("Brand : "+maxVehical.brand);
		System.out.println("Model : "+maxVehical.model);
		System.out.println("Base Price : "+maxVehical.basePrice);
		System.out.println("Premium : "+maxPremium);
	}
}
