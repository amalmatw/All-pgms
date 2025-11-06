package abcd;

import java.util.Scanner;

public class Averageof3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("Enter 3 numbers");
Scanner sc=new Scanner(System.in);
float a=sc.nextInt();
float b=sc.nextInt();
float c=sc.nextInt();
Averageof3 a3=new Averageof3();
a3.avg(a,b,c);
	}
	public void avg(float a, float b, float c)
	{
		float d=(a+b+c)/3;
		System.out.println(d);
	}

}
