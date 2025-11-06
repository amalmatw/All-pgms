package pgms;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Handl {

	WebDriver d;
	
	@BeforeTest
	public void browser()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://demo.guru99.com/popup.php");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String cu=d.getWindowHandle();
		System.out.println(cu);
		d.findElement(By.xpath("/html/body/p")).click();
		
		Set<String> all=d.getWindowHandles();
		
		for(String s:all)
		{
			System.out.println(s);
			if(!s.equals(cu))
			{
				d.switchTo().window(s);
				d.findElement(By.name("emailid")).sendKeys("abc@abc.com");
				d.findElement(By.name("btnLogin")).click();
				//d.switchTo().window(cu);
				//d.close();
				//d.quit();
				WebDriver d2=d.switchTo().newWindow(WindowType.WINDOW);
				d2.get("https://www.google.com");
				d2.close();
				d.switchTo().window(cu);
				
			}
		}
	}
}
