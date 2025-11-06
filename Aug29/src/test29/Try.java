package test29;

public class Try {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
		int a=10;
		int b=0;
		int div=a/b;
		System.out.println(div);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("final");
		}
		System.out.println("hiii");
	}

}
