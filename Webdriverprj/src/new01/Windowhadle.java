package new01;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhadle {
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
	public void tests()
	{
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,200)", " ");
		String current=d.getWindowHandle();
		Reporter.log("fetched current window details");
		//d.findElement(By.id("tabButton")).click();
		//d.findElement(By.id("windowButton")).click();
		d.findElement(By.id("messageWindowButton")).click();
		Set<String> all= d.getWindowHandles();
		Reporter.log("Fetched all window details");
		for(String ind:all)
		{
			if(!ind.equals(current))
			{
				d.switchTo().window(ind);
//				d.manage().window().maximize();
				
				
				
			}
		}
	
//	WebDriver d1=d.switchTo().newWindow(WindowType.TAB);
//	d1.get("https://www.facebook.com");
	
//	d.close();
	
	
	}

}
