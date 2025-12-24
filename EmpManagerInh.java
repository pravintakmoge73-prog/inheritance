/*Q6. Create class Employee with method getSalary().
Subclass Manager overrides method and adds bonus.**
Input
30000
5000
Output
Employee Salary: 30000
Manager Salary: 35000.*/
import java.util.Scanner;
class Employee
{
	String name;
	double salary;
	double bonus;
	
	Employee(String name, double salary, double bonus)
	{
		this.name = name ;
		this.salary = salary;
		this.bonus = bonus;
	}
	
	public double getSalary()
	{
		return 0.0;
	}
}
class Manager extends Employee
{
	Manager(String name, double salary, double bonus)
	{
		super(name, salary, bonus);
	}
	
	public double getSalary()
	{
		return salary+bonus;
	}
}

public class EmpManagerInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name :");
		String name = sc.next();
		System.out.println("Enter salary :");
		double salary = sc.nextDouble();
		System.out.println("Enter Bonus :");
		double bonus = sc.nextDouble();
		
		Manager m = new Manager(name, salary, bonus);
		System.out.println("Gross salary : " +m.getSalary());
		sc.close();
	}
}