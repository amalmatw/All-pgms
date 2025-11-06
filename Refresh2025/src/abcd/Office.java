package abcd;

import java.util.ArrayList;
import java.util.Scanner;

public class Office {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee();
		
		e.details();

	}

}
class Employee
{
	static class Staff
	{
		int empid;
		String name;
		String desig;
		int sal;
		
		Staff(int empid, String name, String desig, int sal)
		{
			this.empid=empid;
			this.name=name;
			this.desig=desig;
			this.sal=sal;
		}
		
		
	}
	
	ArrayList<Staff> list=new ArrayList<>();
	
	
	
	public void details()
	{
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<2;i++)
		{
		System.out.println("Please enter the details in the order 1. empid, 2. name, 3. desig, 4. sal");
		
		int empid=sc.nextInt();
		String name=sc.next();
		String desig=sc.next();
		int sal=sc.nextInt();
		
		Staff s=new Staff(empid, name, desig, sal);
		list.add(s);
		
		}
		sc.close();
		
		System.out.println("The details are");
		for (Staff abc:list)
		{
			System.out.println(abc.empid);
			System.out.println(abc.name);
			System.out.println(abc.desig);
			System.out.println(abc.sal);
		}
		
	}
	
	
}