package test01;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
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

public class Linkval02 {
	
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
		d.get("https://www.danti.io/");
		d.manage().window().maximize();
		
		List<WebElement> s=d.findElements(By.tagName("a"));
		
		System.out.println(s.size());
		
		int success_count = 0;
		
		for(WebElement t:s)
		{
			//System.out.println(t.getText()+"---"+t.getAttribute("href"));
			
			String r=t.getDomAttribute("href");
			
			boolean result = verify(r);
			
			if(result) {
				success_count++;
			}
			
		}

		System.out.println(success_count);

		
		
	}
	
	private boolean verify(String r) {
		// TODO Auto-generated method stub
		
		try {
			URL u=new URL(r);
			u.openConnection();
			HttpURLConnection uc=(HttpURLConnection)u.openConnection();
			uc.connect();
			if(uc.getResponseCode()==200)
			{
				System.out.println("Success-->"+r);
				return true;
				
			}
			else if(uc.getResponseCode()==404)
			{
				System.out.println("Broken link-->"+r);
				return false;

			}
			else
			{
				System.out.println("Others-->"+r);
				return false;
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			//System.out.println(e.getMessage());
			System.out.println("Hello");
			return false;
		}
		
	}

	@After
	public void close()
	{
		d.close();
	}

}
