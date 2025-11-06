package new01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class Pgm01 {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d;
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
		System.out.println(d.getTitle());
		String act=d.getTitle();
		String exp="Google";
		
		Assert.assertEquals(exp, act);
//		if(act.equals(exp))
//		{
//			System.out.println("Success");
//		}
//		else
//		{
//			System.out.println("No suc");
//		}
		
		String pgs=d.getPageSource();
		
		System.out.println(pgs.contains("Privacy"));
;		d.close();
	
		
		

	}

}
