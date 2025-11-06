package abcd;

import java.util.Scanner;

public class Switchh {
	
	public static void main(String args[])
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Option: 1-->Sunday, 2-->Monday, 3-->Tuesday, 4-->Wednesday, 5-->Thursday, 6-->Friday, 7-->Saturday");
			System.out.println("Select an option");
			int a=sc.nextInt();
			
			switch(a)
			{
			case 1: System.out.println("Sunday -->Holiday");
			break;
			case 2: System.out.println("Monday-->1st working day");
			break;
			case 3: System.out.println("Tuesday-->2nd working day");
			break;
			case 4: System.out.println("Wednesday-->Halfday");
			break;
			case 5: System.out.println("Thursday-->4th working day");
			break;
			case 6: System.out.println("Friday-->Holiday");
			break;
			case 7: System.out.println("Saturady-->Sports day");
			break;
			default: System.out.println("Invalid option");
			break;
			}
			
		}
	

}
