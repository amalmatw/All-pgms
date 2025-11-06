package pckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Indexemailrpt {
	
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
	public void begin()
	{
		String act=d.getTitle();
		Reporter.log("Loaded url & fetched the title of page");
		String exp="google";
		Reporter.log("Expected title declared");
		
//		if(act.equalsIgnoreCase(exp))
//		{
//			System.out.println("Same");
//			Reporter.log("Expected result");
//		}
//		else
//		{
//			System.out.println("Not same");
//			Reporter.log("Exp & act not same");
//		}
		Assert.assertNotEquals(exp, act);
		Reporter.log("Compared");
		
		}
	
	@AfterTest
	public void complete()
	{
		d.close();
	}

}
