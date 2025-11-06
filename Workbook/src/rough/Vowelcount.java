package rough;

import java.util.Scanner;

public class Vowelcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		Vowelcount vw=new Vowelcount();
		System.out.println("Vowel count ="+vw.vowel(s));
		

	}
	public int vowel(String s)
	{
		char c[]=s.toCharArray();
		int count=0;
		for(char d:c)
		{
			if(d=='a'||d=='e'||d=='i'||d=='o'||d=='u')
			{
				count=count+1;
			}
		}
		return(count);
	}

}
