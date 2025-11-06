package psg;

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
	public void test1()
	{
		List<WebElement> elmnts=d.findElements(By.tagName("a"));
		
		for(WebElement el:elmnts)
		{
			String link=el.getAttribute("href");
			
			verify(link);
		}
	}

	private void verify(String link) {
		// TODO Auto-generated method stub
		try {
		URL ut=new URL(link);
		ut.openConnection();
		
		HttpURLConnection lk=(HttpURLConnection)ut.openConnection();
		
		lk.connect();
		
		if(lk.getResponseCode()==200)
		{
			System.out.println("Valid link "+link);
		}
		else if(lk.getResponseCode()==404)
		{
			System.out.println("Broken Link "+link);
		}
		else
		{
			System.out.println("Others "+link);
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
