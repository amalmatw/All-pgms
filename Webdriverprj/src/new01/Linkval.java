package new01;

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
		
		List<WebElement> links=d.findElements(By.tagName("a"));
		System.out.println(links.size());
		
		for(WebElement l:links)
		{
			String lk=l.getAttribute("href");
			verification(lk);
			
		}
		
	}
	 public void verification(String lk)
	 {
		 try {
		 URL ob=new URL(lk);
		 ob.openConnection();
		 
		 HttpURLConnection h=(HttpURLConnection)ob.openConnection();
		 h.connect();
		 
		 if(h.getResponseCode()==200)
		 {
			 System.out.println("Valid link: "+lk);
		 }
		 else if(h.getResponseCode()==404)
		 {
			 System.out.println("Broken link: "+lk);
		 }
		 else
		 {
			 System.out.println("Others: "+lk);
		 }
		 }
		 catch(Exception e)
		 {
			 System.out.println(e.getMessage());
		 }
		 
	 }
	
	@After
	public void finish()
	{
		d.close();
	}

}
