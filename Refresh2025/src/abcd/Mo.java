package abcd;

public class Mo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mo m=new Mo();
	//	m.hello();
		So s=new So();
		s.hello();

	}
	public void hello()
	{
		System.out.println("Hey bro");
	}

}
class So extends Mo
{
	@Override
	public void hello()
	{
		System.out.println("Hey sis");
		super.hello();
	}
}