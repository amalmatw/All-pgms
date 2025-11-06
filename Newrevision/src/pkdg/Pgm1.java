package pkdg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d;
		WebDriverManager.chromedriver().setup();
		WebDriverManager.edgedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		//ChromeDriver d=new ChromeDriver(c);
		
		EdgeOptions e=new EdgeOptions();
		e.addArguments("--remote-allow-origins=*");
	//	EdgeDriver d1=new EdgeDriver(e); 
		d=new EdgeDriver(e);
		d.get("https://www.google.com");
//		d1.get("https://www.google.com");
//		d.manage().window().maximize();
//		String a=d.getTitle();
//		System.out.println(a);
//		
//		String exp="google";
//		
//		if(exp.equalsIgnoreCase(a))
//		{
//			System.out.println("Success");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
//		
//		String ps=d.getPageSource();
//		//System.out.println(ps);
//		boolean c1=ps.contains("search");
//		System.out.println(c1);
//		
		d.close();
//		d1.close();

	}

}
