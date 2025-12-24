import java.util.Scanner;
class Applicant
{
	String name;
	int score;
	Applicant(String name, int score)
	{
		this.name = name;
		this.score = score;
	}
	int getRankScore()
	{
		return score;
	}
}

class SportQuota extends Applicant
{
	SportQuota(String name, int score)
	{
		super(name, score);
	}
	
	int getRankScore()
	{
		return score+15;
	}
}

class DefenseQuota extends Applicant
{
	DefenseQuota(String name, int score)
	{
		super(name, score);
	}
	
	int getRankScore()
	{
		return score+10;
	}
}

class GeneralQuota extends Applicant
{
	GeneralQuota(String name, int score)
	{
		super(name, score);
	}
	
	int getRankScore()
	{
		return score;
	}
}

class NRIQuota extends Applicant
{
	NRIQuota(String name, int score)
	{
		super(name, score);
	}
	
	int getRankScore()
	{
		return score+20;
	}
	
	int getFees(int normalFees)
	{
		return normalFees*3;
	}
}

public class AppliNRIGenInh
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		Applicant[] arr = new Applicant[12];
		
		for(int i=0; i<12; i++)
		{
			System.out.println("Enter 1-Sport  2-Defense  3-General  4-NRI :");
			int choice = sc.nextInt();
			
			System.out.println("Enter name :");
			String name = sc.next();
			
			System.out.println("Enter Score :");
			int score = sc.nextInt();
			
			if(choice == 1)
			{
				arr[i] = new SportQuota(name, score);
			}
			else if(choice == 2)
			{
				arr[i] = new DefenseQuota(name, score);
			}
			else if(choice == 3)
			{
				arr[i] = new GeneralQuota(name, score);
			}
			else
			{
				arr[i] = new NRIQuota(name, score);
			}
		}
		
		for(int i=0; i<12; i++)
		{
			for(int j=0; j<12-i-1; j++)
			{
				if(arr[j].getRankScore() < arr[j+1].getRankScore())
				{
					Applicant temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
		for(int i=0; i<3; i++)
		{
			System.out.println((i+1)+". "+arr[i].name+"   Rank Score : "+arr[i].getRankScore());
		}
	}
}