package demo;

public class Bc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<10;i++)
		{
			if(i==4)
			{
				System.out.println("Breaking");
				continue;
			}
			System.out.println(i);
		}

	}

}
