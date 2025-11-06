package test01;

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

public class Crossbrowser {
	
	WebDriver d;
	
	@Parameters ("browser")
	@BeforeTest
	public void setup(String browser)
	{
		if(browser.equals("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions c=new ChromeOptions();
			c.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(c);
		}
		
		else if(browser.equals("edge"))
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
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		System.out.println(d.getTitle());
	}

}
