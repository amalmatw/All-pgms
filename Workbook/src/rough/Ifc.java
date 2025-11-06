package rough;

import java.util.Scanner;

interface I3
{
	public void add();
}
interface I4 extends I3
{
	public void sub();
}
public class Ifc implements I4 {

	int a,b;
	int sum=0;
	int sub=0;
	
	@Override
	public void add()
	{
		sum=a+b;
		System.out.println("Sum :"+sum);
	}
	
	@Override
	public void sub()
	{
		sub=a-b;
		System.out.println("Sub :"+sub);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Ifc c=new Ifc();
		I3 d=new Ifc();
		I4 e=new Ifc();
		System.out.println("Enter 2 numbers");
		c.a=sc.nextInt();
		c.b=sc.nextInt();
		
		d.add();
		e.add();e.sub();
		c.add();c.sub();
		

	}

}
