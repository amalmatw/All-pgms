package pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Crossb {
	
	WebDriver d;
	@BeforeTest
	@Parameters ("Browser")
	public void browserset(String Browser)
	{
		if(Browser.equalsIgnoreCase("edge"))
		{
			WebDriverManager.edgedriver().setup();
			EdgeOptions e=new EdgeOptions();
			e.addArguments("--remote-allow-origins=*");
			d=new EdgeDriver(e);
		}
		else 
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions c=new ChromeOptions();
			c.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(c);
			
			
		}
	}
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
		
	}
	
	@Test
	public void test1()
	{
		d.findElement(By.name("q")).sendKeys("cars");
	}

}
