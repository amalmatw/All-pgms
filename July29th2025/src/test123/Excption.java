package test123;

public class Excption {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<5;i++)
		{
		try
		{
			
			
				int result=10/i;
				System.out.println(result);
			
			
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
//		finally
//		{
//			System.out.println("Always");
//		}
		}
		System.out.println("hey there");

	
	}

}
