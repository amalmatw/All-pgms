package rough;

import java.util.Scanner;

public class Schoolo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no: of entries req");
		int n=sc.nextInt();
		
		String a[]=new String[n];
		
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter the name of student");
			
			a[i]=sc.next();
		}
		System.out.println("Details of students");
		for(String b: a)
		{
			System.out.println(b);
		}

				
	}

}
