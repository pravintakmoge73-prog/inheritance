/* Create a class Student with fields name and marks. Create subclass EngineeringStudent and MedicalStudent.
If marks >= 50, student passes. Otherwise fails.
 Display results for both types of students using an overridden method.


Explanation:
 This tests inheritance for common fields and customized result display logic.
*/
import java.util.*;
public class StudentMedAppInh
{
	public static void main(String[] args)
	{
		EngineeringStudent eng = new EngineeringStudent();
		eng.setValue("Studen1", 67);
		eng.getResult();
		
		MedicalStudent med = new MedicalStudent();
		med.setValue("Student2",45);
		med.getResult();
	}
}
class Student
{
	String name;
	int marks;
	
	void setValue(String name, int marks)
	{
		this.name = name;
		this.marks = marks;
	}
	void getResult()
	{
		if(marks>=50)
		{
			System.out.println(name + " has Passed");
		}
		else
		{
			System.out.println(name+" has Failed.");
		}
		System.out.println();
	}
}
class EngineeringStudent extends Student
{
	void getResult()
	{
		System.out.println("Result of Engineering Student :");
		super.getResult();
	}
}
class MedicalStudent extends Student
{
	void getResult()
	{
		System.out.println("Result of Medical Student :");
		super.getResult();
	}
}