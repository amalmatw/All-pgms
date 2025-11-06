package test123;

public class Abstrn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A2 a2=new A2();
		a2.print();
		a2.start();

	}

}

abstract class A1
{
	abstract public void print();
	
	public void start()
	{
		System.out.println("New");
	}
}
class A2 extends A1
{
	@Override
	public void print()
	{
		System.out.println("Hello");
	}
}