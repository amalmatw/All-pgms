package abcd;

import java.util.Scanner;

public class Member {

	String name;
	int age;
	long phno;
	String Address;
	int salary;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name, age, phonenumber, address, salary,spec of employee");
		
		Employee emp=new Employee();
		emp.name=sc.next();
		emp.age=sc.nextInt();
		emp.phno=sc.nextLong();
		sc.nextLine();
		emp.Address=sc.nextLine();
		
		emp.salary=sc.nextInt();
		sc.nextLine();
		emp.spec=sc.next();
		System.out.println("Enter name, age, phonenumber, address, salary,dept of Manager");
		Manager mn=new Manager();
		mn.name=sc.next();
		mn.age=sc.nextInt();
		mn.phno=sc.nextLong();
		sc.nextLine();
		mn.Address=sc.nextLine();
		
		mn.salary=sc.nextInt();
		sc.nextLine();
		mn.dept=sc.next();
		
		emp.hello();
		emp.printdetails();
		
		mn.hey();
		mn.printdetails();
		
	}
	
	public void printdetails()
	{
		System.out.println("Name ="+name);
		System.out.println("Age ="+age);
		System.out.println("phno ="+phno);
		System.out.println("Address ="+Address);
		System.out.println("Salary ="+salary);
		
	}

}

class Employee extends Member
{
	String spec;
	
	public void hello()
	{
		System.out.println("---Employee---");
		System.out.println("Spec ="+spec);
	}
}

class Manager extends Member
{
	String dept;
	
	public void hey()
	{

		System.out.println("---Manager---");
		System.out.println("dept ="+dept);
	}
}