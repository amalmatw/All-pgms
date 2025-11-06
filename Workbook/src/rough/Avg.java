package rough;

import java.util.Scanner;

public class Avg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		Avg av=new Avg();
		System.out.println("Average ="+av.avg(a, b, c));

	}
	public float avg(int a,int b,int c)
	{
		float avg=(a+b+c)/3;
		
		return avg;
		
	}

}
