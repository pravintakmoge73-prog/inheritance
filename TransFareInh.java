import java.util.Scanner;
class Transport
{
	int distance;
	double baseFare;
	
	Transport(int distance, double baseFare)
	{
		this.distance=distance;
		this.baseFare=baseFare;
	}
	
	double calcFinalFare()
	{
		return 0.0;
	}
}
class Bus extends Transport
{
	boolean ac;
	Bus(int distance,double baseFare, boolean ac)
	{
		super(distance, baseFare);
		this.ac = ac;
	}
	
	double calcFinalFare()
	{
		double Fare = baseFare+(distance*5);
		if(ac)
		{
			Fare = Fare +(Fare * 0.20);
		}
		return Fare;
	}
}

class Train extends Transport
{
	boolean sleeper;
	Train(int distance,double baseFare, boolean sleeper)
	{
		super(distance, baseFare);
		this.sleeper=sleeper;
	}
	
	double calcFinalFare()
	{
		double Fare = baseFare+(distance*4);
		if(sleeper)
		{
			Fare = Fare +(Fare * 0.15);
		}
		return Fare;
	}
}

class Flight extends Transport
{
	boolean businessClass;
	double airtax;
	Flight(int distance,double baseFare, boolean businessClass, double airtax)
	{
		super(distance, baseFare);
		this.businessClass=businessClass;
		this.airtax = airtax;
	}
	
	double calcFinalFare()
	{
		double Fare = baseFare+ airtax + (distance*10);
		if(businessClass)
		{
			Fare = Fare +(baseFare * 0.40);
		}
		return Fare;
	}
}

public class TransFareInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		Transport[] t = new Transport[6];
		int busCount = 0, trainCount = 0, flightCount =0 ;
		for(int i=0; i<6; i++)
		{
			System.out.println("Enter choice 1-Bus 2-Train 3-Flight :");
			int choice = sc.nextInt();
			
			System.out.println("Enter Distance in km :");
			int distance = sc.nextInt();
			
			System.out.println("Enter baseFare :");
			double baseFare= sc.nextDouble();
			
			if(choice == 1)
			{
				System.out.println("want AC ? (True / false) :");
				boolean ac = sc.nextBoolean();
				
				t[i] = new Bus(distance, baseFare, ac);
				busCount++;
			}
			else if(choice == 2)
			{
				System.out.println(" want Sleeper Ticket ? (true / false) :");
				boolean sleeper = sc.nextBoolean();
				
				t[i] = new Train(distance, baseFare, sleeper);
				trainCount++;
			}
			else
			{
				System.out.println("Enter airport tax :");
				double airtax = sc.nextDouble();
				
				System.out.println("want businessClass ? (true / false) :");
				boolean businessClass = sc.nextBoolean();
				
				t[i] = new Flight(distance,baseFare,businessClass,airtax);
				flightCount++;
			}
		}
		
		double totalRevenue = 0;
		int highFareCount = 0;
		
		System.out.println("Bookings with fare > 20000 :");
		
		for(int i=0; i<6; i++)
		{
			double Fare = t[i].calcFinalFare();
			
			totalRevenue += Fare;
			
			if(Fare > 20000)
			{
				highFareCount++;
				System.out.println("Bookings "+(i+1)+" : Fare = "+Fare);
			}
			
		}
		System.out.println("\nTotal Revenue: " + totalRevenue);
        System.out.println("Number of bookings > 20000: " + highFareCount);
        System.out.println("Bus Bookings: " + busCount);
        System.out.println("Train Bookings: " + trainCount);
        System.out.println("Flight Bookings: " + flightCount);
	}
}