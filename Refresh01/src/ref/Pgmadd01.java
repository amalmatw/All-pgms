package ref;

import java.util.Scanner;

class Input
 {
	 Scanner sc=new Scanner(System.in);
	 int a;
	 public void inp()
	 {
		 int sum=0;
		 System.out.println("Enter 2 numbers");
		 for(int i=0;i<2;i++)
		 {
			 a=sc.nextInt();
			 sum=sum+a;
		 }
		 System.out.println("Sum="+sum);
	 }

	 
	 
 }
public class Pgmadd01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Input ip=new Input();
		ip.inp();
		

	}

}
