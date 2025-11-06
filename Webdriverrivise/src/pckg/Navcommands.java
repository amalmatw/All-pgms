package pckg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Navcommands {
	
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
		d.get("https://www.google.co.in");
		d.manage().window().maximize();
	}
	
	@Test
	public void start()
	{
		d.findElement(By.name("q")).sendKeys("apium",Keys.ENTER);
		d.navigate().refresh();
		d.navigate().back();
		d.navigate().forward();
		d.navigate().to("https://www.facebook.com/login/");
		String act=d.getTitle();
		System.out.println(act);
		System.out.println(d.getCurrentUrl());
		
	  //  Assert.assertEquals("Facebook", act, "Title verification fail");
		//Assert.assertNotEquals(act, "facebook");
		if(act.equals("facebook"))
		{
			System.out.println("Hi");
		}
	    
		WebElement bu=d.findElement(By.xpath("//button[@id='loginbutton']"));
		Assert.assertFalse(bu.isEnabled(), "Hoooo");
		System.out.println("hello");
		
		
	}
	
	@AfterTest
	public void finish()
	{
		d.close();
	}

}
