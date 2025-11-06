package test123;

import java.util.Scanner;

public class Working {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Employee em=new Employee();
		Manager mn=new Manager();
		System.out.println("Enter name, age, phone, address, salary,specialization of employee");
		em.name=sc.next();
		em.age=sc.nextInt();
		em.phone=sc.nextInt();
		em.address=sc.nextLine();
		sc.nextLine();
		em.sal=sc.nextInt();
		em.specialization=sc.next();
		
		System.out.println("Enter name, age, phone, address, salary, department of Manager");

		mn.name=sc.next();
		mn.age=sc.nextInt();
		mn.phone=sc.nextInt();
		mn.address=sc.nextLine();
		sc.nextLine();
		mn.sal=sc.nextInt();
		mn.dept=sc.next();
		
		System.out.println("Employee details---->");
		em.print();
		em.emp();
		
		System.out.println("Manager details-->");
		mn.print();
		mn.man();

	}
	
	

}
class Members
{
	String name;
	int age;
	int phone;
	String address;
	int sal;
	
	
	
	public void print()
	{
		System.out.println("Name"+name);
		System.out.println("Age"+age);
		System.out.println("Phone"+phone);
		System.out.println("Address"+address);
		System.out.println("Salary"+sal);
		
		
	}
}

class Employee extends Members
{
	String specialization;
	
	public void emp()
	{
		System.out.println("---Employee---");
		System.out.println("Specialization"+specialization);
	}
	
	
}
class Manager extends Members
{
	String dept;
	
	public void man()
	{
		System.out.println("---Manager---");
		System.out.println("Department"+dept);
	}
	
	
}