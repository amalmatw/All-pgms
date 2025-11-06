package abcd;

import java.util.Scanner;

public class Member {
	String name;
	int age;
	long phno;
	String address;
	int sal;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name, age, phonenumber, address, salary in order");
		Member m=new Member();
		m.name=sc.next();
		m.age=sc.nextInt();
		m.phno=sc.nextLong();
		sc.nextLine();
		m.address=sc.nextLine();
		m.sal=sc.nextInt();
		m.printdetails();
		Employee1 e=new Employee1();
		Manager mn=new Manager();
		e.init();
		mn.init2();
		
		
	}
	public void printdetails()
	{
		System.out.println("The details are ");
		System.out.println(name);
		System.out.println(age);
		System.out.println(phno);
		System.out.println(address);
		System.out.println(sal);
		
		
	}
	
}
class Employee1 extends Member
{
	
public void init()
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter specialization");
	String specialization=sc.next();
	System.out.println(specialization);
	
	
}
	
}
class Manager extends Member
{
	public void init2()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter department");
		String dept=sc.next();
		System.out.println(dept);
		printdetails();
	}
	
}