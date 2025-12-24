/*Create a base class Staff with a method incrementSalary().
For TeachingStaff, salary increases by 15%.
For NonTeachingStaff, salary increases by 10%.
 Print new salaries using method overriding.
Explanation:
 This tests inheritance with percentage-based calculations in subclasses.
*/
import java.util.*;
public class StaffAppInh
{
	public static void main(String[] args)
	{
		TeachingStaff ts = new TeachingStaff();
		ts.setValue(20000);
		System.out.println("Salary of TeachingStaff get increased by : "+ts.incrementSalary());
		System.out.println();
		
		nonTeachingStaff nts = new nonTeachingStaff();
		nts.setValue(15000);
		System.out.println("Salary of Non-TeachingStaff get increased by :"+nts.incrementSalary());
		System.out.println();
	}
}
class Staff
{
	double salary;
	
	void setValue(double salary)
	{
		this.salary = salary;
	}
	
	double incrementSalary()
	{
		System.out.println("Salary increment ");
		return 0.0;
	}
}
class TeachingStaff extends Staff
{
	double incrementSalary()
	{
		return salary*0.15;
	}
}
class nonTeachingStaff extends Staff
{
	double incrementSalary()
	{
		return salary*0.10;
	}
}
