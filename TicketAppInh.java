/*Create a class Ticket with method calculatePrice().
MovieTicket has 18% GST.
BusTicket has 5% GST.
 Print ticket price including tax using overridden methods.
Explanation:
 Tests method overriding with percentage-based calculations.
*/

import java.util.*;
public class TicketAppInh
{
	public static void main(String[] args)
	{
		MovieTicket mt = new MovieTicket(500);
		System.out.println("Total Price of Movie Ticket with GST : "+mt.calculatePrice());
		System.out.println();
		
		BusTicket bt = new BusTicket(350);
		System.out.println("Total price of Bus Ticket Include GST : "+bt.calculatePrice());
		System.out.println();
	}
}
class Ticket
{
	int ticketprice;
	Ticket(int ticketprice)
	{
		this.ticketprice = ticketprice;
	}
	double calculatePrice()
	{
		System.out.println("Ticket Price with GST .");
		return 0.0;
	}
}

class MovieTicket extends Ticket
{
	MovieTicket(int ticketprice)
	{
		super(ticketprice);
	}
	double calculatePrice()
	{
		return ticketprice+(ticketprice*0.18);
	}
}

class BusTicket extends Ticket
{
	BusTicket(int ticketprice)
	{
		super(ticketprice);
	}
	double calculatePrice()
	{
		return ticketprice+(ticketprice*0.05);
	}
}