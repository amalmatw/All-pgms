package abcd;

public class Methodover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test2 t2=new Test2();
		t2.t1();

	}

}

class Test1
{
	public void t1()
	{
		System.out.println("hello");
		
	}
	
}
class Test2 extends Test1
{
	@Override
	public void t1()
	{
		System.out.println("hii");
		super.t1();
	}
}