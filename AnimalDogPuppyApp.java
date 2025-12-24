/***Q2. Create classes Animal, Dog, Puppy using multilevel inheritance.
Input puppy name and age → print details.**
Input
Tommy
1
Output
Animal Sound: Some sound
Dog Sound: Bark
Puppy Name: Tommy
Puppy Age: 1
*/
import java.util.Scanner;
class Animal
{
	void sound()
	{
		System.out.println("Animale sound : Some sound");
	}
}
class Dog extends Animal
{
	void soundDog()
	{
		System.out.println("Dog sound : Bark");
	}
}
class Puppy extends Dog
{
	String name;
	int age;
	
	void inputSet(String name, int age)
	{
		this.name = name;
		this.age = age ;
	}
	
	void display()
	{
		System.out.println("Puppy name : "+name);
		System.out.println("Puppy Age : "+ age);
	}
}

public class AnimalDogPuppyApp
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name of Puppy :");
		String name = sc.next();
		System.out.println("Enter age of Puppy");
		int age = sc.nextInt();
		
		Puppy p = new Puppy();
		p.inputSet(name, age);
		p.sound();
		p.soundDog();
		p.display();
	}
}