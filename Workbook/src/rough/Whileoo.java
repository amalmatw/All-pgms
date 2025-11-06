package rough;

import java.util.Scanner;

public class Whileoo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entries needed");
		int n=sc.nextInt();
		
		
		int i=0;
		while(i<n)
		{
		System.out.println("Enter your age");
		int a=sc.nextInt();
			if(a>=18)
			{
				System.out.println("Major");
			}
			else
			{
				System.out.println("Minor");
			}
			i++;
		}
		
		
	
		

	}

}
