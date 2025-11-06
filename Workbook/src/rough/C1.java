package rough;

import java.util.Scanner;

public class C1 {
	
	public static void main(String args[])
	{
		System.out.println("Enter 3 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("1st one is greater");
			}
			else 
			{
				System.out.println("3rd one is greater");
			}
		}else
		{
			System.out.println("2nd one is greater");
		}
	}

}
