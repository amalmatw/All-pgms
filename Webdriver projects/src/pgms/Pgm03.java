package pgms;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.edgedriver().setup();
		EdgeDriver d=new EdgeDriver();
		d.get("https://www.google.com");
		
		String rtitle ="Google";
		
		String atitle=d.getTitle();
		System.out.println(atitle);
//		
//		if(rtitle.equalsIgnoreCase(atitle))
//		{
//			System.out.println("Success!!!as expected");
//		}

		if(rtitle.equals(atitle))
		{
			System.out.println("Success!!!as expected");
		}
		d.close();

	}

}
