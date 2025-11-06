package test01;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tabhand {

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
		d.get("https://demoqa.com/browser-windows");
		d.manage().window().maximize();
		
	}
	
//	@Test (enabled=false)
//	public void test01()
//	{
//		String a1=d.getWindowHandle();
//		d.findElement(By.id("tabButton")).click();
//		String a2=d.getWindowHandle();
//		if(a1!=a2)
//		{
//			System.out.println("successfully opened");
//		}
//	}
	
	@Test 
	public void test02() throws Exception
	{
		//String a4=d.getWindowHandle();
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.findElement(By.id("messageWindowButton")).click();
		Thread.sleep(3000);
		String a3=d.getWindowHandle();
		d.switchTo().window(a3);
		
		
		
//		if(a3!=a4)
//		{
//			System.out.println("New window opened");
//		}
	}
	
	@AfterMethod
	public void close()
	{
		d.close();
	}
	
}
