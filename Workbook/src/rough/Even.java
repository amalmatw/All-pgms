package rough;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Scanner Sc=new Scanner(System.in);
	System.out.println("Enter the number of enteries needed");
	int n=Sc.nextInt();
	
	for(int i=0;i<n;i++)
	{
	System.out.println("Enter a number");
	int a=Sc.nextInt();
	
	if(a%2==0)
	{
		System.out.println("Even number");
	}
	else
	{
		System.out.println("odd number"); 
	}
	}
	
	}
}
