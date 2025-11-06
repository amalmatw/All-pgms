package rough;

import java.util.Scanner;

public class Dynamic {
	
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Dynamic d=new Dynamic();
		
		System.out.println("enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=a+b;
		int sub=a-b;
		int mul=a*b;
		
		System.out.println("Sum ="+sum+'\n'+"sub ="+sub+'\n'+"mul ="+mul);
		
		

	}

}
