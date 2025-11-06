package pckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestnGcheck {
	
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
		//d.get("https://www.google.com.in");
		d.manage().window().maximize();
		
	}
	
	@Test(groups =  {"Honda"})
	public void Atest()
	{
		System.out.println("A1");
	}
	
	@Test (groups = {"Yamaha"})
	public void Btest()
	{
		System.out.println("B1");
	}
	
	
	@Test (groups= {"Honda"})
	public void Ctest()
	{
		System.out.println("C1");
	}
	@Test (groups = {"Yamaha"})
	public void Dtest()
	{
		System.out.println("D1");
	}
	
	@AfterMethod
	public void Beforeend()
	{
		System.out.println("Aftermethod");
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
