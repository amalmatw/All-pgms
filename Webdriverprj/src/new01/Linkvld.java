package new01;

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

public class Linkvld {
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
		d.get("https://stage.danti.techfriar.xyz/");
		d.manage().window().maximize();
		
		
	}
	
	@Test
	public void start()
	{
		List<WebElement> link=d.findElements(By.tagName("a"));
		
		System.out.println(link.size());
		
		for(WebElement l:link)
		{
			String li=l.getAttribute("href");
			try
			{
			URL u=new URL(li);
			u.openConnection();
			
			HttpURLConnection h=(HttpURLConnection)u.openConnection();
			h.connect();
			
			if(h.getResponseCode()==200)
			{
				System.out.println("Valid -->"+li);
			}
			else if(h.getResponseCode()==404)
			{
				System.out.println("Broken-->"+li);
			}
			else 
			{
				System.out.println("Others-->"+li);
			}
			}
			catch(Exception e)
			{
				System.out.println(e.getMessage());
			}
		}
			
	}
	
	@AfterTest
	public void complete()
	{
		d.close();
	}
	

}
