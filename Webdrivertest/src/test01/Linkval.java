package test01;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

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
		List<WebElement> s=d.findElements(By.tagName("a"));
		System.out.println(s.size());
		
		for(WebElement r:s)
		{
			System.out.println(r.getText()+"---"+r.getAttribute("href"));
			
			String m=r.getAttribute("href");
			verify(m);
		}
		
		}

	private void verify(String m)  {
		// TODO Auto-generated method stub
		try {
			URL u=new URL(m);
			u.openConnection();
			
			HttpURLConnection uc=(HttpURLConnection)u.openConnection();
			
			uc.connect();
			
			if(uc.getResponseCode()==200)
			{
				System.out.println("Success"+m);
				
			}
			else if(uc.getResponseCode()==404)
{
	System.out.println("Broken link"+m);
}
			else
			{
				System.out.println("others"+m);
			}
			
			
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		}
		
		
	}
	

}
