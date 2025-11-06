package ref;

interface T
{
	int a=10;
	public void sum();
}
interface I2
{
	public void sub();
}
public class Pgmmulint implements T,I2
{
	
	@Override
	public void sum()
	{
		int sum=0;
		int b=5;
		sum=a+b;
		System.out.println("sum="+sum);
	}
	
	@Override
	public void sub()
	{
		int sub=0;
		int d=5;
		sub=a-d;
		System.out.println("Sub="+sub);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		T x=new Pgmmulint();
		I2 y=new Pgmmulint();
		Pgmmulint ps=new Pgmmulint();
		x.sum();
		y.sub();
		ps.sub();
		ps.sum();

	}

}
