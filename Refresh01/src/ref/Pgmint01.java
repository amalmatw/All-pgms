package ref;

interface I1
{
	public void add();
	default void sub()
	{
		int x=10,y=5;
		int r1=0;
		r1=x-y;
		System.out.println("Result ="+r1);
	}
}
class K implements I1
{
	@Override
	public void add()
	{int c=10,d=5;
	int r2=0;
	r2=c+d;
	System.out.println("Result ="+r2);
		
	}
}
class J implements I1
{
	@Override
	public void add()
	{int e=10,f=6;
	int r3=0;
	r3=e+f;
	System.out.println("Result ="+r3);
		
	}
}
public class Pgmint01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I1 in01=new K();
		I1 in02=new J();
		in01.add();
		in01.sub();
		
		in02.add();
		in02.sub();
				

	}

}
