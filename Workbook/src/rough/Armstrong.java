package rough;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int t=a;
		int sum=0;
		for(int i=0;i<=(a+1);i++)
		{
			int r=a%10;
			sum=sum+(r*r*r);
			a=a/10;
		}
		if(sum==t)
		{
			System.out.println("armstrong number");
		}
		else
		{
			System.out.println("not an armstrong number");
		}

	}

}
