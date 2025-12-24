/**Q1. Create a Person class and a Student class that extends Person.
Take input name & age from Person and marks from Student, then display all details.**
Input
Vivek
22
85
Output
Name: Vivek
Age: 22
Marks: 85*/
import java.util.Scanner;
class Person
{
	String name;
	int age;
	Person(String name, int age)
	{
		this.name = name ;
		this.age = age;
	}
}
class Student extends Person
{
	int[] marks;
	Student(String name, int age ,int[] marks)
	{
		super(name, age);
		this.marks=marks;
	}
	void display()
	{
		System.out.println("Name of Student : "+name);
		System.out.println("Age of Student : "+age);
		System.out.println("Maks of Student : ");
		for(int i=0; i<marks.length; i++)
		{
			System.out.println("Subject "+(i+1)+" : "+marks[i]);
		}
		
	}
}

public class PersonStudApp
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Number of Students : ");
		int n= sc.nextInt();
		Student[] s = new Student[n];
		for(int i=0; i<n; i++)
		{
			System.out.println("Enter name :");
			String name = sc.next();
			System.out.println("Enter age :");
			int age = sc.nextInt();
			System.out.println("Enter 3 subject marks : ");
			int[] marks = new int[3];
			for(int j=0; j<3; j++)
			{
				System.out.print("Mark of subject "+(j+1)+" : ");
				marks[j] = sc .nextInt();
			}
			
			s[i]=new Student(name, age, marks);
		}
		System.out.println("\n--- All Student Details ---");
        for (int i = 0; i < n; i++) {
            s[i].display();
			System.out.println();
        }
	}
}