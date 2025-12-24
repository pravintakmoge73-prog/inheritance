/* Create a base class Loan with fields amount and years.
HomeLoan has interest rate of 7%.
CarLoan has interest rate of 9%.
 Write a program to calculate and print EMI for both loans.
Explanation:
 Tests inheritance with customized formula calculations.
*/
import java.util.*;
public class LoanAppInh
{
	public static void main(String[] args)
	{
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter amount for Home Loane :");
		double loanAmount = sc.nextInt();
		System.out.println("Enter years :");
		int year = sc.nextInt();
		System.out.println("Enter loanId :");
		int loanId = sc.nextInt();
		HomeLoan hl = new HomeLoan();
		hl.setValue(loanId,year,loanAmount);
		hl.calEmi();
		hl.display();
		
		System.out.println("Enter amount for car Loane :");
		double loanAmount1 = sc.nextInt();
		System.out.println("Enter years :");
		int year1 = sc.nextInt();
		System.out.println("Enter loanId :");
		int loanId1 = sc.nextInt();
		CarLoan cl = new CarLoan();
		cl.setValue(loanId1,year1,loanAmount1);
		cl.calEmi();
		cl.display();
		
		
		
	}
}

class Loan
{
	int loanId;
	int year;
	double loanAmount;
	public void setValue(int loanId, int year,double loanAmount)
	{
		this.loanId=loanId;
		this.year =year;
		this.loanAmount=loanAmount;
	}
	
	public double calEmi()
	{
		return 0.0;
	}
	
	void display()
	{
		System.out.println("Loan ID : "+loanId);
		System.out.println("Years : "+year);
		System.out.println("EMI : +"+calEmi());
	}
}
class HomeLoan extends Loan
{
	public double calEmi()
	{
		double intRate = 0.07;
		int months = year*12;
		
		double pow = 1;
		for(int i=1; i<=months; i++)
		{
			pow = pow*(1+intRate);
		}
		
		double emi = (loanAmount*intRate*pow)/(pow-1);
		
		double temp = emi *100;
		int rounded = (int)(temp+0.5);
		double result = rounded/100;
		return result;
	}
}

class CarLoan extends Loan
{
	public double calEmi()
	{
		double intRate = 0.09;
		int months = year*12;
		
		double pow = 1;
		for(int i=1; i<=months; i++)
		{
			pow = pow * (1+intRate) ;
		}
		
		double emi = (loanAmount*intRate*pow)/(pow-1);
		
		double temp = emi * 100;
		int rounded = (int)(temp+0.5);
		double result = rounded /100 ;
		
		return result ;
	}
}