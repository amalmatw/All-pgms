package abcd;

import java.util.ArrayList;
import java.util.Scanner;

public class School {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("The details of students");
		 Students st=new Students();
		 st.details();
		 
		

	}

}
class Students
{
	static class student
	{
	int roll;
	static String name;
	int percentage;
	
	student(int roll,String name,int percentage)
	{
		this.roll=roll;
		this.name=name;
		this.percentage=percentage;
	}
	}
	ArrayList<student> list=new ArrayList<>();
	
	public void details()
	{
		Scanner sc=new Scanner(System.in);
		
		for(int i=0; i<5 ;i++)
		{
			System.out.println("Please enter roll, name , percentage in order");
			int roll=sc.nextInt();
			String name=sc.next();
			int percentage=sc.nextInt();
			
			student sut=new student(roll, name, percentage);
			list.add(sut);
		}
		sc.close();
		
		System.out.println("Student details");
		for(student abc:list)
		{
			System.out.println(abc.roll);
			System.out.println(abc.name);
			System.out.println(abc.percentage);
		}
	}
		
}