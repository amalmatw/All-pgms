package rough;

public class Stringo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="JOHN";
		String b="john";
		String c="Honai";
		String d=" Hello my dear friend john ";
		String e="JOHN";
		String f=new String("JOHN");
		//concat 
		System.out.println(a+b);
		System.out.println(a.concat(c));
		System.out.println(1+1+b.concat(c)+2+3);
		System.out.println(1+2+"hello"+5+7);
		System.out.println("hello"+"hi");
		System.out.println(a.concat("hi"));
		//comparison
		System.out.println(a.equals(e));
		System.out.println(a.equals(b));
		System.out.println(a==e);
		System.out.println(a==b);
		System.out.println(a.equals(f));
		System.out.println(a==f);
		//charat method
		System.out.println(c.charAt(2));
		//equalsignorecase
		System.out.println(a.equalsIgnoreCase(b));
		//contains
		System.out.println(d.contains("my"));
		System.out.println(d.contains("m"));
		System.out.println(d.contains(b));
		System.out.println(d.contains(" "));
		System.out.println(d.contains("you"));
		//touppercase/tolowercase
		System.out.println(b.toUpperCase());
		System.out.println(e.toLowerCase());
		//endswith/startswith
		System.out.println(e.startsWith("j"));
		System.out.println(e.startsWith("J"));
		System.out.println(d.endsWith("f"));
		System.out.println(d.endsWith("n"));
		//Length
		System.out.println(a.length());
		//split
		String words[]=d.split(" ");
		
		for(String w:words)
		{
			System.out.println(w);
		}
		//toCharArray
		
		char alp[]=a.toCharArray();
		for(char al:alp)
		{
			System.out.println(al);
		}
		//Substring
		System.out.println(d.substring(1, 4));
		System.out.println(d.substring(3));
		//trim
		System.out.println(d.trim());

	}

}
