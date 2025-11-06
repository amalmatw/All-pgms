package test01;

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

public class Links {
	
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
		
		//*[contains(@id,'klll')]
		//*[contains(text(),'hhhh')]
		
		
	}
	
	@Test
	public void test01()
	{
List<WebElement> wl=d.findElements(By.tagName("a"));
		
		System.out.println("No of links= "+wl.size());
		
		for(WebElement w:wl)
		{
			System.out.println(w.getText()+"--->"+w.getAttribute("href"));
		}
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
