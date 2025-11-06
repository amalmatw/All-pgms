package test29;

import java.util.Scanner;

public class Outsider
{
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Employee m=new Employee();
		System.out.println("Enter name,age,phone,Address,sal, special of Employee");
		m.name=sc.next();
		m.age=sc.nextInt();
		m.phone=sc.nextInt();
		sc.nextLine();
		m.Address=sc.nextLine();
		
		m.sal=sc.nextInt();
		m.special=sc.next();
		Manager n=new Manager();
		System.out.println("Enter name,age,phone,Address,sal, dept of Manager");
		n.name=sc.next();
		n.age=sc.nextInt();
		n.phone=sc.nextInt();
		sc.nextLine();
		n.Address=sc.nextLine();
		
		n.sal=sc.nextInt();
		n.dept=sc.next();
		
		System.out.println("Employee details");
		m.printdetails();
		System.out.println("Mamanger details");
		n.printdetails();		

	}
	
	

}

class Member
{
	String name;
	int age;
	int phone;
	String Address;
	int sal;
	
	
	public void printdetails()
	{
		System.out.println("Name"+name);
		System.out.println("Age"+age);
		System.out.println("phone"+phone);
		System.out.println("Address"+Address);
		System.out.println("Salary"+sal);
	}
	
}

class Employee extends Member
{
	String special;
	

	@Override
	public void printdetails()
	{
		super.printdetails();
		System.out.println("Special"+special);
	}
	
}

class Manager extends Member
{
	String dept;
	
	@Override
	public void printdetails()
	{
		super.printdetails();
		System.out.println("Department"+dept);
	}
}
