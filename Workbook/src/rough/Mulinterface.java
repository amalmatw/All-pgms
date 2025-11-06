package rough;
interface I1
{
	int a=50; int b=20;
	public void add();
}
interface I2
{
	public void sub();
	
	
}

public class Mulinterface implements I1,I2
{

	@Override
	public void add()
	{
		int sum=a+b;
		System.out.println("sum :"+sum);
	}
	
	@Override
	public void sub()
	{
		int sub=a-b;
		System.out.println("Sub :"+sub);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I1 r=new Mulinterface();
		I2 s=new Mulinterface();
		
		r.add();
		s.sub();
		

	}

}
