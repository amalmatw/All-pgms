package test01;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Linkval {
	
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
		d.get("https://www.facebook.com");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		List<WebElement> links=d.findElements(By.tagName("a"));
		
		for(WebElement li:links)

	{
			String lk=li.getAttribute("href");
			
			verify(lk);
			
			}
	}

	private void verify(String lk) {
		// TODO Auto-generated method stub
		
		try
		{
			URL ll=new URL(lk);
			ll.openConnection();
			
			HttpURLConnection hc=(HttpURLConnection)ll.openConnection();
			
			hc.connect();
			
			if(hc.getResponseCode()==200)
			{
				System.out.println(lk+"-->Valid link");
			}
			else if(hc.getResponseCode()==404)
			{
				System.out.println(lk+"-->Broken link");
			}
			else
			{
				System.out.println(lk+"-->others");
			}
			
			
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
		
		
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
