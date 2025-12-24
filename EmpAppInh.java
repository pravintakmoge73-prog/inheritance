import java.util.*;
class Employee 
{
	String name;
	int salary; 
	
	void setValue(String name, int salary)
	{
		this.name = name;
		this.salary = salary;
	}
}
class Manager extends Employee
{
	double getbonus()
	{
		double bonus = salary*20/100 ;
		return bonus;
	}
	
}
class Developer extends Employee
{
	double getbonus()
	{
		double bonus = salary*10/100;
		return bonus;
	}
}

public class EmpAppInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Manager Salary :");
		int mSal=sc.nextInt();
		
		System.out.println("Enter Manager Name :");
		String mName = sc.next();
		
		Manager m = new Manager();
		m.setValue(mName,mSal);
		System.out.println("Total Salary of Manager = "+(mSal+m.getbonus()));
		
		System.out.println("Enter Developer Salary :");
		int dSal=sc.nextInt();
		System.out.println("Enter Developer Name :");
		String dName = sc.next();
		
		Developer d = new Developer();
		d.setValue(dName,dSal);
		System.out.println("Total Salary of Manager = "+(mSal+d.getbonus()));
		
	}
}