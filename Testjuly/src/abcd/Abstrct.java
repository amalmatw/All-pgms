package abcd;

public class Abstrct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B aa=new B();
		aa.hello();

	}

}

abstract class A
{
	abstract public void hello();
	
	
	
		
	
}

class B extends A
{
	@Override
	public void hello()
	{
		System.out.println("hey");
	}
}