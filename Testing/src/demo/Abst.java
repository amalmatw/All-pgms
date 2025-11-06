package demo;

public class Abst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Two2 t=new Two2();
		t.printdetails();
		t.hello();

	}

}
abstract class One1
{
	abstract public void printdetails();
	
	public void hello()
	{
		System.out.println("ji");
	}
	
}

class Two2 extends One1
{
	@Override 
	public void printdetails()
	{
		System.out.println("hoiii");
	}
}