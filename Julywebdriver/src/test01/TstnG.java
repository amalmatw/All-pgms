package test01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TstnG {

	WebDriver d;
	@BeforeSuite
	public void aaa()
	{
		System.out.println("before suite");
	}
	
	@BeforeClass
	public void bbb()
	{
		System.out.println("before class");
	}
	{
		
	}
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		System.out.println("before test");
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
		System.out.println("before method");
	}
	
	@Test (priority=1, invocationCount=2, groups="A")
	public void Atest()
	{
		System.out.println("Atest");
	}
	
	@Test(enabled=true) 
	public void Btest()
	{
		System.out.println("Btest");
	}
	
	@Test (priority=2, groups={"A","B"})
	public void Ctest()
	{
		System.out.println("Ctest");
	}
	
	@AfterMethod
	public void report()
	{
		System.out.println("Report generated");
	}
	
	@AfterClass
	public void sss()
	{
		System.out.println("after class");
	}
	
	@AfterSuite
	public void ddd()
	{
		System.out.println("after suite");
	}
	
	@AfterTest
	public void eend()
	{
		System.out.println("After test");
		d.close();
	}
}
