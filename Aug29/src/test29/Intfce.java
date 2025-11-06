package test29;

public class Intfce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tests t1=new Tests();
		t1.print1();
		t1.print2();
		t1.print3();
		
		I1 w=new Tests();
		w.print1();
		System.out.println(w.a);
		
		Tasks t2=new Tasks();
		t2.print1();
		w.time();

	}

}
interface I1
{
	int a=20;
	public void print1();
	default void time()
	{
		System.out.println("haha");
	}
}
interface I2
{
	public void print2();
}
interface I3 extends I2
{
	
	public void print3();
}
class Tests implements I1,I3
{
	@Override
	public void print1()
	{
		System.out.println("Hey");
	}

	@Override
	public void print2() {
		System.out.println("Hello");
		
	}

	@Override
	public void print3() {
		System.out.println("Hi");
		
	}
}

class Tasks implements I1
{

	@Override
	public void print1() {
		// TODO Auto-generated method stub
		System.out.println("Hoiiii");
		
		
		
	}
	
}