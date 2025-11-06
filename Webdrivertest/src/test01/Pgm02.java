package test01;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm02 {
	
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
		d.get("https://www.vrlbus.in/#/AgentRegistration");
		d.manage().window().maximize();
	}
	
	@Test (priority=2)
	public void logo()
	{
		boolean a=d.findElement(By.xpath("//*[@id='VRL_Header']/div/div/div/div/div/a/img")).isDisplayed();
		
		if(a)
		{
			System.out.println("Logo is displayed");
		}
		else
		{
			System.out.println("Logo not displayed");
		}
	}
	
	@Test (priority=1)
	public void title()
	{
		System.out.println(d.getTitle());
		
		String exp="Vrltravels";
		
		if(exp.equalsIgnoreCase(d.getTitle()))
				{
			System.out.println("Title as expected");
				}
		else
		{
			System.out.println("Title is changed");
		}
	}
	
	@Test (priority=3)
	public void text()
	{
		String txt=d.getPageSource();
		if(txt.contains("Registration"))
		{
		System.out.println("Text is present");
	}
		else
	{
		System.out.println("text not present");
	}

}
	
	@Test (priority=4)
	public void linkcount()
	{
		int lc=40;
		List<WebElement> t=d.findElements(By.tagName("a"));
		System.out.println(t.size());
		
		if(t.size()==40)
		{
			System.out.println("No of links-okay");
		}
		else
		{
			System.out.println("No of links-not okay");
		}
	}
	
	@Test (priority=5)
	public void textverification()
	{
		String content=d.findElement(By.xpath("//*[@id='btnFatch']")).getAttribute("value");
		System.out.println(content);
	}
}