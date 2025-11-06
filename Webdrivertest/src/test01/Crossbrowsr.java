package test01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Crossbrowsr {
	
	WebDriver d;
	
	@Parameters({"b"})
	@BeforeTest
	public void setup(String b)
	{
		if(b.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions c=new ChromeOptions();
			c.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(c);
		}
//		else if(b.equalsIgnoreCase("firefox"))
//		{
//			WebDriverManager.firefoxdriver().setup();
//			d=new FirefoxDriver();
//		}
		else
		{
			WebDriverManager.edgedriver().setup();
			EdgeOptions e=new EdgeOptions();
			e.addArguments("--remote-allow-origins=*");
			d=new EdgeDriver(e);
		}
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
	}
	
	@Test
	public void atest()
	{
		System.out.println(d.getTitle());
	}
	

}
