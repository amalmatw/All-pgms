package ref;

interface Smarttv
{
	public void disp1();
	
	default void disp3()
	{
		System.out.println("Hiiiiiii");
	}
}
interface Tvremote extends Smarttv
{
	public void disp2();
}

public class Pgminterfce implements Tvremote {

	@Override
	public void disp1()
	{
		System.out.println("Hi");
		
			}
	@Override
	public void disp2()
	{
		System.out.println("How are you?");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pgminterfce p=new Pgminterfce();
		Tvremote T=new Pgminterfce();
		Smarttv S=new Pgminterfce();
		
//		p.disp1();
//		p.disp2();
		
		S.disp1();
		S.disp3();
		T.disp2();
		p.disp3();
		
		
	}

}
