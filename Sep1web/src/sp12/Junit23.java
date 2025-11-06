package sp12;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Junit23 {
	WebDriver d;
	
	@Before
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@Test
	public void test1()
	{
		d.get("https://www.facebook.com");
		d.manage().window().maximize();
		
		String exp="Facebook";
		String act=d.getTitle();
		System.out.println(act);
		
		if(exp.equals(act))
		{
			System.out.println("verified");
		}
		else
		{
			System.out.println("Not verfified");
		}
		
	}
	
	@After
	public void completed()
	{
		d.close();
	}

}
