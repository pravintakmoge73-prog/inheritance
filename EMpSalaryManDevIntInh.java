import java.util.Scanner;
class Employee
{
	int id;
	String name;
	double baseSalary;
	
	Employee(int id, String name, double baseSalary)
	{
		this.id =id;
		this.name = name;
		this.baseSalary = baseSalary;
	}
	public double calculateSalary()
	{
		return 0.0;
	}
}
class Manager extends Employee
{
	int teamSize;
	double totalSalary;
	Manager(int id, String name, double baseSalary, int teamSize)
	{
		super(id, name, baseSalary);
		this.teamSize = teamSize;
	}
	public double calculateSalary()
	{
		double allowance = baseSalary*0.40;
		if(teamSize > 10)
		{
			double bonus = 10000;
			totalSalary = baseSalary + allowance + bonus;
		}
		else
		{
			totalSalary = baseSalary + allowance ;
		}
		return totalSalary;
	}
}

class Developer extends Employee
{
	int numOfProject;
	double totalSalary;
	Developer(int id, String name, double baseSalary, int numOfProject)
	{
		super(id, name, baseSalary);
		this.numOfProject = numOfProject;
	}
	public double calculateSalary()
	{
		double allowance = baseSalary*0.30;
		double totalSalary = baseSalary + allowance + (2000*numOfProject);
		return totalSalary;
	}
}

class Intern extends Employee
{
	Intern(int id, String name, double baseSalary)
	{
		super(id, name, baseSalary);
	}
	public double calculateSalary()
	{
		double stipend = baseSalary*0.50;
		double totalSalary = baseSalary + stipend;
		return totalSalary;
	}
}

public class EMpSalaryManDevIntInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		Employee[] emp = new Employee[10];
		
		for(int i=0; i<10; i++)
		{
			System.out.println("Enter 1 for Manager 2 for Developer and 3 for Intern :");
			int choice = sc .nextInt();
			
			System.out.println("Enter id :");
			int id = sc.nextInt();
			
			System.out.println("Enter name :");
			String name = sc.next();
			
			System.out.println("Enter Basic Salary :");
			double baseSalary = sc.nextDouble();
			
			if(choice == 1)
			{
				System.out.println("ENter team size :");
				int teamSize = sc.nextInt();
				emp[i] = new Manager(id, name, baseSalary, teamSize);
			}
			else if(choice == 2)
			{
				System.out.println("Enter number of Project :");
				int numOfProject = sc.nextInt();
				emp[i] = new Developer(id, name, baseSalary, numOfProject);
			}
			else
			{
				emp[i] = new Intern(id, name, baseSalary);
			}
		}
		int count = 0;
		Employee maxEmp = emp[0];
		double maxSalary = emp[0].calculateSalary();
		
		for(int i=0; i<10; i++)
		{
			double currentSal = emp[i].calculateSalary();
			if(currentSal > maxSalary)
			{
				maxSalary = currentSal;
				maxEmp = emp[i];
			}
			
			if(currentSal > 60000)
			{
				count ++;
			}
		}
		
		System.out.println();
		System.out.println("-----------------");
		System.out.println("ID : "+maxEmp.id);
		System.out.println("Name : "+maxEmp.name);
		System.out.println("Basic Salary : "+maxEmp.baseSalary);
		System.out.println("Gross Salary : "+maxSalary);
	}
}