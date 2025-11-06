package rough;

import java.util.Scanner;

class Member
{
	String name;
	int age;
	long ph;
	String add;
	int sal;
	
	Scanner sc=new Scanner(System.in);
	
	public void input()
	{
		System.out.println("Enter name");
		name=sc.next();
		System.out.println("Enter age");
		age=sc.nextInt();
		System.out.println("Enter phone number");
		ph=sc.nextInt();
		System.out.println("Enter address");
		add=sc.next();
		System.out.println("Enter salary");
		sal=sc.nextInt();
	}
	
	public void print()
	{
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Phone num :"+ph);
		System.out.println("Address :"+add);
		System.out.println("Salary :"+sal);
	}
	
}

class Employee extends Member
{
	public void details()
	{
		String spec = "Mechanical Engineer";
			
		System.out.println("Specialization : "+spec);
	}
}
class Manager extends Member
{
	public void details01() 
	{
	String dept = "Engineer department";
	
	System.out.println("Department : "+dept);
	}
}
public class Inherpgm {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Employee e=new Employee();
		Manager m=new Manager();
		
		
		e.input();
		m.input();
		e.details();
		e.print();
		m.details01();
		m.print();

	}

}
