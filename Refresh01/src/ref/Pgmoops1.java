package ref;

import java.util.Scanner;

public class Pgmoops1 {

	int roll;
	String name;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a roll number & name");
		Pgmoops1 p=new Pgmoops1();
		p.getdetails(sc.nextInt(), sc.next());
		p.printdetails();
		

	}
	public void getdetails(int roll, String name)
	{
		
		this.roll=roll;
		this.name=name;
	}
	public void printdetails()
	{
		System.out.println("Roll No"+roll);
		System.out.println("Name"+name);
	}

}
