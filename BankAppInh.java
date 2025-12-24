/*Create a class BankAccount with a method calculateInterest(). Create subclasses SavingsAccount (interest rate 5%) and CurrentAccount (interest rate 3%).
 Calculate interest for different account types and display it.
*/

import java.util.*;
class BankAccount
{
	String name;
	double balance;
	
	public BankAccount(String name, double balance)
	{
		this.name=name;
		this.balance=balance;
	}
	
	double calculateInterest()
	{
		System.out.println("Calculating Simple Interest :");
		return 0.0 ;
	}
}
class SavingsAccount extends BankAccount
{
	double intRate = 0.05;
	
	SavingsAccount(String name, double balance)
	{
		super(name, balance);
	}
	
	double calculateInterest()
	{
		return balance*intRate;
	}
}
class CurrentAccount extends BankAccount
{
	double intRate = 0.03;
	
	CurrentAccount(String name, double balance)
	{
		super(name, balance);
	}
	double calculateInterest()
	{
		return balance*intRate;
	}
}

public class BankAppInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		SavingsAccount sv = new SavingsAccount("Pravin",5000);
		System.out.println("Saving Account Interest: "+sv.calculateInterest());
		
	    CurrentAccount ca = new CurrentAccount("Tusahr",4500);
		System.out.println("Current Account Interest : "+ca.calculateInterest());
		
		sc.close();
		
	}
}