package rough;

import java.util.Scanner;

public class Sumint {

	int sum=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sumint s=new Sumint();
		s.sumo();

	}
	
	public void sumo()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		for(int i=0;i<a;i++)
		{
			int r=a%10;
			a=a/10;
			sum=sum+r;
			
		}
		System.out.println("The sum of digits of number: "+sum);
	}

}
