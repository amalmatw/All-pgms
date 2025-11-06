package sp12;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assrt {
	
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
	
	@Test(priority=1)
	public void titlever()
	{
		Reporter.log("Title verification");
		String exp="Google";
		String act=d.getTitle();
		
		SoftAssert sf=new SoftAssert();
		sf.assertEquals(act, exp);
		//try
	//	{
		sf.assertAll();
	//	}
//		catch(AssertionError e)
//		{
//			System.out.println(e.getMessage());
//		}
////		Assert.assertEquals(act, exp);
//		
//		System.out.println("222");
		
		
	}
	
	@Test (priority=2)
	
	public void pagesrce()
	{
		Reporter.log("Contains statment");
		String exp1="I'm Feeling Lucky";
		SoftAssert sf=new SoftAssert();
		sf.assertTrue(d.getPageSource().contains(exp1));
		
		
		sf.assertAll();
		
		
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
