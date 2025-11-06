package psg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testngfeatures {
	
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
	
	@Test (priority=1, groups={"A"})
	public void test1()
	{
		System.out.println("Test1");
	}
	
	@Test (priority=2)
	public void test2()
	{
		System.out.println("Test2");
	}
	@Test(enabled=false)
	public void test3()
	{
		System.out.println("Test3");
	}
	@Test(groups= {"A","B"})
	public void test4()
	{
		System.out.println("Test4");
	}
	@Test(invocationCount =2, groups= {"B"})
	public void test5()
	{
		System.out.println("Test5");
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
