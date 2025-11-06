package test123;

import java.util.Scanner;

public class Pgm2 {
	
	public static void main(String args[])
	{
		Student st=new Student();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of students");
		int n=sc.nextInt();
		st.details(n);
	}

}

class Student
{

	
	public void details(int n)
	{
		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter number of students");
//	     int n=sc.nextInt();
		String name[]=new String[n];
		int roll[]=new int[n];
		
		for(int i=0;i<n;i++)
		{
		System.out.println("Enter name of student");
		name[i]=sc.next();
		System.err.println("Enter Roll no");
		roll[i]=sc.nextInt();
		}
		
		System.out.println("Details of student");
		
		for(int i=0;i<n;i++)
		{
			System.out.println("Name --> "+name[i]);
			System.out.println("Roll No --> "+roll[i]);
		}
		
	
	}
}