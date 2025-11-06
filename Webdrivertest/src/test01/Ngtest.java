package test01;

import org.junit.runners.Parameterized.Parameters;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Ngtest {
	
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
	}
	
	@Parameters({"a"})
	@Test (priority=1, invocationCount = 2,groups = {"H"})
	public void btest(String a)
	{
		System.out.println(a);
	}
	
	@Test (priority=2, groups= {"D"})
	public void atest()
	{
		System.out.println("test1");
	}
	
	@Test (groups= {"H"})
	public void ctest()
	{
		System.out.println("test3");
	}

}
