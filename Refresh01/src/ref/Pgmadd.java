package ref;

import java.util.Scanner;

public class Pgmadd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pgmadd p=new Pgmadd();
//		p.intake();
		p.print(p.intake());
		
	}
		public int intake()
		{
		System.out.println("Please enter 2 numbers");
		int sum=0;
		for(int i=0; i<2; i++)
		{
			int a;
			
			Scanner sc=new Scanner(System.in);
			a=sc.nextInt();
			sum=sum+a;
			
		}
		//System.out.println("sum="+sum);
		return sum;
		}
		public void print(int d)
		{
			
		System.out.println("Sum ="+d);
		}
		
	}


