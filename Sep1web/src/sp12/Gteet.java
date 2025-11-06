package sp12;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Gteet {
	
	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
				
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
		Assert.assertEquals(act, exp);
		
	}
	
	@Test
	public void test()
	{
		String con="I'm Feeling Lucky";
		
		String pgs=d.getPageSource();
		
		Assert.assertTrue(pgs.contains(con));
	}
	
	@AfterMethod
	public void report()
	{
		System.out.println("Rgen");
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
