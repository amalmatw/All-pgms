package sp12;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Fbtag {
	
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
	public void test()
	{
		List<WebElement> el= d.findElements(By.tagName("a"));
		
		System.out.println("Count"+el.size());
		for(WebElement e:el)
		{
			System.out.println(e.getText()+"--->"+e.getAttribute("href"));
			String link=e.getAttribute("href");
			
			verify(link);
			
		}
	}
	
	private void verify(String link) {
		// TODO Auto-generated method stub
		try
		{
		URL ob=new URL(link);
		ob.openConnection();
		
		HttpURLConnection lk=(HttpURLConnection)ob.openConnection();
		lk.connect();
		
		if(lk.getResponseCode()==404)
		{
			System.out.println(link+"-->Broken link");
		}
		else if(lk.getResponseCode()==200)
		{
			System.out.println(link+"-->Success");
		}
		else
		{
			System.out.println(link+"-->others");
		}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}

	@AfterMethod
	public void completed()
	{
		d.close();
	}

}
