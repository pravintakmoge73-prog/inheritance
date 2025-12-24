/*Create a base class Order with fields orderId and amount.
Subclass CODOrder adds a fixed delivery charge of ₹50.
Subclass OnlinePaymentOrder adds no delivery charge but gives 5% cashback.
 Write a program to calculate the final bill amount using overridden methods.
Explanation:
 Tests overriding with additional logic and conditional calculations in subclasses.
*/
import java.util.*;
public class OrderAppInh
{
	public static void main(String[] args)
	{
		CODOrder co = new CODOrder();
		co.setValue(101,450);
		co.getFinalBill();
		System.out.println();
		
		OnlinePaymentOrder oo = new OnlinePaymentOrder();
		oo.setValue(201,500);
		oo.getFinalBill();
		System.out.println();
	}
}
class Order
{
	int orderId;
	double amount;
	
	void setValue(int orderId,double amount)
	{
		this.orderId = orderId;
		this.amount = amount;
	}
	
	void getFinalBill()
	{
		System.out.println("Gives final bill wrt order type ");
	}
}

class CODOrder extends Order
{
	void getFinalBill()
	{
		System.out.println("COD order Bill Recipt :");
		double dilivaryCharge = 50 ;
		System.out.println("Final bill of Order "+orderId +" : "+(amount+dilivaryCharge));
	}
}

class OnlinePaymentOrder extends Order
{
	void getFinalBill()
	{
		System.out.println("Online Order Bill Recipt :");
		double cashback = amount*0.05;
		System.out.println("Final bill of Oreder "+orderId+" : "+(amount-cashback));
	}
}