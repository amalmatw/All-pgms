package psg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Crossbrowser {
	
	WebDriver d;
	
	@Parameters ({"browser"})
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
//		else if(browser.equals("edge"))
//		{
//			WebDriverManager.edgedriver().setup();
////			EdgeOptions e=new EdgeOptions();
////			e.addArguments("--remote-allow-origins=*");
////			d=new EdgeDriver(e);
//			d=new EdgeDriver();
//		}
		else
		{
			WebDriverManager.firefoxdriver().setup();
//			FirefoxOptions f=new FirefoxOptions();
//			f.addArguments("--remote-allow-origins=*");
//			d=new FirefoxDriver(f);
			d=new FirefoxDriver();
		}
		
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		String exp="Google";
		String act=d.getTitle();
		
		Assert.assertEquals(exp, act);
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
