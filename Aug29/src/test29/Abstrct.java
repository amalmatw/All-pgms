package test29;

public class Abstrct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test2 t2=new Test2();
		t2.print();
		t2.abc();
		

	}

}

abstract class Test1
{
abstract public void abc();	
public void print()
{
System.out.println("Hello");	
}

}
class Test2 extends Test1
{
	@Override
	public void abc()
	{
		System.out.println("Hi");
	}
}