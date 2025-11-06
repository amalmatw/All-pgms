package pckg;

import java.io.IOException;
import java.net.HttpURLConnection;

import java.net.URL;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Linkval {
	
	WebDriver d;
	
	@Before
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@Test
	public void testing()
	{
		d.get("https://www.facebook.com");
		d.manage().window().maximize();
		List<WebElement> l=d.findElements(By.tagName("a"));
		System.out.println("No. of links" +l.size());
		
		for(WebElement m:l)
		{
			//System.out.println(m.getText()+"-->"+m.getAttribute("href"));
			
			String n=m.getAttribute("href");
			
			verify(n);
		}
	}

	private void verify(String n)  {
		// TODO Auto-generated method stub
		
		try {
			URL u=new URL(n);
			u.openConnection();
			
			HttpURLConnection hr=(HttpURLConnection)u.openConnection();
			hr.connect();
			
			if(hr.getResponseCode()==200)
			{
				System.out.println("Success link-->"+n);
			}
			else if(hr.getResponseCode()==404)
			{
				System.out.println("Broken link-->"+n);
			}
			else
			{
				System.out.println("others-->"+n);
			}
			
			} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
	}
	
	@After
	public void complete()
	{
		d.close();
	}
	

}
