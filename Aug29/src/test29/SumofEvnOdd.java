package test29;

import java.util.Scanner;

public class SumofEvnOdd {

	static int sume=0;
	static int sumo=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers");
		
	
		for(int i=0;i<5;i++)
		{
			int a=sc.nextInt();
			SumofEvnOdd.evn(a);
			SumofEvnOdd.odd(a);
					
		}

		System.out.println(sume);
		System.out.println(sumo);
	
		}
	
	public static int evn(int a)
	{
		
		//for(int b:a)
		if(a%2==0)
		{
				
		
		sume=sume+a;
		
		}
		return sume;
	}
	public static int odd(int a)
	{
		
	//	for(int c:a)
		if(a%2!=0)
		{
			
			sumo=sumo+a;
			
		}
		return sumo;
	}
		
	}


