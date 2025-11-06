package rough;

import java.util.Scanner;

public class Multitable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		Multitable m=new Multitable();
		m.mul(a);

	}
	public void mul(int a)
	{
			
		for(int i=1;i<11;i++)
		{
			int x=a*i;
			System.out.println(a+" x "+i+" = "+x);
		}
					
			
	
	}

}
