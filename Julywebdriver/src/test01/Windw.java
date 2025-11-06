package test01;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windw {
	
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
	@Test
	public void test01()
	{
		System.out.println(d.getWindowHandle());
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.id("tabButton")).click();
		String current=d.getWindowHandle();
		System.out.println(current);
		Set<String> tr=d.getWindowHandles();
		Reporter.log("hello");
		for(String t:tr)
		{
			if(t.equals(current))
			{
				d.switchTo().window(t);
				d.findElement(By.id("windowButton")).click();
			}
			
		}
		
	}

}
