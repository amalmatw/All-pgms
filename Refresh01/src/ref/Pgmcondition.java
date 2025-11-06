package ref;

import java.util.Scanner;

public class Pgmcondition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter number of enteries required");
		int n=sc.nextInt();
	
		System.out.println("Enter the age of person");
		for(int i=0; i<n;i++)
		{
			int a=sc.nextInt();
			
			if(a<18)
			{
				System.out.println("Minor");
			}
			else
			{
				System.out.println("Major");
			}
		}
	
	

	}

}
