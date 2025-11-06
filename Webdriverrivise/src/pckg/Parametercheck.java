package pckg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Parametercheck {

	WebDriver d;
	
    @Parameters("a")
	@BeforeTest
	public void setp(String a)
	{
		if(a.equalsIgnoreCase("Chrome"))
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions c=new ChromeOptions();
			c.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(c);
		}
		
		else 
		{
			WebDriverManager.edgedriver().setup();
			EdgeOptions e=new EdgeOptions();
			e.addArguments("--remote-allow-origins=*");
			d=new EdgeDriver(e);
		}
			}
    
    @BeforeMethod
    public void url()
    {
    	d.get("https://www.google.co.in");
    	d.manage().window().maximize();
    	
    	
    }
    
    @Test
    public void run()
    {
    	d.findElement(By.name("q")).sendKeys("car", Keys.ENTER);
    }
	
    @AfterMethod
    public void endss()
    {
    	System.out.println("Hello");
    }
    
    @AfterTest
    public void finis()
    {
    	d.close();
    }
}
