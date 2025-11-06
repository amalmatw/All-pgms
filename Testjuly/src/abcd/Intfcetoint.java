package abcd;

public class Intfcetoint implements I22 {

	@Override
	public void sum()
	{
		int c=a+b;
		System.out.println(c);
		
	}
	
	@Override
	public void sub()
	{
		int c=a-b;
		System.out.println(c);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		I22 o1=new Intfcetoint();
		o1.sum();
		o1.sub();

	}

}
class Fox
{
	private int a=10;
	
	private int getA() {
		return a;
	}

	private void setA(int a) {
		this.a = a;
	}

	public void setup()
	{
		System.out.println("563");
	}
}

interface I11
{
	int a=25;
	public void sum();
}

interface I22 extends I11
{
	int b=15;
	public void sub();
}