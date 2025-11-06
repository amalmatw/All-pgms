package demo;

import java.util.Scanner;

 public class Member {
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Member1 m=new Member1();
		//Scanner sc=new Scanner(System.in);
	//	System.out.println("Enter name");
		m.name="sam";
	//	System.out.println("Enter Age");
		m.age=20;
	//	m.printdetails();
		
		Employee e=new Employee();
		e.specialization="Mcom";
		e.name="job";
		e.age=25;
		e.printdetails();
	//	e.printdetails();
		
		
		Manager n=new Manager();
		n.dept="Testing";
		n.name="tom";
		n.age=21;
		
//		n.printdetails2();
//		n.printdetails();
//		
		
		

	}
	
}


class Employee extends Member1
{
	String specialization;
	
	@Override 
	public void printdetails()
	{
	System.out.println("Specialization="+specialization);
	super.printdetails();
	}
	
	
	
}

class Manager extends Member1
{
	String dept;
	
	public void printdetails2()
	{
	System.out.println("department="+dept);	
	}
}

 class Member1
{
		String name;
		int age;
		
		public void printdetails()
		{
			System.out.println("name ="+name);
			System.out.println("age="+age);
		}
	
}
