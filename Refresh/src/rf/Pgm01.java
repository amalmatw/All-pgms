package rf;

public class Pgm01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RBI r=new RBI();
		SBI s=new SBI();
		s.interest();
		

	}

}
class RBI
{
	public void interest()
	{
		System.out.println("Interest rate @ 7%");
	}
}
class SBI extends RBI
{
	@Override
	public void interest()
	{
		super.interest();
		System.out.println("Interest rate @ 8%");
	}
}
