package new01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tng {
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
	
	@Test (priority=1, invocationCount =3, groups= {"B"})
	public void atest()
	{
		System.out.println("Atest");
	}
	
	@Test(priority=3,groups= {"A"})
	public void btest()
	{
		System.out.println("Btest");
	}
	@Parameters({"X"})
	@Test(priority=2, groups= {"A"})
	public void ctest(String x)
	{
		System.out.println("Ctest");
	 System.out.println(x);
	}
	
	@AfterMethod
	public void proccessingg()
	{
		System.out.println("final final");
	}
	
	@AfterTest
	public void complete()
	{
		System.out.println("completed");
		d.close();
	}
	

}
