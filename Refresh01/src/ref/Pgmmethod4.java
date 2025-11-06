package ref;

import java.util.Scanner;

public class Pgmmethod4 {
	
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Pgmmethod4 p=new Pgmmethod4();
	
		System.out.println(p.add(a,b));
	}
	public int add(int c, int d)
	{
		int sum=0;
		sum=c+d;
		return sum;
		
	}

}
