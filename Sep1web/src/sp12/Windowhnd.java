package sp12;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhnd {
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
	public void test() throws Exception
	{
		WebElement tab=d.findElement(By.id("tabButton"));
		WebElement Nwin=d.findElement(By.id("windowButton"));
		WebElement Mwin=d.findElement(By.id("messageWindowButton"));
		
		String current=d.getWindowHandle();
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,300)"," ");
		tab.click();
		Nwin.click();
		Mwin.click();
		
		Set<String> all=d.getWindowHandles();
		
		for(String ind:all)
		{
			if(!ind.equals(current))
			{
				d.switchTo().window(ind);
				System.out.println(d.getCurrentUrl());
				System.out.println(d.getTitle());
				Thread.sleep(3000);
				d.close();
			}
		}
		
		
	}

}
