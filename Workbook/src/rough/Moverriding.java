package rough;
class RBI
{
	public void print()
	{
		System.out.println("Interest rate : 5%");
	}
}
class SBI extends RBI
{
	@Override
	public void print()
	{
		super.print();
		System.out.println("Interest rate : 8%");
	}
}
	
	
public class Moverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SBI s=new SBI();
		RBI r=new RBI();
		
		r.print();
		s.print();

	}

}
