package pckg;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dantilinkval {
	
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
	public void start()
	{
		d.get("https://www.danti.io/");
		d.manage().window().maximize();
		
		List<WebElement> l=d.findElements(By.tagName("a"));
		System.out.println(l.size());
		
		for(WebElement m:l)
		{
			String n=m.getAttribute("href");
		//	verify(n);
		}
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		//js.executeScript("window.scrollBy(0,300)", "");
		
		//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		WebElement x=d.findElement(By.xpath("//*[contains(text(),'For advisors')]"));
		
		js.executeScript("arguments[0].scrollIntoView();", x);
		
	}
	public void verify(String n)
	{
		try {
			URL u=new URL(n);
			u.openConnection();
			
			HttpURLConnection h=(HttpURLConnection)u.openConnection();
			h.connect();
			
			if(h.getResponseCode()==200)
			{
				System.out.println("Success link-->"+n);
			}
			else if(h.getResponseCode()==404)
			{
				System.out.println("Broken link-->"+n);
			}
			else
			{
				System.out.println("Other links-->"+n);
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());		}
		
	}
	
	@After
	public void finish()
	{
	//	d.close();
	}

}
