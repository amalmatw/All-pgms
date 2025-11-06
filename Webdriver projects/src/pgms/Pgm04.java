package pgms;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.edgedriver().setup();
		EdgeDriver d=new EdgeDriver();
		d.get("https://www.google.com");
		
		String a=d.getPageSource();
		
		if(a.contains("Gmail"))
		{
			System.out.println("content available");
		}
		else
		{
			System.out.println("content missing");
		}
	
		
		d.close();
		

	}

}
