package psg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhandler {
	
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
	public void test()
	{
		String cur=d.getWindowHandle();
		System.out.println(cur);
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,250)"," ");
		d.findElement(By.id("tabButton")).click();
		Set<String> handles=d.getWindowHandles();
		
		for(String hl:handles)
		{
			if(hl.equals(cur))
			{
				d.switchTo().window(cur);
				d.findElement(By.id("messageWindowButton")).click();
//				String new1=d.getWindowHandle();
//				System.out.println(new1);
//				d.switchTo().window(new1);
		//	d.manage().window().maximize();
			//	System.out.println(d.getTitle());
			WebDriver d1=d.switchTo().newWindow(WindowType.TAB);
			d1.get("https://www.google.com");
				
			}
		}
	}

}
